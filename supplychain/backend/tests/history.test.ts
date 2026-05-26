import request from 'supertest';
import { createApp } from '../src/app';
import {
  createInventoryItem,
  createRequest,
  loginAsSeededUsers,
  uniqueItemName,
} from './helpers';

describe('History API', () => {
  const app = createApp();
  let adminToken = '';
  let employeeToken = '';

  beforeAll(async () => {
    const session = await loginAsSeededUsers(app);
    adminToken = session.adminToken;
    employeeToken = session.employeeToken;
  });

  it('returns request history for admin with expected structure', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 30, uniqueItemName('HistoryItem'));
    const createRes = await createRequest(app, employeeToken, {
      remarks: 'history-coverage',
      items: [{ itemId: itemRes.body.id, quantity: 2 }],
    });

    const approveRes = await request(app)
      .post(`/api/requests/${createRes.body.id}/approve`)
      .set('Authorization', `Bearer ${adminToken}`);

    expect(approveRes.statusCode).toBe(200);

    const historyRes = await request(app)
      .get('/api/history')
      .set('Authorization', `Bearer ${adminToken}`);

    expect(historyRes.statusCode).toBe(200);
    expect(Array.isArray(historyRes.body)).toBe(true);

    const row = historyRes.body.find((entry: { id: string }) => entry.id === createRes.body.id);
    expect(row).toBeDefined();
    expect(row).toEqual(
      expect.objectContaining({
        id: createRes.body.id,
        status: 'APPROVED',
        remarks: 'history-coverage',
        employee: expect.objectContaining({
          email: 'employee@office.local',
        }),
        reviewedBy: expect.objectContaining({
          email: 'admin@office.local',
        }),
        items: expect.arrayContaining([
          expect.objectContaining({
            itemName: itemRes.body.name,
            quantity: 2,
          }),
        ]),
      })
    );
  });

  it('denies employee access to admin-only history endpoint', async () => {
    const res = await request(app)
      .get('/api/history')
      .set('Authorization', `Bearer ${employeeToken}`);

    expect(res.statusCode).toBe(403);
    expect(res.body.error.message).toBe('Forbidden');
  });

  it('denies anonymous access to history endpoint', async () => {
    const res = await request(app).get('/api/history');

    expect(res.statusCode).toBe(401);
    expect(res.body.error.message).toBe('Missing or invalid authorization header');
  });
});

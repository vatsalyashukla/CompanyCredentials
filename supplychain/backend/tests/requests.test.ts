import request from 'supertest';
import { createApp } from '../src/app';
import { requestsService } from '../src/modules/requests/service/requests.service.js';
import {
  createInventoryItem,
  createRequest,
  loginAsSeededUsers,
  uniqueItemName,
} from './helpers';

describe('Requests API', () => {
  const app = createApp();
  let adminToken = '';
  let employeeToken = '';

  beforeAll(async () => {
    const session = await loginAsSeededUsers(app);
    adminToken = session.adminToken;
    employeeToken = session.employeeToken;
  });

  it('blocks anonymous request creation', async () => {
    const res = await request(app).post('/api/requests').send({
      items: [{ itemId: 'x', quantity: 1 }],
    });

    expect(res.statusCode).toBe(401);
    expect(res.body.error.message).toBe('Missing or invalid authorization header');
  });

  it('creates request with valid payload for employee', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 25, uniqueItemName('ReqCreate'));
    expect(itemRes.statusCode).toBe(201);

    const res = await createRequest(app, employeeToken, {
      remarks: 'Need supplies for sprint',
      items: [{ itemId: itemRes.body.id, quantity: 3 }],
    });

    expect(res.statusCode).toBe(201);
    expect(res.body).toEqual(
      expect.objectContaining({
        id: expect.any(String),
        status: 'PENDING',
        remarks: 'Need supplies for sprint',
        employeeId: expect.any(String),
        items: expect.arrayContaining([
          expect.objectContaining({
            itemId: itemRes.body.id,
            quantity: 3,
          }),
        ]),
      })
    );
  });

  it('rejects request creation when required fields are missing', async () => {
    const res = await request(app)
      .post('/api/requests')
      .set('Authorization', `Bearer ${employeeToken}`)
      .send({ remarks: 'missing items' });

    expect(res.statusCode).toBe(400);
    expect(res.body.error.message).toBe('Validation failed');
  });

  it('rejects zero quantity', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 20, uniqueItemName('ZeroQty'));
    const res = await createRequest(app, employeeToken, {
      items: [{ itemId: itemRes.body.id, quantity: 0 }],
    });

    expect(res.statusCode).toBe(400);
    expect(res.body.error.message).toBe('Validation failed');
  });

  it('rejects negative quantity', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 20, uniqueItemName('NegQty'));
    const res = await createRequest(app, employeeToken, {
      items: [{ itemId: itemRes.body.id, quantity: -10 }],
    });

    expect(res.statusCode).toBe(400);
    expect(res.body.error.message).toBe('Validation failed');
  });

  it('rejects request creation for non-existent inventory item', async () => {
    const res = await createRequest(app, employeeToken, {
      items: [{ itemId: 'non-existent-item-id', quantity: 2 }],
    });

    expect(res.statusCode).toBe(400);
    expect(res.body).toEqual({
      error: {
        message: 'One or more inventory items do not exist',
        details: null,
      },
    });
  });

  it('returns insufficient inventory conflict for very large approved quantity', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 40, uniqueItemName('LargeQty'));
    const createRes = await createRequest(app, employeeToken, {
      items: [{ itemId: itemRes.body.id, quantity: 1000000 }],
    });

    expect(createRes.statusCode).toBe(201);

    const approveRes = await request(app)
      .post(`/api/requests/${createRes.body.id}/approve`)
      .set('Authorization', `Bearer ${adminToken}`);

    expect(approveRes.statusCode).toBe(409);
    expect(approveRes.body.error.message).toContain('Insufficient inventory for item');
  });

  it('approves request and decrements inventory quantity', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 15, uniqueItemName('ApproveFlow'));
    const createRes = await createRequest(app, employeeToken, {
      items: [{ itemId: itemRes.body.id, quantity: 4 }],
    });
    expect(createRes.statusCode).toBe(201);

    const approveRes = await request(app)
      .post(`/api/requests/${createRes.body.id}/approve`)
      .set('Authorization', `Bearer ${adminToken}`);

    expect(approveRes.statusCode).toBe(200);
    expect(approveRes.body).toEqual(
      expect.objectContaining({
        id: createRes.body.id,
        status: 'APPROVED',
        reviewedById: expect.any(String),
      })
    );

    const inventoryRes = await request(app)
      .get('/api/inventory')
      .set('Authorization', `Bearer ${adminToken}`);

    expect(inventoryRes.statusCode).toBe(200);
    const updatedItem = inventoryRes.body.find((row: { id: string }) => row.id === itemRes.body.id);
    expect(updatedItem).toBeDefined();
    expect(updatedItem.quantity).toBe(11);
  });

  it('prevents employee from approving or rejecting requests', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 8, uniqueItemName('EmpForbidden'));
    const createRes = await createRequest(app, employeeToken, {
      items: [{ itemId: itemRes.body.id, quantity: 2 }],
    });

    const approveRes = await request(app)
      .post(`/api/requests/${createRes.body.id}/approve`)
      .set('Authorization', `Bearer ${employeeToken}`);

    const rejectRes = await request(app)
      .post(`/api/requests/${createRes.body.id}/reject`)
      .set('Authorization', `Bearer ${employeeToken}`)
      .send({ reason: 'should be forbidden' });

    expect(approveRes.statusCode).toBe(403);
    expect(rejectRes.statusCode).toBe(403);
    expect(approveRes.body.error.message).toBe('Forbidden');
    expect(rejectRes.body.error.message).toBe('Forbidden');
  });

  it('rejects request without a reason', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 9, uniqueItemName('RejectNoReason'));
    const createRes = await createRequest(app, employeeToken, {
      items: [{ itemId: itemRes.body.id, quantity: 1 }],
    });

    const rejectRes = await request(app)
      .post(`/api/requests/${createRes.body.id}/reject`)
      .set('Authorization', `Bearer ${adminToken}`)
      .send({});

    expect(rejectRes.statusCode).toBe(200);
    expect(rejectRes.body.status).toBe('REJECTED');
    expect(rejectRes.body.rejectionReason ?? null).toBeNull();
  });

  it('rejects request with a reason', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 9, uniqueItemName('RejectReason'));
    const createRes = await createRequest(app, employeeToken, {
      items: [{ itemId: itemRes.body.id, quantity: 1 }],
    });

    const rejectRes = await request(app)
      .post(`/api/requests/${createRes.body.id}/reject`)
      .set('Authorization', `Bearer ${adminToken}`)
      .send({ reason: 'Out of budget' });

    expect(rejectRes.statusCode).toBe(200);
    expect(rejectRes.body).toEqual(
      expect.objectContaining({
        status: 'REJECTED',
        rejectionReason: 'Out of budget',
      })
    );
  });

  it('returns 409 when trying to reject already-approved request', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 7, uniqueItemName('RejectApproved'));
    const createRes = await createRequest(app, employeeToken, {
      items: [{ itemId: itemRes.body.id, quantity: 2 }],
    });

    const approveRes = await request(app)
      .post(`/api/requests/${createRes.body.id}/approve`)
      .set('Authorization', `Bearer ${adminToken}`);
    expect(approveRes.statusCode).toBe(200);

    const rejectRes = await request(app)
      .post(`/api/requests/${createRes.body.id}/reject`)
      .set('Authorization', `Bearer ${adminToken}`)
      .send({ reason: 'late reject' });

    expect(rejectRes.statusCode).toBe(409);
    expect(rejectRes.body.error.message).toBe('Only pending requests can be rejected');
  });

  it('returns 404 for invalid request id on approve/reject', async () => {
    const approveRes = await request(app)
      .post('/api/requests/invalid-request-id/approve')
      .set('Authorization', `Bearer ${adminToken}`);

    const rejectRes = await request(app)
      .post('/api/requests/invalid-request-id/reject')
      .set('Authorization', `Bearer ${adminToken}`)
      .send({ reason: 'invalid id' });

    expect(approveRes.statusCode).toBe(404);
    expect(rejectRes.statusCode).toBe(404);
    expect(approveRes.body.error.message).toBe('Request not found');
    expect(rejectRes.body.error.message).toBe('Request not found');
  });

  it('protects admin-only inventory endpoint from employee role', async () => {
    const res = await request(app)
      .post('/api/inventory')
      .set('Authorization', `Bearer ${employeeToken}`)
      .send({ name: uniqueItemName('ShouldFail'), quantity: 3 });

    expect(res.statusCode).toBe(403);
    expect(res.body.error.message).toBe('Forbidden');
  });

  it('returns standardized 500 shape when request service fails unexpectedly', async () => {
    const itemRes = await createInventoryItem(app, adminToken, 12, uniqueItemName('DbFail'));

    const spy = jest
      .spyOn(requestsService, 'createRequest')
      .mockRejectedValueOnce(new Error('Simulated DB failure'));

    const res = await createRequest(app, employeeToken, {
      items: [{ itemId: itemRes.body.id, quantity: 1 }],
    });

    expect(res.statusCode).toBe(500);
    expect(res.body).toEqual({
      error: {
        message: 'Simulated DB failure',
        details: null,
      },
    });

    spy.mockRestore();
  });
});

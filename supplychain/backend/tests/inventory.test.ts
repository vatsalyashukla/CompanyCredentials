import request from 'supertest';
import { createApp } from '../src/app';
import { inventoryService } from '../src/modules/inventory/service/inventory.service.js';
import { createInventoryItem, loginAsSeededUsers, uniqueItemName } from './helpers';

describe('Inventory API', () => {
  const app = createApp();
  let adminToken = '';
  let employeeToken = '';

  beforeAll(async () => {
    const session = await loginAsSeededUsers(app);
    adminToken = session.adminToken;
    employeeToken = session.employeeToken;
  });

  it('returns inventory list for authenticated user with expected shape', async () => {
    const created = await createInventoryItem(app, adminToken, 10, uniqueItemName('InvList'));
    expect(created.statusCode).toBe(201);

    const res = await request(app)
      .get('/api/inventory')
      .set('Authorization', `Bearer ${adminToken}`);

    expect(res.statusCode).toBe(200);
    expect(Array.isArray(res.body)).toBe(true);

    const row = res.body.find((item: { id: string }) => item.id === created.body.id);
    expect(row).toEqual(
      expect.objectContaining({
        id: created.body.id,
        name: created.body.name,
        quantity: 10,
      })
    );
  });

  it('allows admin to create inventory item', async () => {
    const res = await createInventoryItem(app, adminToken, 22, uniqueItemName('InvCreate'));

    expect(res.statusCode).toBe(201);
    expect(res.body).toEqual(
      expect.objectContaining({
        id: expect.any(String),
        name: expect.stringContaining('InvCreate'),
        quantity: 22,
      })
    );
  });

  it('rejects invalid inventory create payloads', async () => {
    const negativeQty = await request(app)
      .post('/api/inventory')
      .set('Authorization', `Bearer ${adminToken}`)
      .send({ name: uniqueItemName('InvInvalidNeg'), quantity: -1 });

    const missingName = await request(app)
      .post('/api/inventory')
      .set('Authorization', `Bearer ${adminToken}`)
      .send({ quantity: 5 });

    expect(negativeQty.statusCode).toBe(400);
    expect(missingName.statusCode).toBe(400);
    expect(negativeQty.body.error.message).toBe('Validation failed');
    expect(missingName.body.error.message).toBe('Validation failed');
  });

  it('returns conflict when creating duplicate inventory item', async () => {
    const name = uniqueItemName('InvDup');
    const first = await createInventoryItem(app, adminToken, 5, name);
    const duplicate = await createInventoryItem(app, adminToken, 8, name);

    expect(first.statusCode).toBe(201);
    expect(duplicate.statusCode).toBe(409);
    expect(duplicate.body).toEqual({
      error: {
        message: 'Item already exists',
        details: null,
      },
    });
  });

  it('allows admin to update inventory item', async () => {
    const created = await createInventoryItem(app, adminToken, 11, uniqueItemName('InvUpdate'));

    const res = await request(app)
      .put(`/api/inventory/${created.body.id}`)
      .set('Authorization', `Bearer ${adminToken}`)
      .send({ quantity: 17, name: `${created.body.name}-updated` });

    expect(res.statusCode).toBe(200);
    expect(res.body).toEqual(
      expect.objectContaining({
        id: created.body.id,
        quantity: 17,
        name: `${created.body.name}-updated`,
      })
    );
  });

  it('returns 404 for update on invalid or missing inventory id', async () => {
    const res = await request(app)
      .put('/api/inventory/non-existent-id')
      .set('Authorization', `Bearer ${adminToken}`)
      .send({ quantity: 3 });

    expect(res.statusCode).toBe(404);
    expect(res.body.error.message).toBe('Inventory item not found');
  });

  it('allows admin to delete inventory item', async () => {
    const created = await createInventoryItem(app, adminToken, 13, uniqueItemName('InvDelete'));

    const res = await request(app)
      .delete(`/api/inventory/${created.body.id}`)
      .set('Authorization', `Bearer ${adminToken}`);

    expect(res.statusCode).toBe(200);
    expect(res.body).toEqual({ success: true });
  });

  it('returns 404 for delete on invalid or missing inventory id', async () => {
    const res = await request(app)
      .delete('/api/inventory/non-existent-id')
      .set('Authorization', `Bearer ${adminToken}`);

    expect(res.statusCode).toBe(404);
    expect(res.body.error.message).toBe('Inventory item not found');
  });

  it('forbids employee access to admin-only inventory mutations', async () => {
    const created = await createInventoryItem(app, adminToken, 6, uniqueItemName('InvForbidden'));

    const postRes = await request(app)
      .post('/api/inventory')
      .set('Authorization', `Bearer ${employeeToken}`)
      .send({ name: uniqueItemName('InvForbiddenPost'), quantity: 1 });

    const putRes = await request(app)
      .put(`/api/inventory/${created.body.id}`)
      .set('Authorization', `Bearer ${employeeToken}`)
      .send({ quantity: 2 });

    const deleteRes = await request(app)
      .delete(`/api/inventory/${created.body.id}`)
      .set('Authorization', `Bearer ${employeeToken}`);

    expect(postRes.statusCode).toBe(403);
    expect(putRes.statusCode).toBe(403);
    expect(deleteRes.statusCode).toBe(403);
    expect(postRes.body.error.message).toBe('Forbidden');
    expect(putRes.body.error.message).toBe('Forbidden');
    expect(deleteRes.body.error.message).toBe('Forbidden');
  });

  it('returns unauthorized error for protected inventory endpoint without token', async () => {
    const res = await request(app).get('/api/inventory');

    expect(res.statusCode).toBe(401);
    expect(res.body.error.message).toBe('Missing or invalid authorization header');
  });

  it('returns standardized 500 shape when inventory list fails unexpectedly', async () => {
    const spy = jest
      .spyOn(inventoryService, 'listInventory')
      .mockRejectedValueOnce(new Error('Simulated DB failure'));

    const res = await request(app)
      .get('/api/inventory')
      .set('Authorization', `Bearer ${adminToken}`);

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

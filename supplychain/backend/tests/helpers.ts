import request from 'supertest';
import type { Express } from 'express';

export type AuthSession = {
  adminToken: string;
  employeeToken: string;
};

export async function login(app: Express, email: string, password: string) {
  const res = await request(app).post('/api/auth/login').send({ email, password });
  return res;
}

export async function loginAsSeededUsers(app: Express): Promise<AuthSession> {
  const adminLogin = await login(app, 'admin@office.local', 'admin123');
  const employeeLogin = await login(app, 'employee@office.local', 'employee123');

  if (adminLogin.statusCode !== 200 || !adminLogin.body?.token) {
    throw new Error(`Admin login failed in test setup: ${adminLogin.statusCode}`);
  }
  if (employeeLogin.statusCode !== 200 || !employeeLogin.body?.token) {
    throw new Error(`Employee login failed in test setup: ${employeeLogin.statusCode}`);
  }

  return {
    adminToken: adminLogin.body.token,
    employeeToken: employeeLogin.body.token,
  };
}

export function uniqueItemName(prefix = 'Test Item') {
  return `${prefix}-${Date.now()}-${Math.random().toString(36).slice(2, 10)}`;
}

export async function createInventoryItem(
  app: Express,
  adminToken: string,
  quantity = 20,
  name = uniqueItemName('Inventory')
) {
  const res = await request(app)
    .post('/api/inventory')
    .set('Authorization', `Bearer ${adminToken}`)
    .send({ name, quantity });

  return res;
}

export async function createRequest(
  app: Express,
  employeeToken: string,
  payload: { remarks?: string; items: Array<{ itemId: string; quantity: number }> }
) {
  const res = await request(app)
    .post('/api/requests')
    .set('Authorization', `Bearer ${employeeToken}`)
    .send(payload);

  return res;
}

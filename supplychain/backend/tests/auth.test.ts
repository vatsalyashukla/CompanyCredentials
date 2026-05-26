import request from 'supertest';
import { createApp } from '../src/app';
import { authService } from '../src/modules/auth/service/auth.service.js';
import { login } from './helpers';

describe('Auth API', () => {
  const app = createApp();

  it('logs in with valid seeded admin credentials', async () => {
    const res = await login(app, 'admin@office.local', 'admin123');

    expect(res.statusCode).toBe(200);
    expect(res.body).toEqual(
      expect.objectContaining({
        token: expect.any(String),
        user: expect.objectContaining({
          email: 'admin@office.local',
          role: 'ADMIN',
        }),
      })
    );
  });

  it('rejects login with invalid credentials', async () => {
    const res = await login(app, 'admin@office.local', 'wrong-password');

    expect(res.statusCode).toBe(401);
    expect(res.body).toEqual({
      error: {
        message: 'Invalid credentials',
        details: null,
      },
    });
  });

  it('returns validation error for malformed login payload', async () => {
    const res = await login(app, 'not-an-email', '123');

    expect(res.statusCode).toBe(400);
    expect(res.body.error.message).toBe('Validation failed');
    expect(res.body.error.details).toEqual(expect.any(Object));
  });

  it('returns standardized 500 shape when auth service fails unexpectedly', async () => {
    const spy = jest
      .spyOn(authService, 'login')
      .mockRejectedValueOnce(new Error('Simulated DB failure'));

    const res = await request(app).post('/api/auth/login').send({
      email: 'admin@office.local',
      password: 'admin123',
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

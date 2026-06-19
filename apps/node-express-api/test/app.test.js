const request = require('supertest');
const { createApp } = require('../src/app');

const app = createApp();

describe('node-express-api', () => {
  test('GET /health returns service status', async () => {
    const response = await request(app).get('/health');

    expect(response.status).toBe(200);
    expect(response.body).toEqual({ status: 'ok', service: 'node-express-api' });
  });

  test('GET /profile/:id returns a known profile', async () => {
    const response = await request(app).get('/profile/1001');

    expect(response.status).toBe(200);
    expect(response.body).toEqual({ id: '1001', name: 'Ada Lovelace', role: 'engineer' });
  });

  test('POST /login returns a lab token for demo credentials', async () => {
    const response = await request(app)
      .post('/login')
      .send({ username: 'devsecops', password: 'lab-password' });

    expect(response.status).toBe(200);
    expect(response.body).toEqual({ token: 'lab-session-token', user: 'devsecops' });
  });

  test('POST /login rejects invalid credentials', async () => {
    const response = await request(app)
      .post('/login')
      .send({ username: 'devsecops', password: 'wrong' });

    expect(response.status).toBe(401);
    expect(response.body).toEqual({ error: 'invalid_credentials' });
  });
});

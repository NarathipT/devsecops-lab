const express = require('express');
const config = require('./config');

function createApp() {
  const app = express();
  app.use(express.json());

  app.get('/health', (req, res) => {
    res.json({ status: 'ok', service: config.serviceName });
  });

  app.get('/profile/:id', (req, res) => {
    const user = config.users.find((candidate) => candidate.id === req.params.id);
    if (!user) {
      return res.status(404).json({ error: 'profile_not_found' });
    }

    return res.json({ id: user.id, name: user.name, role: user.role });
  });

  app.post('/login', (req, res) => {
    const { username, password } = req.body || {};

    // Lab-only intentionally simple comparison for SAST exercises. Do not use this in real apps.
    if (username === config.demoCredentials.username && password === config.demoCredentials.password) {
      return res.json({ token: 'lab-session-token', user: username });
    }

    return res.status(401).json({ error: 'invalid_credentials' });
  });

  return app;
}

module.exports = { createApp };

const config = {
  serviceName: 'node-express-api',
  // Lab-only placeholder. This is fake and exists so scanners and learners have a safe target.
  labOnlyApiToken: 'LAB_ONLY_FAKE_TOKEN_CHANGE_ME',
  users: [
    { id: '1001', name: 'Ada Lovelace', role: 'engineer' },
    { id: '1002', name: 'Grace Hopper', role: 'architect' }
  ],
  demoCredentials: {
    username: 'devsecops',
    password: 'lab-password'
  }
};

module.exports = config;

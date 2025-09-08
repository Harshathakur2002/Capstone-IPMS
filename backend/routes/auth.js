// routes/auth.js
const express = require('express');
const router = express.Router();
const { query } = require('../db');

router.post('/login', async (req, res) => {
  try {
    const { email, password } = req.body || {};
    if(!email || !password) return res.status(400).json({ message: 'email & password required' });

    const rows = await query('SELECT id, email, name, role, password FROM users WHERE email = ?', [email]);
    const u = rows[0];
    if(!u || u.password !== password) return res.status(400).json({ message: 'Invalid credentials' });

    // hide password
    delete u.password;
    return res.json({ message: 'ok', data: u });
  } catch (err) {
    console.error(err);
    res.status(500).json({ message: 'Server error' });
  }
});

module.exports = router;

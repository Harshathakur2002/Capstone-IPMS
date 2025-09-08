// routes/claims.js
const express = require('express');
const router = express.Router();
const { query } = require('../db');
const { hasRole } = require('../helpers');

// submit claim
router.post('/', async (req, res) => {
  try {
    const { policyId, amount, description } = req.body;
    if(!policyId || !amount) return res.status(400).json({ message: 'policyId and amount required' });

    const submittedAt = new Date().toISOString().slice(0,19).replace('T',' ');
    const status = 'SUBMITTED';
    const result = await query(
      'INSERT INTO claims (policyId, amount, description, status, submittedAt) VALUES (?, ?, ?, ?, ?)',
      [policyId, amount, description || null, status, submittedAt]
    );
    const id = result.insertId;
    const saved = (await query('SELECT * FROM claims WHERE id = ?', [id]))[0];
    res.json({ message: 'submitted', data: saved });
  } catch (err) { console.error(err); res.status(500).json({ message: 'Server error' }); }
});

// list claims
router.get('/', async (req, res) => {
  try {
    const rows = await query('SELECT * FROM claims ORDER BY id DESC');
    res.json({ message: 'ok', data: rows });
  } catch (err) { console.error(err); res.status(500).json({ message: 'Server error' }); }
});

// update status (ADMIN/AGENT)
router.post('/:id/status', async (req, res) => {
  try {
    const role = req.header('X-USER-ROLE');
    if(!hasRole(role, 'ADMIN', 'AGENT')) return res.status(403).json({ message: 'Forbidden' });

    const id = req.params.id;
    const { status } = req.body;
    if(!status) return res.status(400).json({ message: 'status required' });

    await query('UPDATE claims SET status = ? WHERE id = ?', [status.toUpperCase(), id]);
    const updated = (await query('SELECT * FROM claims WHERE id = ?', [id]))[0];
    res.json({ message: 'updated', data: updated });
  } catch (err) { console.error(err); res.status(500).json({ message: 'Server error' }); }
});

module.exports = router;

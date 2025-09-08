// routes/payments.js
const express = require('express');
const router = express.Router();
const { query } = require('../db');

router.post('/process', async (req, res) => {
  try {
    const { policyId, amount, simulate } = req.body || {};
    if(policyId == null || amount == null) return res.status(400).json({ message: 'policyId and amount required' });

    let success;
    if(simulate === 'success') success = true;
    else if(simulate === 'fail') success = false;
    else success = Number(amount) % 2 === 0;

    const status = success ? 'SUCCESS' : 'FAILED';
    const now = new Date().toISOString().slice(0,19).replace('T',' ');
    const result = await query('INSERT INTO payments (policyId, amount, status, createdAt) VALUES (?, ?, ?, ?)', [policyId, amount, status, now]);
    const saved = (await query('SELECT * FROM payments WHERE id = ?', [result.insertId]))[0];

    res.json({ message: 'processed', data: { policyId, amount, status: saved.status, transactionId: saved.id }});
  } catch (err) { console.error(err); res.status(500).json({ message: 'Server error' }); }
});

module.exports = router;

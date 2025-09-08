// routes/policies.js
const express = require('express');
const router = express.Router();
const { query } = require('../db');
const { calculatePremium, hasRole } = require('../helpers');

// create policy (ADMIN/AGENT)
router.post('/', async (req, res) => {
  try {
    const role = req.header('X-USER-ROLE');
    if(!hasRole(role, 'ADMIN', 'AGENT')) return res.status(403).json({ message: 'Forbidden' });

    const { policyType, holderName, age, coverage } = req.body;
    const coverageAmount=coverage;
    if(!policyType || !holderName || !coverageAmount) return res.status(400).json({ message: 'Missing fields' });

    const premium = calculatePremium(policyType, age, coverageAmount);
    const startDate = new Date().toISOString().slice(0,10);
    const end = new Date();
    end.setFullYear(end.getFullYear() + 1);
    const endDate = end.toISOString().slice(0,10);
    const status = 'ACTIVE';

    const result = await query(
      `INSERT INTO policies (policyType, holderName, age, coverageAmount, premium, status, startDate, endDate)
       VALUES (?, ?, ?, ?, ?, ?, ?, ?)`,
      [policyType.toUpperCase(), holderName, age || null, coverageAmount, premium, status, startDate, endDate]
    );

    const id = result.insertId;
    const newRow = (await query('SELECT * FROM policies WHERE id = ?', [id]))[0];
    res.json({ message: 'created', data: newRow });
  } catch (err) {
    console.error(err);
    res.status(500).json({ message: 'Server error' });
  }
});
// backend: routes/policies.js (or wherever your router is)
router.post('/:id/renew', async (req, res) => {
  try {
    const role = req.header('X-USER-ROLE');
    if (!hasRole(role, 'ADMIN', 'AGENT')) return res.status(403).json({ message: 'Forbidden' });

    const { id } = req.params;
    const rows = await query('SELECT * FROM policies WHERE id = ?', [id]);
    if (!rows.length) return res.status(404).json({ message: 'Policy not found' });

    const policy = rows[0];

    // Only allow renew when Expired. Change if you want to allow other flows.
    if (policy.status !== 'EXPIRED') {
      return res.status(400).json({ message: 'Only EXPIRED policies can be renewed' });
    }

    // New dates
    const start = new Date();
    const end = new Date();
    end.setFullYear(end.getFullYear() + 1);
    const startDate = start.toISOString().slice(0, 10); // YYYY-MM-DD
    const endDate = end.toISOString().slice(0, 10);

    // Recompute premium (uses same function as create)
    const premium = calculatePremium(policy.policyType, policy.age, policy.coverageAmount);

    await query(
      `UPDATE policies
       SET startDate = ?, endDate = ?, premium = ?, status = ?
       WHERE id = ?`,
      [startDate, endDate, premium, 'ACTIVE', id]
    );

    const updated = (await query('SELECT * FROM policies WHERE id = ?', [id]))[0];
    res.json({ message: 'renewed', data: updated });
  } catch (err) {
    console.error(err);
    res.status(500).json({ message: 'Server error' });
  }
});

// list policies
router.get('/', async (req, res) => {
  try {
    const rows = await query('SELECT * FROM policies ORDER BY id DESC');
    res.json({ message: 'ok', data: rows });
  } catch (err) { console.error(err); res.status(500).json({ message: 'Server error' }); }
});

// get policy by id
router.get('/:id', async (req, res) => {
  const id = req.params.id;
  try {
    const rows = await query('SELECT * FROM policies WHERE id = ?', [id]);
    if(!rows.length) return res.status(404).json({ message: 'Policy not found' });
    res.json({ message: 'ok', data: rows[0] });
  } catch (err) { console.error(err); res.status(500).json({ message: 'Server error' }); }
});

// premium calculation
router.get('/calculate', async (req, res) => {
  try {
    const { policyType, age, coverage } = req.query;
    if(!coverage) return res.status(400).json({ message: 'coverage required' });
    const premium = calculatePremium(policyType, Number(age), Number(coverage));
    res.json({ message: 'ok', data: premium });
  } catch (err) { console.error(err); res.status(500).json({ message: 'Server error' }); }
});

// renew policy (ADMIN/AGENT)
router.post('/:id/renew', async (req, res) => {
  try {
    const role = req.header('X-USER-ROLE');
    if(!hasRole(role, 'ADMIN', 'AGENT')) return res.status(403).json({ message: 'Forbidden' });

    const id = req.params.id;
    const rows = await query('SELECT * FROM policies WHERE id = ?', [id]);
    if(!rows.length) return res.status(404).json({ message: 'Policy not found' });

    const startDate = new Date().toISOString().slice(0,10);
    const end = new Date();
    end.setFullYear(end.getFullYear() + 1);
    const endDate = end.toISOString().slice(0,10);

    await query('UPDATE policies SET status = ?, startDate = ?, endDate = ? WHERE id = ?', ['ACTIVE', startDate, endDate, id]);
    const updated = (await query('SELECT * FROM policies WHERE id = ?', [id]))[0];
    res.json({ message: 'renewed', data: updated });
  } catch (err) { console.error(err); res.status(500).json({ message: 'Server error' }); }
});

// manual expire-check (ADMIN)
router.post('/admin/expire-check', async (req, res) => {
  try {
    const role = req.header('X-USER-ROLE');
    if(!hasRole(role, 'ADMIN')) return res.status(403).json({ message: 'Forbidden' });

    const today = new Date().toISOString().slice(0,10);
    await query('UPDATE policies SET status = ? WHERE endDate < ? AND status != ?', ['EXPIRED', today, 'EXPIRED']);
    res.json({ message: 'ok', data: 'expire-check done' });
  } catch (err) { console.error(err); res.status(500).json({ message: 'Server error' }); }
});

module.exports = router;

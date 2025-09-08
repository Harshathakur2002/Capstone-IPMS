import React, { useState } from 'react'
import api from '../api/api'
import { useNavigate } from 'react-router-dom'

export default function ClaimForm() {
  const [policyId, setPolicyId] = useState('')
  const [amount, setAmount] = useState(0)
  const [desc, setDesc] = useState('')
  const [msg, setMsg] = useState(null)
  const nav = useNavigate()

  const submit = async (e) => {
    e.preventDefault()
    try {
      const res = await api.post('/claims', { policyId: Number(policyId), amount, description: desc })
      setMsg('Claim submitted. ID: ' + res.data.data.id)
      nav('/claims')
    } catch (err) {
      setMsg('Error: ' + (err.response?.data?.message || err.message))
    }
  }

  return (
    <form onSubmit={submit}>
      <h3>Submit Claim</h3>

      <div>
        <label htmlFor="policyId">Policy ID</label>
        <input 
          id="policyId"
          className="input"
          value={policyId}
          onChange={e => setPolicyId(e.target.value)} 
        />
      </div>

      <div style={{ marginTop: 8 }}>
        <label htmlFor="amount">Amount</label>
        <input 
          id="amount"
          type="number" 
          className="input" 
          value={amount} 
          onChange={e => setAmount(e.target.value)} 
        />
      </div>

      <div style={{ marginTop: 8 }}>
        <label htmlFor="description">Description</label>
        <textarea 
          id="description"
          className="input" 
          value={desc} 
          onChange={e => setDesc(e.target.value)} 
        />
      </div>

      <div style={{ marginTop: 12 }}>
        <button id="submitClaimBtn" className="btn" type="submit">
          Submit Claim
        </button>
      </div>

      {msg && <div className="small" style={{ marginTop: 8 }}>{msg}</div>}
    </form>
  )
}

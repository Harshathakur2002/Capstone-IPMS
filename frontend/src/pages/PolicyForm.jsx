import React, { useState } from 'react'
import api from '../api/api'
import { useNavigate } from 'react-router-dom'

export default function PolicyForm({ user }){
  const [holderName, setHolderName] = useState('')
  const [age, setAge] = useState(30)
  const [coverage, setCoverage] = useState(100000)
  const [policyType, setPolicyType] = useState('LIFE')
  const [message, setMessage] = useState(null)
  const nav = useNavigate()

  const submit = async (e) => {
    e.preventDefault()
    try {
      const res = await api.post('/policies', { holderName, age: Number(age), coverage: Number(coverage), policyType })
      setMessage('Created: ID ' + res.data.data.id)
      nav('/policies')
    } catch (err) {
      setMessage('Error: ' + (err.response?.data?.message || err.message))
    }
  }

  return (
    <form onSubmit={submit}>
      <h3>Create Policy</h3>
      <div>
        <label htmlFor="holderName">Holder Name</label>
        <input id="holderName" name="holderName" className="input" value={holderName} onChange={e=>setHolderName(e.target.value)} />
      </div>
      <div style={{marginTop:8}}>
        <label htmlFor="age">Age</label>
        <input id="age" name="age" type="number" className="input" value={age} onChange={e=>setAge(e.target.value)} />
      </div>
      <div style={{marginTop:8}}>
        <label htmlFor="coverage">Coverage Amount</label>
        <input id="coverage" name="coverage" type="number" className="input" value={coverage} onChange={e=>setCoverage(e.target.value)} />
      </div>
      <div style={{marginTop:8}}>
        <label htmlFor="policyType">Policy Type</label>
        <select id="policyType" name="policyType" className="select" value={policyType} onChange={e=>setPolicyType(e.target.value)}>
          <option value="LIFE">Life</option>
          <option value="HEALTH">Health</option>
          <option value="VEHICLE">Vehicle</option>
        </select>
      </div>

      <div style={{marginTop:12}}>
        <button id="createBtn" className="btn" type="submit">Create</button>
      </div>
      {message && <div style={{marginTop:8}} className="small">{message}</div>}
    </form>
  )
}

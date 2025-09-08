import React, { useEffect, useState } from 'react'
import api from '../api/api'

export default function Claims({user}){
  const [claims, setClaims] = useState([])

  useEffect(()=> {
    api.get('/claims').then(r => setClaims(r.data.data)).catch(console.error)
  },[])

  return (
    <div>
      <h3>Claims</h3>
      <table className="table">
        <thead><tr><th>ID</th><th>Policy</th><th>Amount</th><th>Status</th></tr></thead>
        <tbody>
          {claims.map(c => (
            <tr key={c.id}><td>{c.id}</td><td>{c.policyId}</td><td>{c.amount}</td><td>{c.status}</td></tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

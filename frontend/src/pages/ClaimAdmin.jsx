import React, {useEffect, useState} from 'react'
import api from '../api/api'

export default function ClaimAdmin({ user }){
  const [claims, setClaims] = useState([])
  useEffect(()=>{ api.get('/claims').then(r=>setClaims(r.data.data)) },[])

  const update = async (id, status) => {
    await api.post(`/claims/${id}/status`, { status })
    setClaims(claims.map(c => c.id === id ? {...c, status} : c))
  }

  if(user?.role !== 'ADMIN' && user?.role !== 'AGENT') return <div>Forbidden</div>
  return (
    <div>
      <h3>Claim Admin</h3>
      <table className="table">
        <thead><tr><th>ID</th><th>Policy</th><th>Amount</th><th>Status</th><th>Actions</th></tr></thead>
        <tbody>
        {claims.map(c=>(
          <tr key={c.id}>
            <td>{c.id}</td>
            <td>{c.policyId}</td>
            <td>{c.amount}</td>
            <td>{c.status}</td>
            <td>
              <button className="btn" onClick={()=>update(c.id,'APPROVED')}>Approve</button>
              <button className="btn" onClick={()=>update(c.id,'REJECTED')}>Reject</button>
            </td>
          </tr>
        ))}
        </tbody>
      </table>
    </div>
  )
}

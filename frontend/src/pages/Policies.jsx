import React, { useEffect, useState } from 'react'
import api from '../api/api'
import { Link } from 'react-router-dom'

export default function Policies({ user }) {
  const [policies, setPolicies] = useState([])
  const [loading, setLoading] = useState(false)

  useEffect(() => { fetchPolicies() }, [])

  async function fetchPolicies() {
    setLoading(true)
    try {
      const r = await api.get('/policies')
      setPolicies(r.data.data || [])
    } catch (err) {
      console.error(err)
      alert('Failed to load policies')
    } finally {
      setLoading(false)
    }
  }

  const renew = async (id) => {
    if (!window.confirm('Renew this policy for 1 year?')) return
    try {
      // send role header if your api uses X-USER-ROLE; otherwise auth headers
      await api.post(`/policies/${id}/renew`)
      // simple approach: re-fetch the list so data comes from server (premium/start/end)
      await fetchPolicies()
      alert('Policy renewed')
    } catch (err) {
      console.error(err)
      const msg = err?.response?.data?.message || 'Renew failed'
      alert(msg)
    }
  }

  const fmtDate = (d) => {
    if (!d) return '-'
    const dt = new Date(d)
    return dt.toLocaleDateString() // or customize format
  }

  const fmtMoney = (n) => {
    if (n == null) return '-'
    return Number(n).toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 })
  }

  return (
    <div>
      <h3>Policies</h3>
      {loading ? <div>Loading…</div> : (
      <table className="table">
        <thead>
          <tr>
            <th>ID</th><th>Type</th><th>Holder</th><th>Age</th>
            <th>Coverage</th><th>Premium</th><th>Start</th><th>End</th><th>Status</th><th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {policies.map(p => (
            <tr key={p.id} data-holder={p.holderName}>
              <td>{p.id}</td>
              <td>{p.policyType}</td>
              <td>{p.holderName}</td>
              <td>{p.age ?? '-'}</td>
              <td>{fmtMoney(p.coverageAmount)}</td>
              <td>{fmtMoney(p.premium)}</td>
              <td>{fmtDate(p.startDate)}</td>
              <td>{fmtDate(p.endDate)}</td>
              <td>{p.status}</td>
              <td>
                {p.status === 'EXPIRED' && (
                  <button className="btn" onClick={() => renew(p.id)}>Renew</button>
                )}
                {/* optional: details page */}
                <Link to={`/policies/${p.id}`} style={{marginLeft:8}}><button className="btn">View</button></Link>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      )}
      <div style={{ marginTop: 12 }}>
        <Link to="/policies/new"><button id="createPolicyBtn" className="btn">Create New Policy</button></Link>
      </div>
    </div>
  )
}

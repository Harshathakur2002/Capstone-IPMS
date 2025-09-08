import React from 'react'
import { Link } from 'react-router-dom'

export default function Dashboard({user}){
  return (
    <div>
      <h3>Dashboard</h3>
      <div className="row" style={{marginTop:12}}>
        <Link to="/policies"><button className="btn">Policies</button></Link>
        <Link to="/policies/new"><button className="btn" style={{background:'#10b981'}}>New Policy</button></Link>
        <Link to="/claims"><button className="btn" style={{background:'#f59e0b'}}>Claims</button></Link>
        <Link to="/claims/new"><button className="btn" style={{background:'#ef4444'}}>Submit Claim</button></Link>
      </div>
      <div style={{marginTop:16}}>
        <p className="small">Role: {user?.role || 'guest'}</p>
      </div>
    </div>
  )
}

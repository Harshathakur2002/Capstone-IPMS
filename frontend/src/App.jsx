import React, { useState } from 'react'
import { Routes, Route, Link, useNavigate } from 'react-router-dom'
import Login from './pages/Login'
import Dashboard from './pages/Dashboard'
import Policies from './pages/Policies'
import PolicyForm from './pages/PolicyForm'
import Claims from './pages/Claims'
import ClaimForm from './pages/ClaimForm'
import PremiumCalc from './pages/PremiumCalc'
import PaymentForm from './pages/PaymentForm'
import ClaimAdmin from './pages/ClaimAdmin'
import api from './api/api'

function App(){
  const [user, setUser] = useState(() => {
    const s = localStorage.getItem('user')
    return s ? JSON.parse(s) : null
  })

  const navigate = useNavigate()

  const logout = () => {
    setUser(null)
    localStorage.removeItem('user')
    navigate('/login')
  }

  return (
    <div className="container">
      <div className="header">
        <h2>Insurance Policy Management System</h2>
        <div style={{display:'flex', gap:12, alignItems:'center'}}>
          <nav style={{display:'flex', gap:8, alignItems:'center'}}>
            <Link to="/"><button className="btn">Home</button></Link>
            <Link to="/policies"><button className="btn">Policies</button></Link>
            <Link to="/policies/new"><button className="btn" style={{background:'#10b981'}}>New Policy</button></Link>
            <Link to="/claims"><button className="btn" style={{background:'#f59e0b'}}>Claims</button></Link>
            <Link to="/claims/new"><button className="btn" style={{background:'#ef4444'}}>Submit Claim</button></Link>
            <Link to="/premium-calc"><button className="btn">Premium Calc</button></Link>
            <Link to="/payments"><button className="btn">Payments</button></Link>
            {/* show admin panel link only for ADMIN or AGENT */}
            {user && (user.role === 'ADMIN' || user.role === 'AGENT') && (
              <Link to="/claims/admin"><button className="btn" style={{background:'#7c3aed'}}>Claim Admin</button></Link>
            )}
          </nav>

          <div style={{marginLeft: 'auto'}}>
            {user ? (
              <>
                <span className="small">Hi, {user.name} ({user.role})</span>
                <button className="btn" style={{marginLeft:12}} onClick={logout}>Logout</button>
              </>
            ) : (
              <Link to="/login"><button className="btn">Login</button></Link>
            )}
          </div>
        </div>
      </div>

      <Routes>
        <Route path="/" element={<Dashboard user={user}/>}/>
        <Route path="/login" element={<Login setUser={setUser}/>}/>
        <Route path="/policies" element={<Policies user={user}/>}/>
        <Route path="/policies/new" element={<PolicyForm user={user}/>}/>
        <Route path="/claims" element={<Claims user={user}/>}/>
        <Route path="/claims/new" element={<ClaimForm user={user}/>}/>
        <Route path="/premium-calc" element={<PremiumCalc />}/>
        <Route path="/payments" element={<PaymentForm />}/>
        <Route path="/claims/admin" element={<ClaimAdmin user={user}/>}/>
      </Routes>
    </div>
  )
}

export default App

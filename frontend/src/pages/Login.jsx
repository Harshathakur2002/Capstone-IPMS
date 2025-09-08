import React, { useState } from 'react'
import api from '../api/api'
import { useNavigate } from 'react-router-dom'

export default function Login({ setUser }){
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState(null)
  const nav = useNavigate()

  const submit = async (e) => {
    e.preventDefault()
    try {
      const res = await api.post('/auth/login', { email, password })
      const u = res.data.data
      setUser(u)
      localStorage.setItem('user', JSON.stringify(u))
      nav('/policies')
    } catch (err) {
      setError(err.response?.data?.message || 'Login failed')
    }
  }
return (
  <form onSubmit={submit}>
    <h3>Login</h3>
    <div>
      <label htmlFor="email">Email</label>
      <input id="email" name="email" className="input" value={email}
             onChange={e => setEmail(e.target.value)} />
    </div>

    <div style={{ marginTop: 8 }}>
      <label htmlFor="password">Password</label>
      <input id="password" name="password" type="password" className="input"
             value={password} onChange={e => setPassword(e.target.value)} />
    </div>

    {error && <div className="error">{error}</div>}

    <div style={{ marginTop: 12 }}>
      <button id="loginBtn" className="btn" type="submit">Login</button>
    </div>

    <div className="small" style={{ marginTop: 8 }}>
      Sample users: <br />
      admin: admin@demo / pass <br /> user: user@demo / pass
    </div>
  </form>
)

}

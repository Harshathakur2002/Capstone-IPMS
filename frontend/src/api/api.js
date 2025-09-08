import axios from 'axios'

const API = axios.create({
  baseURL: import.meta.env.VITE_API_URL || 'http://localhost:8081/api',
  headers: { 'Content-Type': 'application/json' }
})

// attach demo role header automatically from stored user
API.interceptors.request.use(cfg => {
  try {
    const s = localStorage.getItem('user')
    if (s) {
      const u = JSON.parse(s)
      if (u?.role) cfg.headers['X-USER-ROLE'] = u.role
      if (u?.email) cfg.headers['X-USER-EMAIL'] = u.email
    }
  } catch (e) {
    // ignore parse errors
  }
  return cfg
}, error => Promise.reject(error))

export default API

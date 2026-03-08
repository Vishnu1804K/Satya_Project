import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../hooks/useAuth'

export default function LoginPage() {
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState('')
  const { login } = useAuth()
  const navigate = useNavigate()

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setError('')
    try {
      await login(email, password)
      navigate('/dashboard')
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Login failed')
    }
  }

  return (
    <div className="auth-card">
      <span className="auth-logo" aria-hidden>𝕏</span>
      <h1 className="auth-title">Sign in to Twitter</h1>
      <form onSubmit={handleSubmit}>
        {error && <div className="auth-error" role="alert">{error}</div>}
        <div style={{ marginBottom: '1rem' }}>
          <input
            id="email"
            type="email"
            className="input-twitter"
            placeholder="Email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />
        </div>
        <div style={{ marginBottom: '1rem' }}>
          <input
            id="password"
            type="password"
            className="input-twitter"
            placeholder="Password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />
        </div>
        <button type="submit" className="btn btn-twitter w-100" style={{ marginBottom: '1rem' }}>
          Log in
        </button>
        <p className="auth-footer">
          Don&apos;t have an account? <Link to="/register">Sign up</Link>
        </p>
      </form>
    </div>
  )
}

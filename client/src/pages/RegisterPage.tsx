import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../hooks/useAuth'

export default function RegisterPage() {
  const [firstName, setFirstName] = useState('')
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [confirmPassword, setConfirmPassword] = useState('')
  const [error, setError] = useState('')
  const [confirmError, setConfirmError] = useState('')
  const { register } = useAuth()
  const navigate = useNavigate()

  const handleConfirmChange = (value: string) => {
    setConfirmPassword(value)
    setConfirmError(value && password && value !== password ? 'Passwords do not match' : '')
  }

  const handlePasswordChange = (value: string) => {
    setPassword(value)
    if (confirmPassword) setConfirmError(value !== confirmPassword ? 'Passwords do not match' : '')
  }

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setError('')
    if (password !== confirmPassword) {
      setConfirmError('Passwords do not match')
      return
    }
    try {
      await register(firstName, email, password, confirmPassword)
      navigate('/dashboard')
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Registration failed')
    }
  }

  return (
    <div className="auth-card">
      <span className="auth-logo" aria-hidden>𝕏</span>
      <h1 className="auth-title">Create your account</h1>
      <form onSubmit={handleSubmit}>
        {error && <div className="auth-error" role="alert">{error}</div>}
        <div style={{ marginBottom: '1rem' }}>
          <input
            id="firstName"
            type="text"
            className="input-twitter"
            placeholder="First name (e.g. John)"
            value={firstName}
            onChange={(e) => setFirstName(e.target.value)}
            required
          />
          <p className="auth-hint">Letters only; each word capitalized.</p>
        </div>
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
          <p className="auth-hint">Use .com, .org, or .in domain.</p>
        </div>
        <div style={{ marginBottom: '1rem' }}>
          <input
            id="password"
            type="password"
            className="input-twitter"
            placeholder="Password (8–16 chars)"
            value={password}
            onChange={(e) => handlePasswordChange(e.target.value)}
            minLength={8}
            maxLength={16}
            required
          />
          <p className="auth-hint">Upper, lower, digit, special character.</p>
        </div>
        <div style={{ marginBottom: '1rem' }}>
          <input
            id="confirmPassword"
            type="password"
            className="input-twitter"
            placeholder="Confirm password"
            value={confirmPassword}
            onChange={(e) => handleConfirmChange(e.target.value)}
            required
          />
          {confirmError && <div className="auth-error">{confirmError}</div>}
        </div>
        <button
          type="submit"
          className="btn btn-twitter w-100"
          style={{ marginBottom: '1rem' }}
          disabled={!!confirmError}
        >
          Next
        </button>
        <p className="auth-footer">
          Already have an account? <Link to="/login">Log in</Link>
        </p>
      </form>
    </div>
  )
}

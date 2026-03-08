import { Link } from 'react-router-dom'

export default function Topbar() {
  return (
    <header className="topbar">
      <Link to="/" className="topbar-brand">
        𝕏
      </Link>
      <div style={{ display: 'flex', gap: '0.5rem', alignItems: 'center' }}>
        <Link to="/login" className="btn btn-outline-twitter">
          Log in
        </Link>
        <Link to="/register" className="btn btn-twitter">
          Sign up
        </Link>
      </div>
    </header>
  )
}

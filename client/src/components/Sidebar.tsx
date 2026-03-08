import { Link, useLocation, useNavigate } from 'react-router-dom'
import { useAuth } from '../hooks/useAuth'

export default function Sidebar() {
  const { user, logout } = useAuth()
  const location = useLocation()
  const navigate = useNavigate()

  const handleLogout = () => {
    logout()
    navigate('/')
  }

  const navItems = [
    { to: '/', label: 'Home', icon: '⌂' },
    { to: '/dashboard', label: 'Dashboard', icon: '◆' },
  ]

  return (
    <aside className="sidebar">
      <Link to="/" className="sidebar-logo" aria-label="Twitter">
        𝕏
      </Link>
      <nav className="sidebar-nav">
        {navItems.map(({ to, label, icon }) => (
          <Link
            key={to}
            to={to}
            className={`sidebar-link ${location.pathname === to ? 'active' : ''}`}
          >
            <span aria-hidden>{icon}</span>
            <span>{label}</span>
          </Link>
        ))}
      </nav>
      {user && (
        <>
          <div style={{ marginTop: 'auto', padding: '0.75rem 0' }}>
            <span className="tweet-meta" style={{ paddingLeft: '1rem' }}>
              @{user.username}
            </span>
          </div>
          <button
            type="button"
            className="sidebar-link"
            onClick={handleLogout}
            style={{ background: 'none', border: 'none', cursor: 'pointer', textAlign: 'left', width: '100%' }}
          >
            <span aria-hidden>⎋</span>
            <span>Log out</span>
          </button>
        </>
      )}
    </aside>
  )
}

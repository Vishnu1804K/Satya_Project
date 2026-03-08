import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../hooks/useAuth'

export default function Navbar() {
  const { user, logout } = useAuth()
  const navigate = useNavigate()

  const handleLogout = () => {
    logout()
    navigate('/')
  }

  return (
    <nav className="navbar navbar-expand-lg navbar-light bg-light border-bottom">
      <div className="container">
        <Link className="navbar-brand" to="/">
          Twitter
        </Link>
        <div className="navbar-nav ms-auto">
          {user ? (
            <>
              <Link className="nav-link" to="/dashboard">
                Dashboard
              </Link>
              <span className="nav-link">{user.firstName}</span>
              <button type="button" className="btn btn-outline-secondary btn-sm ms-2" onClick={handleLogout}>
                Log Out
              </button>
            </>
          ) : (
            <>
              <Link className="nav-link" to="/login">
                Log In
              </Link>
              <Link className="btn btn-primary btn-sm ms-2" to="/register">
                Sign Up
              </Link>
            </>
          )}
        </div>
      </div>
    </nav>
  )
}

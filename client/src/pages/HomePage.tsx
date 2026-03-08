import { Link } from 'react-router-dom'
import { useAuth } from '../hooks/useAuth'

export default function HomePage() {
  const { user } = useAuth()

  return (
    <div className="landing-wrap">
      <div className="landing-left">
        <div className="landing-left-inner">
          <span className="landing-logo" aria-hidden>𝕏</span>
          <h1 className="landing-title">Happening now</h1>
          <p className="landing-subtitle">Join today.</p>
        </div>
      </div>
      <div className="landing-right">
        <div className="landing-cta-card">
          {user ? (
            <>
              <h2 className="landing-cta-title">Welcome back.</h2>
              <div className="landing-cta-buttons">
                <Link to="/dashboard" className="btn btn-twitter">
                  Go to Dashboard
                </Link>
              </div>
            </>
          ) : (
            <>
              <h2 className="landing-cta-title">Join Twitter today</h2>
              <div className="landing-cta-buttons">
                <Link to="/register" className="btn btn-twitter">
                  Create account
                </Link>
                <div className="landing-divider">
                  <span>or</span>
                </div>
                <Link to="/login" className="btn btn-outline-twitter">
                  Sign in
                </Link>
              </div>
              <p className="auth-hint">
                By signing up, you agree to the Terms of Service and Privacy Policy.
              </p>
            </>
          )}
        </div>
      </div>
    </div>
  )
}

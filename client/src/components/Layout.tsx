import { Outlet } from 'react-router-dom'
import { useAuth } from '../hooks/useAuth'
import Sidebar from './Sidebar'
import Topbar from './Topbar'

export default function Layout() {
  const { user } = useAuth()

  if (user) {
    return (
      <div className="app-layout">
        <Sidebar />
        <main className="main-content">
          <Outlet />
        </main>
      </div>
    )
  }

  return (
    <>
      <Topbar />
      <div className="app-layout auth-layout">
        <main className="main-content">
          <Outlet />
        </main>
      </div>
    </>
  )
}

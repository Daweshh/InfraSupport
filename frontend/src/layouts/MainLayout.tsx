/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { NavLink, Outlet } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function MainLayout() {
  const { user, logout } = useAuth()

  // FR/EN: Rendu JSX de l interface. / JSX UI rendering.
  return (
    <div className="app-shell">
      <aside className="sidebar">
        <h2>IntraSupport</h2>
        <nav>
          <NavLink to="/dashboard">Dashboard</NavLink>
          <NavLink to="/tickets">Tickets</NavLink>
          {(user?.role === 'ADMIN' || user?.role === 'TECHNICIAN') && <NavLink to="/users">Users</NavLink>}
        </nav>
        <div className="sidebar-footer">
          <p>{user?.firstName} {user?.lastName}</p>
          <small>{user?.role}</small>
          <button onClick={logout}>Logout</button>
        </div>
      </aside>
      <main className="content">
        <Outlet />
      </main>
    </div>
  )
}

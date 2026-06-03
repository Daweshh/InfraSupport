/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { Navigate, Route, Routes } from 'react-router-dom'
import ProtectedRoute from './components/ProtectedRoute'
import MainLayout from './layouts/MainLayout'
import LoginPage from './pages/LoginPage'
import DashboardPage from './pages/DashboardPage'
import TicketsPage from './pages/TicketsPage'
import TicketDetailPage from './pages/TicketDetailPage'
import TicketFormPage from './pages/TicketFormPage'
import UsersPage from './pages/UsersPage'
import NotFoundPage from './pages/NotFoundPage'

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function App() {
  // FR/EN: Rendu JSX de l interface. / JSX UI rendering.
  return (
    <Routes>
      {/* Public route: no token required */}
      <Route path="/login" element={<LoginPage />} />
      <Route
        path="/"
        element={
          // All child routes below are protected by JWT presence.
          <ProtectedRoute>
            <MainLayout />
          </ProtectedRoute>
        }
      >
        {/* Default redirect when user opens "/" */}
        <Route index element={<Navigate to="/dashboard" replace />} />
        {/* Main business pages */}
        <Route path="dashboard" element={<DashboardPage />} />
        <Route path="tickets" element={<TicketsPage />} />
        <Route path="tickets/new" element={<TicketFormPage />} />
        <Route path="tickets/:id" element={<TicketDetailPage />} />
        <Route path="tickets/:id/edit" element={<TicketFormPage />} />
        <Route path="users" element={<UsersPage />} />
      </Route>
      {/* Fallback route for unknown URLs */}
      <Route path="*" element={<NotFoundPage />} />
    </Routes>
  )
}

/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { ReactElement } from 'react'
import { Navigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function ProtectedRoute({ children }: { children: ReactElement }) {
  const { token } = useAuth()
  if (!token) return <Navigate to="/login" replace />
  return children
}

/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { Link } from 'react-router-dom'

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function NotFoundPage() {
  // FR/EN: Rendu JSX de l interface. / JSX UI rendering.
  return (
    <div className="card">
      <h1>404 - Page not found</h1>
      <Link to="/dashboard">Back to dashboard</Link>
    </div>
  )
}

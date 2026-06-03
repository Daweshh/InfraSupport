/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { useEffect, useState } from 'react'
import { dashboardService } from '../services/apiService'
import { DashboardSummary } from '../types'

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function DashboardPage() {
  const [summary, setSummary] = useState<DashboardSummary | null>(null)

  // FR/EN: Execute au montage ou changement de dependances. / Runs on mount or dependency change.
  useEffect(() => {
    dashboardService.summary().then(setSummary)
  }, [])

  if (!summary) return <p>Loading dashboard...</p>

  // FR/EN: Rendu JSX de l interface. / JSX UI rendering.
  return (
    <div>
      <h1>Dashboard</h1>
      <div className="grid">
        <div className="card"><h3>Total tickets</h3><p>{summary.totalTickets}</p></div>
        <div className="card"><h3>In progress</h3><p>{summary.inProgressTickets}</p></div>
        <div className="card"><h3>Resolved</h3><p>{summary.resolvedTickets}</p></div>
        <div className="card"><h3>My created tickets</h3><p>{summary.myCreatedTickets}</p></div>
        <div className="card"><h3>My assigned tickets</h3><p>{summary.myAssignedTickets}</p></div>
      </div>
    </div>
  )
}

/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { ticketService } from '../services/apiService'
import { Ticket } from '../types'

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function TicketsPage() {
  // Local state for loaded tickets and current filter inputs.
  const [tickets, setTickets] = useState<Ticket[]>([])
  const [keyword, setKeyword] = useState('')
  const [status, setStatus] = useState('')

  // FR/EN: Fonction asynchrone avec appel API. / Async function with API call.
  async function load() {
    // Send filters to backend as query params.
    const data = await ticketService.findAll({ keyword, status })
    // Store received list for rendering.
    setTickets(data)
  }

  // FR/EN: Execute au montage ou changement de dependances. / Runs on mount or dependency change.
  useEffect(() => {
    // Initial loading once when component mounts.
    load()
  }, [])

  // FR/EN: Rendu JSX de l interface. / JSX UI rendering.
  return (
    <div>
      <div className="row-between">
        <h1>Tickets</h1>
        <Link to="/tickets/new" className="button-link">New ticket</Link>
      </div>
      <div className="filters card">
        {/* Text filter: title + description */}
        <input value={keyword} onChange={(e) => setKeyword(e.target.value)} placeholder="Keyword" />
        {/* Status filter */}
        <select value={status} onChange={(e) => setStatus(e.target.value)}>
          <option value="">All statuses</option>
          <option value="NEW">NEW</option>
          <option value="IN_PROGRESS">IN_PROGRESS</option>
          <option value="ON_HOLD">ON_HOLD</option>
          <option value="RESOLVED">RESOLVED</option>
          <option value="CLOSED">CLOSED</option>
        </select>
        {/* Trigger a new API request with current filters */}
        <button onClick={load}>Apply filters</button>
      </div>
      <table>
        <thead><tr><th>ID</th><th>Title</th><th>Status</th><th>Priority</th><th>Category</th><th>Assigned to</th><th></th></tr></thead>
        <tbody>
          {tickets.map((ticket) => (
            <tr key={ticket.id}>
              <td>{ticket.id}</td><td>{ticket.title}</td><td>{ticket.status}</td><td>{ticket.priority}</td><td>{ticket.category}</td>
              <td>{ticket.assignedToName || '-'}</td>
              <td><Link to={`/tickets/${ticket.id}`}>Open</Link></td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

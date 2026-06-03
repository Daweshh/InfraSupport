/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { useEffect, useState } from 'react'
import { Link, useNavigate, useParams } from 'react-router-dom'
import { ticketService } from '../services/apiService'
import { Ticket, TicketHistory } from '../types'

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function TicketDetailPage() {
  const { id } = useParams()
  const navigate = useNavigate()
  const [ticket, setTicket] = useState<Ticket | null>(null)
  const [history, setHistory] = useState<TicketHistory[]>([])

  // FR/EN: Execute au montage ou changement de dependances. / Runs on mount or dependency change.
  useEffect(() => {
    if (!id) return
    ticketService.findById(Number(id)).then(setTicket)
    ticketService.history(Number(id)).then(setHistory)
  }, [id])

  // FR/EN: Fonction asynchrone avec appel API. / Async function with API call.
  async function onDelete() {
    if (!id) return
    await ticketService.remove(Number(id))
    navigate('/tickets')
  }

  if (!ticket) return <p>Loading ticket...</p>

  // FR/EN: Rendu JSX de l interface. / JSX UI rendering.
  return (
    <div>
      <div className="row-between">
        <h1>Ticket #{ticket.id}</h1>
        <div className="row-actions">
          <Link to={`/tickets/${ticket.id}/edit`} className="button-link">Edit</Link>
          <button onClick={onDelete}>Delete</button>
        </div>
      </div>
      <div className="card">
        <p><strong>Title:</strong> {ticket.title}</p>
        <p><strong>Description:</strong> {ticket.description}</p>
        <p><strong>Status:</strong> {ticket.status}</p>
        <p><strong>Priority:</strong> {ticket.priority}</p>
        <p><strong>Category:</strong> {ticket.category}</p>
      </div>
      <h2>History</h2>
      <ul className="card">
        {history.map((line) => (
          <li key={line.id}>{line.actionType} - {line.performedByName} - {new Date(line.performedAt).toLocaleString()}</li>
        ))}
      </ul>
    </div>
  )
}

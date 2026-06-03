/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { FormEvent, useEffect, useState } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import { ticketService } from '../services/apiService'

const defaultForm = {
  title: '',
  description: '',
  category: 'SOFTWARE',
  priority: 'MEDIUM',
  status: 'NEW',
  internalComment: '',
}

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function TicketFormPage() {
  const { id } = useParams()
  const isEdit = Boolean(id)
  const navigate = useNavigate()
  const [form, setForm] = useState(defaultForm)

  // FR/EN: Execute au montage ou changement de dependances. / Runs on mount or dependency change.
  useEffect(() => {
    if (id) {
      ticketService.findById(Number(id)).then((ticket) => {
        setForm({
          title: ticket.title,
          description: ticket.description,
          category: ticket.category,
          priority: ticket.priority,
          status: ticket.status,
          internalComment: ticket.internalComment || '',
        })
      })
    }
  }, [id])

  // FR/EN: Fonction asynchrone avec appel API. / Async function with API call.
  async function onSubmit(event: FormEvent) {
    event.preventDefault()
    if (isEdit && id) {
      await ticketService.update(Number(id), form)
    } else {
      await ticketService.create(form)
    }
    navigate('/tickets')
  }

  // FR/EN: Rendu JSX de l interface. / JSX UI rendering.
  return (
    <form className="card form-grid" onSubmit={onSubmit}>
      <h1>{isEdit ? 'Edit ticket' : 'Create ticket'}</h1>
      <input value={form.title} onChange={(e) => setForm({ ...form, title: e.target.value })} placeholder="Title" required />
      <textarea value={form.description} onChange={(e) => setForm({ ...form, description: e.target.value })} placeholder="Description" required />
      <select value={form.category} onChange={(e) => setForm({ ...form, category: e.target.value })}>
        <option>WORKSTATION</option><option>ACCOUNT_ACCESS</option><option>SOFTWARE</option><option>HARDWARE</option>
        <option>NETWORK</option><option>PRINTER</option><option>TELEPHONY</option><option>OTHER</option>
      </select>
      <select value={form.priority} onChange={(e) => setForm({ ...form, priority: e.target.value })}>
        <option>LOW</option><option>MEDIUM</option><option>HIGH</option><option>CRITICAL</option>
      </select>
      {isEdit && (
        <select value={form.status} onChange={(e) => setForm({ ...form, status: e.target.value })}>
          <option>NEW</option><option>IN_PROGRESS</option><option>ON_HOLD</option><option>RESOLVED</option><option>CLOSED</option>
        </select>
      )}
      <textarea value={form.internalComment} onChange={(e) => setForm({ ...form, internalComment: e.target.value })} placeholder="Internal comment" />
      <button type="submit">Save</button>
    </form>
  )
}

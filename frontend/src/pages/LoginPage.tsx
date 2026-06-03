/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { FormEvent, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function LoginPage() {
  const { login } = useAuth()
  const navigate = useNavigate()
  const [email, setEmail] = useState('admin@intrasupport.local')
  const [password, setPassword] = useState('Admin123!')
  const [error, setError] = useState('')

  // FR/EN: Fonction asynchrone avec appel API. / Async function with API call.
  async function onSubmit(event: FormEvent) {
    event.preventDefault()
    setError('')
    try {
      await login(email, password)
      navigate('/dashboard')
    } catch {
      setError('Invalid email or password')
    }
  }

  // FR/EN: Rendu JSX de l interface. / JSX UI rendering.
  return (
    <div className="login-page">
      <form className="card" onSubmit={onSubmit}>
        <h1>IntraSupport Login</h1>
        <input value={email} onChange={(e) => setEmail(e.target.value)} placeholder="Email" />
        <input type="password" value={password} onChange={(e) => setPassword(e.target.value)} placeholder="Password" />
        {error && <p className="error">{error}</p>}
        <button type="submit">Sign in</button>
      </form>
    </div>
  )
}

/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { useEffect, useState } from 'react'
import { userService } from '../services/apiService'
import { User } from '../types'

/** FR/EN: Composant principal de cette page. / Main component for this page. */
export default function UsersPage() {
  const [users, setUsers] = useState<User[]>([])

  // FR/EN: Execute au montage ou changement de dependances. / Runs on mount or dependency change.
  useEffect(() => {
    userService.findAll().then(setUsers)
  }, [])

  // FR/EN: Rendu JSX de l interface. / JSX UI rendering.
  return (
    <div>
      <h1>User Management</h1>
      <table>
        <thead><tr><th>ID</th><th>Name</th><th>Email</th><th>Role</th></tr></thead>
        <tbody>
          {users.map((user) => (
            <tr key={user.id}>
              <td>{user.id}</td>
              <td>{user.firstName} {user.lastName}</td>
              <td>{user.email}</td>
              <td>{user.role}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

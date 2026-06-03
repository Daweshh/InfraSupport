/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import { createContext, useContext, useMemo, useState } from 'react'
import { authService } from '../services/authService'
import { AuthUser } from '../types'

interface AuthContextValue {
  // Authenticated user profile.
  user: AuthUser | null
  // JWT token used for protected API calls.
  token: string | null
  // Connect user and save auth state.
  login: (email: string, password: string) => Promise<void>
  // Disconnect user and clear auth state.
  logout: () => void
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined)

const USER_KEY = 'intrasupport_user'
const TOKEN_KEY = 'intrasupport_token'

/** FR/EN: Fonction exportee reutilisable. / Reusable exported function. */
export function AuthProvider({ children }: { children: React.ReactNode }) {
  // Load persisted user from localStorage on first render.
  const [user, setUser] = useState<AuthUser | null>(() => {
    const saved = localStorage.getItem(USER_KEY)
    return saved ? JSON.parse(saved) : null
  })
  // Load persisted token from localStorage on first render.
  const [token, setToken] = useState<string | null>(() => localStorage.getItem(TOKEN_KEY))

  // FR/EN: Fonction asynchrone avec appel API. / Async function with API call.
  async function login(email: string, password: string) {
    // Call backend login endpoint.
    const data = await authService.login(email, password)
    const authUser: AuthUser = {
      userId: data.userId,
      firstName: data.firstName,
      lastName: data.lastName,
      email: data.email,
      role: data.role,
    }

    // Save auth data in React state.
    setUser(authUser)
    setToken(data.token)
    // Persist auth data to survive page refresh.
    localStorage.setItem(USER_KEY, JSON.stringify(authUser))
    localStorage.setItem(TOKEN_KEY, data.token)
  }

  function logout() {
    // Clear state and storage when user logs out.
    setUser(null)
    setToken(null)
    localStorage.removeItem(USER_KEY)
    localStorage.removeItem(TOKEN_KEY)
  }

  // Memoize context value to avoid useless re-renders.
  const value = useMemo(() => ({ user, token, login, logout }), [user, token])

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

/** FR/EN: Fonction exportee reutilisable. / Reusable exported function. */
export function useAuth() {
  const context = useContext(AuthContext)
  if (!context) {
    throw new Error('useAuth must be used within AuthProvider')
  }
  return context
}

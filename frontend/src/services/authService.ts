/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import apiClient from '../api/client'
import { LoginResponse } from '../types'

export const authService = {
  async login(email: string, password: string) {
    const { data } = await apiClient.post<LoginResponse>('/api/auth/login', { email, password })
    return data
  },
}

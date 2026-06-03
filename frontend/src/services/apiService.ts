/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
import apiClient from '../api/client'
import { DashboardSummary, Ticket, TicketHistory, User } from '../types'

export const userService = {
  async findAll() {
    const { data } = await apiClient.get<User[]>('/api/users')
    return data
  },
}

export const ticketService = {
  async findAll(params: Record<string, string>) {
    const { data } = await apiClient.get<Ticket[]>('/api/tickets', { params })
    return data
  },
  async findById(id: number) {
    const { data } = await apiClient.get<Ticket>(`/api/tickets/${id}`)
    return data
  },
  async create(payload: Record<string, unknown>) {
    const { data } = await apiClient.post<Ticket>('/api/tickets', payload)
    return data
  },
  async update(id: number, payload: Record<string, unknown>) {
    const { data } = await apiClient.put<Ticket>(`/api/tickets/${id}`, payload)
    return data
  },
  async assign(id: number, technicianId: number) {
    const { data } = await apiClient.patch<Ticket>(`/api/tickets/${id}/assign`, { technicianId })
    return data
  },
  async updateStatus(id: number, status: string, internalComment?: string) {
    const { data } = await apiClient.patch<Ticket>(`/api/tickets/${id}/status`, { status, internalComment })
    return data
  },
  async history(id: number) {
    const { data } = await apiClient.get<TicketHistory[]>(`/api/tickets/${id}/history`)
    return data
  },
  async remove(id: number) {
    await apiClient.delete(`/api/tickets/${id}`)
  },
}

export const dashboardService = {
  async summary() {
    const { data } = await apiClient.get<DashboardSummary>('/api/dashboard/summary')
    return data
  },
}

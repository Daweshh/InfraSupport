/*
  FR: Ce fichier appartient a IntraSupport.
  Il contient des commentaires pedagogiques pour un debutant.
  EN: This file belongs to IntraSupport.
  It includes beginner-friendly educational comments.
*/
export type Role = 'USER' | 'TECHNICIAN' | 'ADMIN'

export interface AuthUser {
  userId: number
  firstName: string
  lastName: string
  email: string
  role: Role
}

export interface LoginResponse extends AuthUser {
  token: string
}

export interface User {
  id: number
  firstName: string
  lastName: string
  email: string
  role: Role
  createdAt: string
}

export interface Ticket {
  id: number
  title: string
  description: string
  category: string
  priority: string
  status: string
  createdAt: string
  updatedAt: string
  creatorId: number
  creatorName: string
  assignedToId: number | null
  assignedToName: string | null
  internalComment: string | null
}

export interface TicketHistory {
  id: number
  actionType: string
  oldValue: string | null
  newValue: string | null
  performedById: number
  performedByName: string
  performedAt: string
  comment: string | null
}

export interface DashboardSummary {
  totalTickets: number
  ticketsByStatus: Record<string, number>
  ticketsByPriority: Record<string, number>
  inProgressTickets: number
  resolvedTickets: number
  myCreatedTickets: number
  myAssignedTickets: number
}

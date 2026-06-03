# API Documentation

## Auth
- `POST /api/auth/login`

Request:
```json
{ "email": "admin@intrasupport.local", "password": "Admin123!" }
```

## Users
- `GET /api/users`
- `GET /api/users/{id}`
- `POST /api/users`
- `PUT /api/users/{id}`
- `DELETE /api/users/{id}`

## Tickets
- `GET /api/tickets`
- `GET /api/tickets/{id}`
- `POST /api/tickets`
- `PUT /api/tickets/{id}`
- `DELETE /api/tickets/{id}`
- `PATCH /api/tickets/{id}/assign`
- `PATCH /api/tickets/{id}/status`
- `GET /api/tickets/{id}/history`

## Dashboard
- `GET /api/dashboard/summary`

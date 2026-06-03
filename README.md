# IntraSupport

IntraSupport is an internal web prototype for IT request tracking on a company intranet, built for BTS SIO SLAM E5.

## Project tree

- backend: Java 21 / Spring Boot 3 REST API with JWT
- frontend: React + Vite business UI
- database.sql: SQL schema creation script
- .github/workflows/ci.yml: CI workflow for build and tests

## Full architecture

```text
InfraSupport/
  backend/
    src/main/java/com/intrasupport/
      config/ controller/ dto/ entity/ enums/
      exception/ mapper/ repository/ security/ service/
    src/main/resources/application.yml
  frontend/
    src/
      api/ components/ context/ layouts/ pages/
      services/ styles/ utils/ hooks/
  database.sql
  README.md
```

## Dependencies

### Backend
- spring-boot-starter-web
- spring-boot-starter-validation
- spring-boot-starter-data-jpa
- spring-boot-starter-security
- jjwt-api / jjwt-impl / jjwt-jackson
- mariadb-java-client
- lombok
- spring-boot-starter-test, spring-security-test, h2 (test)

### Frontend
- react
- react-dom
- react-router-dom
- axios
- vite
- typescript

## Run locally

### 1) Backend
```bash
cd backend
mvn spring-boot:run
```

### 2) Frontend
```bash
cd frontend
npm install
npm run dev
```

## Demo accounts

- admin@intrasupport.local / Admin123!
- tech1@intrasupport.local / Tech123!
- tech2@intrasupport.local / Tech123!
- user1@intrasupport.local / User123!
- user2@intrasupport.local / User123!
- user3@intrasupport.local / User123!

## API overview

- POST `/api/auth/login`
- Users: `GET/POST/PUT/DELETE /api/users`
- Tickets: `GET/POST/PUT/DELETE /api/tickets`
- Ticket assign: `PATCH /api/tickets/{id}/assign`
- Ticket status: `PATCH /api/tickets/{id}/status`
- Ticket history: `GET /api/tickets/{id}/history`
- Dashboard: `GET /api/dashboard/summary`

## Database diagram (Mermaid)

```mermaid
erDiagram
    USERS ||--o{ TICKETS : creates
    USERS ||--o{ TICKETS : assigned_to
    TICKETS ||--o{ TICKET_HISTORY : has
    USERS ||--o{ TICKET_HISTORY : performs
```

## E5 capture checklist

- Login page
- Dashboard cards
- Ticket list with filters
- Ticket details + history
- Ticket create/edit form
- User management page

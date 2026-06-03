# IntraSupport Frontend

React + Vite business UI for IntraSupport.

## Stack
- React
- React Router
- Axios
- TypeScript
- CSS

## Structure
- `api`: Axios configuration
- `context`: authentication state
- `layouts`: app shell
- `pages`: business pages
- `services`: API calls
- `styles`: global styles

## Launch
```bash
npm install
npm run dev
```

## Main pages
- `/login`
- `/dashboard`
- `/tickets`
- `/tickets/:id`
- `/tickets/new`
- `/tickets/:id/edit`
- `/users`

## Environment variable (optional)
Create `.env` with:

```env
VITE_API_BASE_URL=http://localhost:8080
```

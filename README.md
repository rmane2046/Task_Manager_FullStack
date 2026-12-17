# Task Manager

A simple full-stack task management app where users can add, edit, complete and delete daily tasks.

## Features
- Add a task with title and description
- Edit and delete tasks
- Mark tasks as completed / pending
- Validation (title required, max lengths) on both frontend and backend
- Error handling with meaningful messages (400, 404, 500)

## Technologies Used
- Frontend: React.js (Vite), Fetch API, CSS
- Backend: Java 17, Spring Boot 3, Spring Data MongoDB, Bean Validation
- Database: MongoDB
- Testing: JUnit 5, Mockito
- AI tool: Code0 (VS Code extension)

> Note: The assessment mentions Node.js/Express. I used Java Spring Boot for the
> backend after approval from the Frigga Cloud team.

## Architecture
React (port 5173) --HTTP/JSON--> Spring Boot REST API (port 8080) --> MongoDB (port 27017)

Backend layers: Controller -> Service -> Repository -> MongoDB

## API Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/tasks | Get all tasks |
| GET | /api/tasks/{id} | Get one task |
| POST | /api/tasks | Create task |
| PUT | /api/tasks/{id} | Update task |
| PATCH | /api/tasks/{id}/toggle | Toggle completed |
| DELETE | /api/tasks/{id} | Delete task |

## Setup & Run
Prerequisites: Java 17, Maven, Node.js 18+, MongoDB

1. Start MongoDB (default port 27017)
2. Backend: `cd backend && mvn spring-boot:run`
3. Frontend: `cd frontend && npm install && npm run dev`
4. Open http://localhost:5173

Run tests: `cd backend && mvn test`

## Screenshots
(add 3-4 screenshots: empty state, task list, edit mode, validation error)

## AI Development Experience (Code0)
(write 2-3 honest sentences on how you used Code0 overall)

### Code0 Usage Examples
1. **Task:** ...  **How Code0 helped:** ...  **What I verified myself:** ...  **Outcome:** ...
2. **Task:** ...
3. **Task:** ...

## Testing Done
- Unit tests for the service layer (create, not found, toggle)
- Manually tested: add, edit, delete, toggle, empty title validation, backend stopped (error shown)

## Known Limitations
- No user login; all tasks are shared
- No pagination or search
- Limited automated tests (no controller/frontend tests)

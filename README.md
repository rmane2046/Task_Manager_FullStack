# Task Manager

A small full-stack app I built for the Frigga Cloud internship assessment.
It lets you keep track of your daily tasks: add them, edit them, tick them
off when done, and delete them when you don't need them anymore.

I picked a task manager because it covers everything the assessment asked
for (a UI, REST APIs, a database, validation, error handling) without
the app itself getting complicated. That left more time to write clean code
and actually test it.

> The assessment mentions the MERN stack. I used Java Spring Boot with Oracle
> instead, because that is the stack I work in.

## What it does

- Add a task with a title and an optional description
- Edit or delete an existing task
- Mark a task as done (it gets a strikethrough) or undo it
- Newest tasks show up first
- Title is required, and there are length limits (title 100, description 500).
  These are checked in the React form and again on the backend
- If something goes wrong (task not found, backend down, bad input) the
  user sees a clear message instead of a blank page

## Tech stack

| Part | What I used |
|------|-------------|
| Frontend | React (Vite), plain CSS, fetch API |
| Backend | Java 17, Spring Boot 3, Spring Data JPA (Hibernate) |
| Database | Oracle Database |
| Testing | JUnit 5, Mockito, Postman (manual) |
| AI tool | Code0 (VS Code extension) |

## How it's structured

```
React app (localhost:5173)
        |  JSON over HTTP
Spring Boot API (localhost:8080)
        |  JDBC
Oracle Database (localhost:1521)
```

The backend is split into layers so each file does one job:

- `controller` receives the HTTP request and returns the response
- `service` has the actual logic (create, update, toggle, etc.)
- `repository` talks to the Oracle database through Spring Data JPA
- `exception` handles errors in one place so the API always returns a
  clean message with the right status code (400, 404, 500)

The frontend has an `api.js` file for all the backend calls, and three small
components: `TaskForm`, `TaskList` and `TaskItem`.

## API

| Method | Endpoint | What it does |
|--------|----------|--------------|
| GET | /api/tasks | all tasks |
| GET | /api/tasks/{id} | one task |
| POST | /api/tasks | create a task |
| PUT | /api/tasks/{id} | update a task |
| PATCH | /api/tasks/{id}/toggle | flip done / not done |
| DELETE | /api/tasks/{id} | delete a task |

## Running it on your machine

You'll need Java 17, Maven, Node.js 18 or newer, and Oracle Database.

**1. Set up the database**

Start Oracle, connect as an admin user (for example SYSTEM) to the same
pluggable database your app will use, and create a user for the app:

```sql
CREATE USER taskuser IDENTIFIED BY taskpass;
GRANT CONNECT, RESOURCE TO taskuser;
ALTER USER taskuser QUOTA UNLIMITED ON USERS;
```

Then open `backend/src/main/resources/application.properties` and put in
your own details:

```
spring.datasource.url=jdbc:oracle:thin:@localhost:1521/XEPDB1
spring.datasource.username=taskuser
spring.datasource.password=taskpass
spring.jpa.hibernate.ddl-auto=update
```

Change `XEPDB1` to your own service name if it is different (for example
`XE` or `ORCL`). The `tasks` table is created automatically the first time
the backend starts.

**2. Start the backend**

```
cd backend
mvn spring-boot:run
```

**3. Start the frontend** (in a second terminal)

```
cd frontend
npm install
npm run dev
```

**4. Open the app**

Go to http://localhost:5173

To run the backend tests:

```
cd backend
mvn test
```

## Screenshots

**Empty state**

![Empty state](screenshot/Test-1.png)

**Task list**

![Task list](screenshot/Test-2.png)

**Editing a task**

![Editing a task](screenshot/Test-4.png)

**Validation error**

![Validation error](screenshot/error.png)

## How I used Code0

I used Code0 mostly as a helper for understanding and checking my work, not
as something that writes the whole project for me. I'd ask it to explain a
part of the code, review something I'd written, or help me work out an error,
and then I'd test the result myself before keeping any of it. A few of its
suggestions I changed or skipped, and those are noted below.

### Where Code0 helped

**1. Understanding the global exception handler**
- What I asked: why the project uses one `GlobalExceptionHandler` class
  instead of try/catch inside every controller method.
- What it gave me: an explanation that `@RestControllerAdvice` catches
  exceptions thrown from any controller, so error handling lives in one
  place and the controllers stay short.
- What I checked myself: I commented out the handler and called
  `GET /api/tasks/9999` in Postman. Without it I got a long default error
  response. With it I got a short JSON message and a 404 status.
- Result: I could explain the pattern and wrote the 400 validation handler
  myself afterwards.

**2. Reviewing the service layer for missing cases**
- What I asked: to review `TaskService` and tell me which cases I might
  have missed.
- What it gave me: a few suggestions, such as handling a task id that
  doesn't exist and checking what happens when the title is empty.
- What I checked myself: I confirmed that missing ids were already covered
  by `ResourceNotFoundException`, then tested empty and 101-character titles
  in Postman. I also wrote the `getTaskById_throwsWhenNotFound` unit test.
- Result: all service tests pass with `mvn test`. I left out a couple of its
  suggestions, like adding pagination, because they were too much for a
  project this size.

**3. Debugging the CORS error**
- What I asked: why the browser console showed a CORS error when React
  called the backend.
- What it gave me: an explanation that the browser blocks requests between
  different ports unless the backend allows the origin, and that
  `@CrossOrigin` on the controller fixes it.
- What I checked myself: I added `@CrossOrigin(origins = "http://localhost:5173")`,
  restarted the backend, and confirmed in the browser's Network tab that the
  requests went through.
- Result: the frontend and backend now talk to each other, and I understand
  why the error happens.

**4. Improving form validation on the frontend**
- What I asked: how to stop the user from submitting an empty title in
  the React form.
- What it gave me: a check in `handleSubmit` that trims the input and
  shows an error message if it's empty.
- What I checked myself: I tried submitting an empty title and a title
  made only of spaces. Then I turned the frontend check off and confirmed the
  backend still rejects it with a 400, so the validation exists on both sides.
- Result: users see a clear message, and the API stays protected even if
  someone skips the UI.

## Testing

I wrote unit tests for the service layer (`TaskServiceTest`): creating a task
sets the right defaults, looking up a missing id throws the not-found
exception, and toggling flips the completed flag.

For the rest I tested by hand in the browser and with Postman: adding,
editing, deleting, toggling, submitting an empty title, a missing task id,
and stopping the backend to check the error message. I also checked in
SQL Developer that the rows were saved in the `TASKS` table.

## Known limitations

- There's no login, so everyone shares the same list of tasks
- No search, filters or pagination
- I only wrote service tests. The controller and React components are tested
  manually, not with automated tests
- The frontend has the backend URL hardcoded in `api.js`. In a real project
  I'd move it to an environment variable
- The database username and password are in `application.properties`. In a
  real project they would come from environment variables
- CORS only allows `localhost:5173`

## What I'd add next

User accounts, due dates, and a filter for done / pending tasks.
# Task Manager API

A REST API built with Java and Spring Boot for managing tasks (create, read, update, delete).

## Demo
Previously deployed on Railway. The live instance is no longer running (free plan ended).
To try the API, run it locally (see below) and open the Swagger UI.

## Tech Stack
- Java 21
- Spring Boot 3.5 (Spring Web, Spring Data JPA)
- H2 Database (in-memory)
- JUnit 5
- Swagger / OpenAPI (springdoc)
- Maven

## Architecture
The application follows a layered structure:

| Layer | Class | Responsibility |
|-------|-------|----------------|
| Controller | `TaskController` | Handles HTTP requests and responses |
| Service | `TaskService` | Business logic (find, create, update, delete) |
| Repository | `TaskRepository` | Database access via Spring Data JPA |
| Entity | `Task` | Task data model (id, title, description, status, createdAt) |

Dependencies are connected through constructor injection.

## Endpoints
| Method | Endpoint | Description | Success response |
|--------|----------|-------------|------------------|
| GET | /tasks | Get all tasks | 200 OK |
| GET | /tasks/{id} | Get task by ID | 200 OK |
| POST | /tasks | Create a task | 200 OK |
| PUT | /tasks/{id} | Update a task | 200 OK |
| DELETE | /tasks/{id} | Delete a task | 204 No Content |

### Example request
```
POST /tasks
Content-Type: application/json

{
  "title": "Prepare presentation",
  "description": "Slides for Monday",
  "status": "TODO"
}
```

### Example response
```json
{
  "id": 1,
  "title": "Prepare presentation",
  "description": "Slides for Monday",
  "status": "TODO",
  "createdAt": "2026-11-04T10:15:30"
}
```

## Run Locally
1. Clone the repo
   ```
   git clone https://github.com/datonika123/task-manager-api.git
   ```
2. Open the `taskmanager` folder in IntelliJ IDEA
3. Run `TaskmanagerApplication.java` (or `./mvnw spring-boot:run`)
4. Visit http://localhost:8080/swagger-ui/index.html

## Tests
3 tests written with JUnit 5 (Spring Boot tests on the service layer):
- `shouldCreateTask`
- `shouldThrowWhenTaskNotFound`
- `shouldUpdateTaskStatus`

Run them with:
```
./mvnw test
```

## Planned Improvements
- Return 404 for missing tasks (custom exception + `@RestControllerAdvice`) instead of 500
- Return 201 Created for new tasks
- Switch from in-memory H2 to PostgreSQL so data persists between restarts
- Input validation (`@NotBlank`, `@Valid`)
- Task status as an enum (`TODO`, `IN_PROGRESS`, `DONE`)
- Separate request/response DTOs instead of exposing the entity directly
- Pagination for `GET /tasks`

4. Visit http://localhost:8080/swagger-ui/index.html

## Tests
3 unit tests written with JUnit 5:
- shouldCreateTask
- shouldThrowWhenTaskNotFound
- shouldUpdateTaskStatus

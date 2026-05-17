# Task Manager API

A REST API built with Java and Spring Boot for managing tasks.

## Live Demo
- **Swagger UI:** https://task-manager-api-production-3e7e.up.railway.app/swagger-ui/index.html

## Tech Stack
- Java 21
- Spring Boot 3.5
- H2 Database
- JUnit 5
- Swagger / OpenAPI
- Maven

## Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /tasks | Get all tasks |
| GET | /tasks/{id} | Get task by ID |
| POST | /tasks | Create a task |
| PUT | /tasks/{id} | Update a task |
| DELETE | /tasks/{id} | Delete a task |

## Run Locally
1. Clone the repo
   git clone https://github.com/datonika123/task-manager-api.git

2. Open in IntelliJ IDEA

3. Run TaskmanagerApplication.java

4. Visit http://localhost:8080/swagger-ui/index.html

## Tests
3 unit tests written with JUnit 5:
- shouldCreateTask
- shouldThrowWhenTaskNotFound
- shouldUpdateTaskStatus

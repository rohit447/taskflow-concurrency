# TaskFlow

TaskFlow is a Spring Boot application designed to manage tasks with asynchronous processing, authentication, and robust exception handling.  
It demonstrates clean architecture principles, SOLID design, and modern Spring practices.

---

## 🚀 Features
- **Authentication & Authorization**
  - User registration with BCrypt password hashing
  - JWT-based login and token generation
- **Task Management**
  - Create tasks with status handling
  - Paginated and sorted retrieval of user tasks
  - Asynchronous task processing using `@Async`
- **Exception Handling**
  - Global exception handler for REST APIs
  - Custom exceptions (`ResourceNotFoundException`, `UnauthorizedException`, `AsyncTaskException`)
  - Async exception handler for uncaught errors in separate threads
- **Clean Architecture**
  - Follows SOLID principles
  - Separation of concerns between services, repositories, and DTOs

---

## 📂 Project Structure
- `service/impl` → Business logic (`AuthServiceImpl`, `TaskServiceImpl`)
- `concurrency` → Async task processing (`TaskAsyncService`)
- `exception` → Custom exceptions
- `handler` → Global and async exception handlers
- `dto` → Request/response objects
- `repository` → Spring Data JPA repositories
- `model` → Entities (`User`, `Task`, `Role`, `TaskStatus`)

---

## 🛠️ Tech Stack
- **Java 17+**
- **Spring Boot**
- **Spring Data JPA**
- **Spring Security**
- **JWT**
- **Lombok**
- **H2 / PostgreSQL** (configurable)

---

## ⚙️ How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/<your-username>/<repo-name>.git

## 🔗 API Endpoints ### Tasks - **Get My Tasks (Paginated & Sorted)**
POST http://localhost:8080/api/auth/login
{
  "username": "john_doe",
  "password": "securePassword123"
}

Post http://localhost:8080/api/tasks
{
  "title": "OCP Task",
  "description": "Open Closed Principle test",
  "status": "COMPLETED"
}

Authorization: Bearer <your-jwt-token>

Get http://localhost:8080/api/tasks?page=0&size=2&sortBy=createdAt&direction=desc

Authorization: Bearer <your-jwt-token>

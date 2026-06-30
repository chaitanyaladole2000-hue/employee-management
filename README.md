# Employee Record Management System

A simple Spring Boot REST API for managing employee records, built with
Spring Boot, Spring Data JPA (Hibernate), and MySQL. This is a genuine,
runnable CRUD project — meant to back up the resume line, not just describe it.

## Tech Stack
- Java 17
- Spring Boot 3.3 (Spring Web, Spring Data JPA, Validation)
- Hibernate (via Spring Data JPA) for ORM
- MySQL for persistence
- Lombok (reduces boilerplate getters/setters)
- Maven

## Project Structure
```
src/main/java/com/chaitanya/employeemanagement/
├── EmployeeManagementApplication.java   # main() / Spring Boot entry point
├── controller/EmployeeController.java   # REST endpoints
├── service/EmployeeService.java         # business logic + DTO <-> entity mapping
├── repository/EmployeeRepository.java   # Spring Data JPA interface (Hibernate generates SQL)
├── model/Employee.java                  # JPA entity (maps to "employees" table)
├── dto/EmployeeDTO.java                 # request/response shape, decoupled from entity
└── exception/                           # custom exceptions + global handler
```

## How to Run

1. **Install MySQL** (if not already) and make sure it's running.

2. **Create the database** (or let the app auto-create it — see `application.properties`):
   ```sql
   CREATE DATABASE employee_db;
   ```

3. **Update credentials** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

4. **Build and run**:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
   The API will start on `http://localhost:8080`.

## API Endpoints

| Method | Endpoint              | Description              |
|--------|------------------------|---------------------------|
| GET    | `/api/employees`       | List all employees        |
| GET    | `/api/employees/{id}`  | Get one employee by id    |
| POST   | `/api/employees`       | Create a new employee     |
| PUT    | `/api/employees/{id}`  | Update an existing employee |
| DELETE | `/api/employees/{id}`  | Delete an employee        |

### Example: Create an employee
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
        "name": "Chaitanya Ladole",
        "email": "chaitanya@example.com",
        "department": "Engineering",
        "salary": 45000
      }'
```

### Example: Get all employees
```bash
curl http://localhost:8080/api/employees
```

### Example: Validation error response
Sending an empty name or invalid email returns a structured error like:
```json
{
  "timestamp": "2026-06-30T10:00:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "One or more fields are invalid",
  "fieldErrors": {
    "name": "Name is required",
    "email": "Email must be a valid email address"
  }
}
```

## What This Project Actually Demonstrates (for interview talking points)
- **Layered architecture**: Controller -> Service -> Repository, each with a single responsibility.
- **Hibernate/JPA**: `Employee` entity mapped to a MySQL table; Spring Data JPA generates the SQL.
- **DTO pattern**: API never exposes the JPA entity directly — `EmployeeDTO` keeps the contract separate from the database schema.
- **Validation**: Jakarta Bean Validation annotations (`@NotBlank`, `@Email`, `@Positive`) on the DTO, enforced automatically via `@Valid`.
- **Centralized exception handling**: `@RestControllerAdvice` returns consistent JSON error responses for not-found, duplicate email, and validation failures.
- **Business rule enforcement**: duplicate email check before create/update, handled in the service layer (not the controller).

## Possible Extensions (if you want to go further before interviews)
- Add pagination (`Pageable`) to the list endpoint.
- Add a `Department` entity with a one-to-many relationship to `Employee`.
- Add Spring Security with basic auth or JWT.
- Write more unit tests for `EmployeeService` using Mockito.

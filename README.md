# Employee Management Service

A lightweight REST API built with **Spring Boot** and **Java 21** for managing employee records—supporting basic CRUD operations, case-insensitive department filtering, and percentage-based salary adjustments using in-memory storage.

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot `4.1.4`
- **Build Tool:** Apache Maven (includes Maven Wrapper `mvnw` / `mvnw.cmd`)
- **Dependencies:**
  - `spring-boot-starter-webmvc` (REST API)
  - `spring-boot-starter-actuator` (health & monitoring endpoints)
  - `spring-boot-starter-webmvc-test` (testing)
- **Project Coordinates:** `com.harpreet:employee-mgmt-service:0.0.1-SNAPSHOT`

## Project Structure

```text
employee-mgmt-service/
├── .mvn/wrapper/
│   └── maven-wrapper.properties
├── src/
│   ├── main/
│   │   ├── java/com/harpreet/employee_mgmt_service/
│   │   │   ├── Employee.java
│   │   │   ├── EmployeeController.java
│   │   │   ├── EmployeeMgmtServiceApplication.java
│   │   │   └── GreetController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/harpreet/employee_mgmt_service/
│           └── EmployeeMgmtServiceApplicationTests.java
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Prerequisites

- **JDK 21** installed and configured (`JAVA_HOME`)
- **Maven** (optional—you can use the bundled `mvnw` / `mvnw.cmd` wrapper)

## Getting Started

1. **Clone the repository and navigate to the service folder:**

   ```bash
   git clone [https://github.com/officialHarpreetKaur/Employee.git](https://github.com/officialHarpreetKaur/Employee.git)
   cd Employee/employee-mgmt-service
   ```

2. **Run the application:**

   - **macOS / Linux:**
     ```bash
     ./mvnw spring-boot:run
     ```
   - **Windows (Command Prompt / PowerShell):**
     ```cmd
     mvnw.cmd spring-boot:run
     ```

3. **Access the service:**

   By default, the server starts on `http://localhost:8080`.

   Quick check:
   ```bash
   curl http://localhost:8080/greet
   # Hello, welcome to the Employee Management Service!
   ```

## Configuration

`src/main/resources/application.properties`:

```properties
spring.application.name=employee-mgmt-service
```

- No custom `server.port` is defined (defaults to `8080`).
- No database or environment variables are required.

## Data Model

`Employee` (`com.harpreet.employee_mgmt_service.Employee`):

| Field | Type | Description |
| :--- | :--- | :--- |
| `id` | `int` | Employee identifier |
| `name` | `String` | Employee name |
| `department` | `String` | Department name |
| `salary` | `double` | Employee salary |

Example JSON payload:

```json
{
  "id": 1,
  "name": "Asha Nair",
  "department": "Engineering",
  "salary": 75000.0
}
```

## API Endpoints

All endpoints return HTTP `200 OK` unless an unexpected server error occurs.

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/greet` | Returns a welcome message |
| `POST` | `/employee` | Adds a new employee (JSON body) |
| `GET` | `/employees` | Returns all employees |
| `GET` | `/employee/{id}` | Returns an employee by ID (or empty body if not found) |
| `PUT` | `/employee/{id}` | Updates `name`, `department`, and `salary` for an employee |
| `DELETE` | `/employee/{id}` | Deletes an employee by ID |
| `GET` | `/employees/department/{department}` | Filters employees by department (case-insensitive) |
| `PUT` | `/employee/salary/{id}?percentage={value}` | Adjusts salary using `salary * (1 + percentage / 100)` |

### Health & Actuator

Because `spring-boot-starter-actuator` is included, default Actuator endpoints are available:

```bash
curl http://localhost:8080/actuator/health
```

## Example Usage (`curl`)

**Create an employee:**

```bash
curl -X POST http://localhost:8080/employee \
  -H "Content-Type: application/json" \
  -d '{"id": 1, "name": "Asha Nair", "department": "Engineering", "salary": 75000}'
```

**List all employees:**

```bash
curl http://localhost:8080/employees
```

**Get an employee by ID:**

```bash
curl http://localhost:8080/employee/1
```

**Filter by department (case-insensitive):**

```bash
curl http://localhost:8080/employees/department/engineering
```

**Update an employee:**

```bash
curl -X PUT http://localhost:8080/employee/1 \
  -H "Content-Type: application/json" \
  -d '{"id": 1, "name": "Asha Nair", "department": "Platform", "salary": 82000}'
```

**Increase salary by 10%:**

```bash
curl -X PUT "http://localhost:8080/employee/salary/1?percentage=10"
```

**Delete an employee:**

```bash
curl -X DELETE http://localhost:8080/employee/1
```

## Running Tests

- **macOS / Linux:**
  ```bash
  ./mvnw test
  ```
- **Windows:**
  ```cmd
  mvnw.cmd test
  ```

Currently, `EmployeeMgmtServiceApplicationTests` contains the default Spring Boot `contextLoads()` test.

## Current Limitations

- **In-memory storage:** Employee data is stored in an `ArrayList` inside `EmployeeController` and is cleared whenever the application restarts.
- **No validation or custom error responses:** Input validation (`@Valid`), custom exceptions, and HTTP `404 Not Found` / `201 Created` status codes are not implemented yet.
- **No authentication or OpenAPI docs:** Spring Security and Swagger/OpenAPI are not configured.

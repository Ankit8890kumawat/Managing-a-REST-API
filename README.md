# Managing-a-REST-API
Manage Rest API 


# Student REST API

A simple REST API built with **Java 21, Spring Boot, Spring Data JPA, and MySQL** to perform CRUD operations on student records.

## Tech Stack
- Java 21
- Spring Boot
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- Lombok

## Features
- Add a student
- Get all students
- Get a student by ID
- Update student details (PUT)
- Partially update student details (PATCH)
- Delete a student

## Setup & Run

1. Clone this repository.
2. Create a MySQL database named `restapi`.
3. Update the database username and password in `src/main/resources/application.properties`.
4. Run the application:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080`.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/student` | Get all students |
| GET | `/api/student/{id}` | Get student by ID |
| POST | `/api/AddStudent` | Add a new student |
| PUT | `/api/Putmap/{id}` | Update all student details |
| PATCH | `/api/patch/{id}` | Update selected student fields |
| DELETE | `/api/DeleteMaping/{id}` | Delete a student |

### Example: Create Student

```http
POST http://localhost:8080/api/AddStudent
Content-Type: application/json
```

```json
{
  "name": "Ankit Kumawat",
  "mail": "ankit@example.com"
}
```

## Testing

You can test the endpoints using Postman or the `src/main/test-api.http` file in IntelliJ IDEA.

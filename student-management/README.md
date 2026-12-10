# Student Management REST API (Spring Boot + PostgreSQL)

A simple RESTful web application to manage student information with full CRUD operations.

## Tech stack
- Java 17
- Spring Boot 3.3.5 (Spring Web, Spring Data JPA, Validation)
- PostgreSQL
- Maven
- Postman (API testing)

## Prerequisites
1. JDK 17 or newer
2. Maven (or use your IDE's built-in Maven)
3. PostgreSQL running on `localhost:5432`

## Setup
1. Create the database (pgAdmin or psql):
   ```sql
   CREATE DATABASE studentdb;
   ```
2. Open `src/main/resources/application.properties` and set your PostgreSQL
   username and password:
   ```properties
   spring.datasource.username=postgres
   spring.datasource.password=YOUR_PASSWORD
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
   The API starts at `http://localhost:8080`. The `students` table is created automatically.

## Endpoints

| Method | Endpoint             | Description        | Success | Errors        |
|--------|----------------------|--------------------|---------|---------------|
| POST   | /api/students        | Add a student      | 201     | 400, 409      |
| GET    | /api/students        | Get all students   | 200     | -             |
| GET    | /api/students/{id}   | Get student by ID  | 200     | 404           |
| PUT    | /api/students/{id}   | Update student     | 200     | 400, 404, 409 |
| DELETE | /api/students/{id}   | Delete student     | 200     | 404           |

## Sample request (POST /api/students)
```json
{
  "id": 101,
  "name": "Rakibul Islam",
  "email": "rakibul2170@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

## Postman
Import `postman/Student-API.postman_collection.json` into Postman. It contains
all five requests, ready to run in order (POST -> GET all -> GET by id -> PUT -> DELETE).

## Project structure
```
student-management
├── pom.xml
├── database.sql
├── postman/Student-API.postman_collection.json
└── src/main
    ├── java/com/example/studentmanagement
    │   ├── StudentManagementApplication.java
    │   ├── model/Student.java
    │   ├── repository/StudentRepository.java
    │   ├── controller/StudentController.java
    │   └── exception/ (StudentNotFoundException, DuplicateStudentException, GlobalExceptionHandler)
    └── resources/application.properties
```

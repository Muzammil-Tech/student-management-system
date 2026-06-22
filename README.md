# Student Management System

A backend REST API application built using Java and Spring Boot for managing student records. This project was created to strengthen my understanding of backend development concepts such as REST APIs, layered architecture, data validation, exception handling, and database integration.

## Features

- Create new student records
- Update existing student details
- Delete student records
- Get student details by ID
- Retrieve all students
- Search students by email
- Search students by course
- Search students by age
- Search students by minimum age
- Search students by maximum age
- Search students by partial course name
- Search students by partial student name

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- MapStruct
- Lombok
- Maven

## Project Architecture

The application follows a layered architecture:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

### Layers

- Controller Layer – Handles incoming HTTP requests and responses
- Service Layer – Contains business logic
- Repository Layer – Handles database operations using Spring Data JPA
- DTO Layer – Used for request and response data transfer
- Entity Layer – Represents database tables
- Exception Layer – Provides centralized exception handling

## API Endpoints

### Create Student

```http
POST /api/v1/students
```

### Update Student

```http
PUT /api/v1/students/{id}
```

### Get Student By ID

```http
GET /api/v1/students/{id}
```

### Delete Student

```http
DELETE /api/v1/students/{id}
```

### Get All Students

```http
GET /api/v1/students
```

### Search By Email

```http
GET /api/v1/students?email=example@gmail.com
```

### Search By Course

```http
GET /api/v1/students?course=Computer Science
```

### Search By Age

```http
GET /api/v1/students?age=21
```

### Search By Minimum Age

```http
GET /api/v1/students?minAge=20
```

### Search By Maximum Age

```http
GET /api/v1/students?maxAge=25
```

### Search By Partial Course Name

```http
GET /api/v1/students?courseContains=science
```

### Search By Partial Name

```http
GET /api/v1/students?nameContains=john
```

## Validation

The application performs validation on incoming requests:

- Name cannot be blank
- Email must be valid
- Age must be between 18 and 60
- Course cannot be blank

## Exception Handling

Global exception handling is implemented using `@RestControllerAdvice`.

Handled exceptions include:

- Student Not Found
- Validation Errors
- Constraint Violations

## Database

Student Entity Fields:

| Field | Type |
|---------|---------|
| id | Long |
| name | String |
| email | String |
| age | Integer |
| course | String |
| createdAt | LocalDateTime |

## How To Run

### Prerequisites

- Java 17+ (or your project version)
- Maven
- MySQL

### Steps

1. Clone the repository

```bash
git clone https://github.com/Muzammil-Tech/student-management-system.git
```

2. Configure MySQL database settings in:

```properties
application.properties
```

3. Build the project

```bash
mvn clean install
```

4. Run the application

```bash
mvn spring-boot:run
```

5. Test APIs using Postman or any REST client.

## Learning Outcomes

Through this project I gained hands-on experience with:

- Spring Boot development
- REST API design
- CRUD operations
- Spring Data JPA
- Hibernate
- DTO pattern
- MapStruct mapping
- Validation
- Exception handling
- Layered architecture
- Database integration

## Future Improvements

- Add Swagger/OpenAPI documentation
- Add Authentication and Authorization using Spring Security
- Add Unit and Integration Tests
- Dockerize the application
- Build a React frontend for a complete full-stack solution

## Author

Muzammil Khan

GitHub: https://github.com/Muzammil-Tech

# Student Management System — Spring Boot + MySQL CRUD API

A beginner-friendly REST API using Java 17, Spring Boot 3.5.7, Spring Data JPA, Bean Validation, and MySQL.

## Requirements

- JDK 17 or newer
- Maven 3.6+ (or use an IDE with Maven support)
- MySQL Server 8.0+ running locally

## 1. Create the MySQL database

Start MySQL and execute:

```sql
CREATE DATABASE studentdb;
```

The JDBC URL also has `createDatabaseIfNotExist=true`, but the MySQL user must have permission to create databases.
Creating it manually is recommended.

## 2. Configure database credentials

The default local-development values in `application.properties` are:

- Host: `localhost`
- Port: `3306`
- Database: `studentdb`
- Username: `root`
- Password: `root`

Change the defaults in `src/main/resources/application.properties` to match your local MySQL setup, or set environment
variables (recommended):

**Windows PowerShell**

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
mvn spring-boot:run
```

**macOS / Linux**

```bash
export DB_USERNAME=root
export DB_PASSWORD='your_mysql_password'
mvn spring-boot:run
```

You can also override the JDBC URL using `DB_URL`.

## 3. Run the application

1. Extract the ZIP.
2. Open the `student-management-system` folder in IntelliJ IDEA, Eclipse, or VS Code.
3. Ensure the project SDK is Java 17.
4. Start MySQL.
5. Run `StudentManagementApplication.java`, or run:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`. Hibernate creates/updates the `students` table automatically because
`spring.jpa.hibernate.ddl-auto=update` is configured.

## CRUD endpoints

| Method | Endpoint             | Purpose          |
|--------|----------------------|------------------|
| POST   | `/api/students`      | Create a student |
| GET    | `/api/students`      | Get all students |
| GET    | `/api/students/{id}` | Get one student  |
| PUT    | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

## Sample JSON

Use this body for POST and PUT:

```json
{
  "firstName": "Amit",
  "lastName": "Sharma",
  "email": "amit@example.com",
  "phone": "9876543210",
  "course": "Java Full Stack",
  "dateOfBirth": "2001-05-15"
}
```

`firstName`, `lastName`, and `email` are required. Email must be valid and unique. Date format is `yyyy-MM-dd`.

## Test with Postman

Import `Student-Management.postman_collection.json` into Postman. Run Create first, then Get all / Get by ID / Update /
Delete. The sample update and delete requests use ID `1`; change it to the ID returned by your create request if
necessary.

## Project structure

```text
src/main/java/com/example/studentmanagement/
├── StudentManagementApplication.java
├── controller/StudentController.java
├── dto/StudentRequest.java
├── dto/StudentResponse.java
├── entity/Student.java
├── exception/
│   ├── DuplicateEmailException.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── repository/StudentRepository.java
└── service/StudentService.java
src/main/resources/application.properties
src/test/java/com/example/studentmanagement/StudentManagementApplicationTests.java
```

## Included

- Full Create, Read, Update, Delete operations
- Layered controller / service / repository structure
- Request and response DTOs
- Input validation
- Duplicate-email protection
- Centralized exception handling
- MySQL database configuration
- Postman collection
- Basic Spring context test

## Build and test

```bash
mvn clean test
mvn clean package
```

## Notes

- The H2 dependency remains available for optional testing, but the application is configured to use MySQL.
- Do not commit real database passwords to Git. Use environment variables or a secrets manager.
- `ddl-auto=update` is convenient for learning. For production, use a database migration tool such as Flyway or
  Liquibase and review schema changes before deployment.

# StudentMahagmentSystem

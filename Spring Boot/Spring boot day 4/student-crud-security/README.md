# Day 4 – Student CRUD with Spring Security

A Spring Boot REST API using Java 17, Maven, Spring Web, Spring Data JPA, MySQL, and Spring Security HTTP Basic authentication.

## 1. Requirements

- JDK 17 or later (this project is configured for Java 17)
- VS Code
- VS Code Extension Pack for Java
- Spring Boot Extension Pack (recommended)
- MySQL Server
- Postman (recommended)

## 2. Open in VS Code

1. Extract the training ZIP.
2. In VS Code, choose **File → Open Folder**.
3. Open `Spring Boot/Day4/student-crud-security`.
4. Install the recommended Java extensions if prompted.
5. Wait for Java and Maven project import to finish.

## 3. Configure MySQL

Open `src/main/resources/application.properties`.

Change:
`spring.datasource.password=CHANGE_ME`

to your local MySQL root password. Change the username too if your MySQL setup uses another account.

The URL creates `student_crud_db` automatically when the MySQL account has permission. Alternatively, create it manually:

```sql
CREATE DATABASE student_crud_db;
```

## 4. Run the application

Open the VS Code terminal in this project folder.

Run (requires Maven installed and available in PATH):
```bash
mvn clean install
mvn spring-boot:run
```

This ZIP does not include Maven Wrapper files. If `mvn` is not recognized, install Maven and add its `bin` directory to PATH, then restart VS Code.

The API runs at `http://localhost:8080`.

## 5. Security login for Postman

All `/api/**` endpoints require HTTP Basic authentication.

- Username: `admin`
- Password: `Admin@123`

In Postman:
1. Choose the request method and URL.
2. Open the **Authorization** tab.
3. Select **Basic Auth**.
4. Enter the username and password above.
5. Click **Send**.

These are training credentials only. Change them before deploying or publishing the application. The demo user is in memory and resets when the application restarts; it is not a production user-management system.

## 6. Test Student CRUD

### Create a student
POST `http://localhost:8080/api/students`

Body → raw → JSON:
```json
{
  "name": "Dinesh Kumar",
  "email": "dinesh@example.com",
  "department": "Computer Science",
  "age": 21
}
```
Expected status: `201 Created`.

### Get all students
GET `http://localhost:8080/api/students`

Expected status: `200 OK`.

### Get one student
GET `http://localhost:8080/api/students/1`

Expected status: `200 OK` if ID 1 exists.

### Update a student
PUT `http://localhost:8080/api/students/1`

Body → raw → JSON:
```json
{
  "name": "Dinesh Kumar",
  "email": "dinesh.updated@example.com",
  "department": "Information Technology",
  "age": 22
}
```
Expected status: `200 OK`.

### Delete a student
DELETE `http://localhost:8080/api/students/1`

Expected status: `204 No Content`.

## 7. Check security

- Send GET without Authorization: expected `401 Unauthorized`.
- Send GET with the Basic Auth credentials: expected `200 OK`.
- All CRUD endpoints are protected by the same authentication rule.

## 8. GitHub push

Open a terminal in the repository root, the folder containing `Day1&2`, `Day3`, and `Day4`.

```bash
git status
git add .
git commit -m "Add Day 4 Student CRUD with Spring Security"
git push origin main
```

If this is a fresh local copy and Git is not initialized:
```bash
git init
git branch -M main
git remote add origin https://github.com/dineshkumar-24dk/Ioc_Training.git
git add .
git commit -m "Add Day 4 Student CRUD with Spring Security"
git push -u origin main
```

If `origin` already exists, do not add it again. Check it with:
```bash
git remote -v
```

If Git reports that the remote has commits you do not have, first preserve your work, then pull/rebase before pushing:
```bash
git pull --rebase origin main
git push origin main
```

## 9. Project structure

```text
student-crud-security
├── .vscode
│   └── extensions.json
├── src
│   ├── main
│   │   ├── java/com/example/studentcrud
│   │   │   ├── config/SecurityConfig.java
│   │   │   ├── controller/StudentController.java
│   │   │   ├── entity/Student.java
│   │   │   ├── repository/StudentRepository.java
│   │   │   ├── service/StudentService.java
│   │   │   └── StudentCrudSecurityApplication.java
│   │   └── resources/application.properties
│   └── test/java/com/example/studentcrud
├── .gitignore
└── pom.xml
```

## Notes

- The `Student` entity maps to the MySQL `students` table.
- Spring Data JPA provides database operations through `JpaRepository`.
- The service layer contains CRUD business logic.
- The controller exposes REST endpoints.
- Spring Security protects all endpoints using HTTP Basic authentication.
- BCrypt is used to encode the demo password.
- CSRF is disabled for this stateless-style API testing setup. For a browser session application, use an appropriate CSRF strategy.

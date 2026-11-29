# College Event Management System

A Spring Boot + Thymeleaf + MySQL web application for managing college events and student registrations.

## Roles and demo accounts

The project uses Spring Security with in-memory demo users and BCrypt-encoded passwords.

| Role | Username | Password |
|---|---|---|
| Admin | `admin` | `Admin@123` |
| Student | `student` | `Student@123` |

These are local demo credentials. Change them before deploying the application. Users are configured in `config/SecurityConfig.java`.

## Requirements

- JDK 17+
- Maven 3.6+
- MySQL Server 8+
- VS Code with Extension Pack for Java
- Optional: MySQL Workbench

## Run in VS Code

1. Extract the ZIP.
2. Open the `college-event-management` folder in VS Code (the folder containing `pom.xml`).
3. Open `src/main/resources/application.properties`.
4. Change `spring.datasource.username` and `spring.datasource.password` to your MySQL credentials.
5. Start MySQL.
6. In the VS Code terminal, run:

   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

7. Open `http://localhost:8080`.
8. Sign in with one of the demo accounts above.

The configured JDBC URL creates the `college_event_db` database automatically if the MySQL user has permission. Otherwise, run:

```sql
CREATE DATABASE college_event_db;
```

## Main workflows

### Admin
- Sign in as `admin`.
- Open Dashboard.
- Create an event with title, category, description, venue, date/time and capacity.
- Edit or delete events.
- Review event registrations from the event details page.

### Student
- Sign in as `student`.
- Browse upcoming events.
- Open an event and register.
- View registrations under My Registrations.
- Duplicate registrations are blocked and capacity is enforced.

## Routes

| URL | Access | Purpose |
|---|---|---|
| `/login` | Public | Sign in |
| `/` | Authenticated | Redirect to dashboard |
| `/dashboard` | Authenticated | Dashboard |
| `/events` | Authenticated | Browse events |
| `/events/{id}` | Authenticated | Event details |
| `/admin/events/new` | ADMIN | Create event |
| `/admin/events/{id}/edit` | ADMIN | Edit event |
| `/admin/events/{id}/delete` | ADMIN | Delete event |
| `/events/{id}/register` | STUDENT | Register for event |
| `/my-registrations` | STUDENT | View own registrations |

## Project structure

```text
college-event-management/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/college/eventmanagement/
    │   │   ├── config/
    │   │   ├── controller/
    │   │   ├── entity/
    │   │   ├── repository/
    │   │   ├── service/
    │   │   └── CollegeEventManagementApplication.java
    │   └── resources/
    │       ├── application.properties
    │       ├── static/css/style.css
    │       └── templates/
    └── test/
```

## GitHub

From the root of your cloned `Ioc_Training` repository:

```bash
git status
git add "Spring Boot/College Event Management System"
git commit -m "Add College Event Management System"
git push origin main
```

Use the path that matches the actual folder name in your repository. Do not run `git init` inside this project if your parent repository is already cloned.

## Notes

- This is a learning/demo application. Demo accounts are in memory; registrations and events are stored in MySQL.
- CSRF protection is enabled by Spring Security; the Thymeleaf forms include CSRF tokens automatically.
- Do not publish real passwords or production secrets in GitHub.

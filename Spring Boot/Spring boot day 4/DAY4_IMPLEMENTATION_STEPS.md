# Day 4 Implementation – exact order

1. Install JDK 17 and VS Code.
2. Install VS Code Extension Pack for Java.
3. Install MySQL Server and start the MySQL service.
4. Open `student-crud-security` in VS Code.
5. Open `src/main/resources/application.properties` and set your MySQL password.
6. Open VS Code Terminal at the project root.
7. Run `mvn -version` to confirm Maven is installed. If it is not recognized, install Maven and add its `bin` folder to PATH.
8. Run `mvn clean install`.
9. Run `mvn spring-boot:run`.
10. In Postman, choose Basic Auth: username `admin`, password `Admin@123`.
11. Test POST, GET, PUT, and DELETE using the URLs in README.md.
12. From the outer `Spring Boot` folder, run `git status`, `git add .`, `git commit`, and `git push`.

If `mvn` is not recognized, install Maven and add its `bin` directory to PATH. Alternatively, open the project in VS Code and use the Maven extension's lifecycle/run actions.

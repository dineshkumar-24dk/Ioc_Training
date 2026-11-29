# College Event Management System – Setup Steps

1. Extract the ZIP inside your repository's `Spring Boot` folder.
2. Open `College Event Management System/college-event-management` in VS Code.
3. Install VS Code Extension Pack for Java.
4. Confirm Java and Maven:
   ```bash
   java -version
   mvn -version
   ```
5. Start MySQL Server.
6. Edit `src/main/resources/application.properties`; replace `CHANGE_ME` with your MySQL password.
7. Open the terminal in the folder containing `pom.xml`.
8. Run:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
9. Open `http://localhost:8080`.
10. Login as admin or student using the demo credentials in README.md.
11. Admin: create events. Student: browse and register.
12. After testing, push the project from the parent cloned repository:
   ```bash
   git status
   git add "Spring Boot/College Event Management System"
   git commit -m "Add College Event Management System"
   git push origin main
   ```

## Important
- The ZIP does not contain the earlier Day 1–4 folders; extract only this project into your existing `Spring Boot` directory.
- If your actual folder is named `Spring boot` with different capitalization or spacing, use that exact relative path in the `git add` command.
- If `mvn` is not recognized, install Apache Maven and add its `bin` directory to PATH, then restart VS Code.

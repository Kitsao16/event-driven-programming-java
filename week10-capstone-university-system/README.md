# Week 10 - Final Project Capstone (University Management System)

This week implements the capstone from the lecturer guide using JavaFX, FXML, Maven, and MySQL connector.

## Learning Outcomes Covered

1. Apply event-driven architecture principles by separating UI and data access.
2. Use producer-consumer style with JavaFX background tasks for database work.
3. Use scheduled tasks for periodic background operations.
4. Use event-driven UI communication and reactive control states.

## Implemented Structure

### Java classes (`com.university`)
- `src/main/java/com/university/App.java`
- `src/main/java/com/university/MainController.java`
- `src/main/java/com/university/StudentController.java`
- `src/main/java/com/university/DatabaseUtil.java`
- `src/main/java/com/university/Student.java`
- `src/main/java/com/university/LoadStudentsTask.java`

### FXML views
- `src/main/resources/com/university/MainView.fxml`
- `src/main/resources/com/university/StudentView.fxml`

### Database script
- `docs/week10/sql/university_db.sql`

## Setup for Database

1. Create DB and tables using the SQL script in `docs/week10/sql/university_db.sql`.
2. Set environment variables before run:

```bash
export UNIVERSITY_DB_URL="jdbc:mysql://localhost:3306/university_db"
export UNIVERSITY_DB_USER="root"
export UNIVERSITY_DB_PASSWORD="your_password"
```

## Run Instructions

```bash
cd /home/user/IdeaProjects/event-driven-programming-java
mvn -DskipTests compile
mvn javafx:run -Djavafx.mainClass=com.university.App
```

## Expected Capstone Behavior

1. App opens with dark left sidebar.
2. Clicking `Students` loads the student management view.
3. Save button remains disabled until all fields are filled.
4. Save action runs in a background `Task` and refreshes the table.
5. Console prints heartbeat every 5 seconds from scheduler.

## Reflection Notes

- UI and DB interaction are decoupled through task classes and controller methods.
- Save/load operations avoid blocking the JavaFX Application Thread.
- Scheduled heartbeat demonstrates continuous background event flow.

## Testing Checklist

- [x] Core Week 10 source files created
- [x] Static code check completed (`get_errors`)
- [ ] MySQL schema applied locally
- [ ] End-to-end DB save/load manually verified
- [ ] Screenshot evidence captured

## Evidence Placeholders

- `docs/week10/evidence/app-main-view.png`
- `docs/week10/evidence/students-empty-table.png`
- `docs/week10/evidence/save-student-success.png`
- `docs/week10/evidence/heartbeat-console.png`


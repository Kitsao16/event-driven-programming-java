# Week 9 - Asynchronous Programming in JavaFX

This week implements all lecturer activities for asynchronous JavaFX programming.

## Learning Outcomes Covered

1. Identify operations that freeze the UI.
2. Implement background tasks using `Task` and `Service`.
3. Safely update UI state from background work.
4. Provide progress feedback during long-running operations.

## Activity Implementations

### Activity 1 - The Freeze
- File: `src/main/java/com/example/week09/FreezeDemo.java`
- Demonstrates anti-pattern: blocking the JavaFX Application Thread with `Thread.sleep(...)`.

### Activity 2 - The Fix (`Task`)
- File: `src/main/java/com/example/week09/TaskDemo.java`
- Uses `Task` on a background thread to keep UI responsive.

### Activity 3 - Live Progress
- File: `src/main/java/com/example/week09/ProgressDemo.java`
- Binds `ProgressBar` and status label to task properties.

### Activity 4 - Service Class Capstone
- File: `src/main/java/com/example/week09/ServiceDemo.java`
- Uses restartable/cancelable `Service` for repeated operations.

## Run Instructions

```bash
cd /home/user/IdeaProjects/event-driven-programming-java
mvn -DskipTests compile
mvn javafx:run -Djavafx.mainClass=com.example.week09.FreezeDemo
mvn javafx:run -Djavafx.mainClass=com.example.week09.TaskDemo
mvn javafx:run -Djavafx.mainClass=com.example.week09.ProgressDemo
mvn javafx:run -Djavafx.mainClass=com.example.week09.ServiceDemo
```

## Expected Outputs

- Activity 1: window becomes unresponsive for ~5 seconds after click.
- Activity 2: window remains responsive while task runs.
- Activity 3: progress bar increments and status message updates until completion.
- Activity 4: sync can be started, cancelled, and restarted.

## Self-Assessment Answers

- Blocking work on the JavaFX thread freezes painting and input handling.
- `Task` is single-use; `Service` is reusable.
- Binding task properties to controls is the clean way to show progress.
- Cancellation should be checked in loops via `isCancelled()`.

## Testing Checklist

- [x] Activities 1-4 implemented
- [x] Static code check completed (`get_errors`)
- [ ] GUI behavior manually confirmed
- [ ] Evidence screenshots captured

## Evidence Placeholders

- `docs/week09/evidence/activity1-freeze.png`
- `docs/week09/evidence/activity2-task-fix.png`
- `docs/week09/evidence/activity3-progress.png`
- `docs/week09/evidence/activity4-service.png`


# Week 6 - Introduction to Modern JavaFX

This week implements all lecturer activities from the Week 6 guide inside the existing project using Maven + JavaFX, without replacing earlier Swing/Observer work.

## Learning Outcomes Covered

1. Create a basic JavaFX application with a window and UI components.
2. Design UI layouts using both programmatic and FXML approaches.
3. Explain JavaFX architecture and threading model.
4. Build a functional JavaFX application with proper structure.

## Activity-by-Activity Implementation

### Activity 1 - Your First JavaFX Window (Programmatic)
- Class: `src/main/java/com/example/week06/Activity1FirstJavaFXWindow.java`
- Demonstrates `Stage`, `Scene`, `Node`, and a button action.
- Console output includes the current thread name on click.

### Activity 2 - JavaFX Layouts (Programmatic)
- Class: `src/main/java/com/example/week06/Activity2LayoutDemo.java`
- Demonstrates `HBox`, `VBox`, `GridPane`, and `BorderPane` together.

### Activity 3 - Scene Builder and FXML
- FXML file: `src/main/resources/com/example/week06/login.fxml`
- Includes `fx:id` wiring points for username/password/status controls.
- This file matches the activity expectation for a visual layout artifact.

### Activity 4 - Wiring FXML with a Controller
- Launcher: `src/main/java/com/example/week06/FXMLApp.java`
- Controller: `src/main/java/com/example/week06/LoginController.java`
- Demonstrates `@FXML` injection and button event handling.
- Validation paths implemented:
  - Empty fields
  - Valid login (`admin` / `password123`)
  - Invalid credentials

### Activity 5 - Capstone: JavaFX Dashboard
- Class: `src/main/java/com/example/week06/Activity5DashboardApp.java`
- CSS: `src/main/resources/com/example/week06/dashboard.css`
- Implements a top bar, sidebar, and center metric cards with external styling.

## IntelliJ IDEA Run Instructions

### Option A: Run from Maven
```bash
cd /home/user/IdeaProjects/event-driven-programming-java
mvn -q -DskipTests compile
mvn javafx:run -Djavafx.mainClass=com.example.week06.Activity1FirstJavaFXWindow
mvn javafx:run -Djavafx.mainClass=com.example.week06.Activity2LayoutDemo
mvn javafx:run -Djavafx.mainClass=com.example.week06.FXMLApp
mvn javafx:run -Djavafx.mainClass=com.example.week06.Activity5DashboardApp
```

### Option B: Run in IntelliJ
1. Open the Maven tool window and run `compile`.
2. Create an Application run configuration per class above.
3. Use classpath of module `event-driven-programming-java`.

## Expected Outputs (Lecturer-Aligned)

- Activity 1: window with a label and "Click Me!" button, label text changes on click, terminal prints JavaFX thread name.
- Activity 2: structured window showing top/left/center layout sections.
- Activity 4: login form opens; empty fields show error; valid credentials show success and clear fields; invalid credentials show failure.
- Activity 5: styled dashboard with dark top bar, light sidebar, and metric cards.

## Testing Instructions

```bash
cd /home/user/IdeaProjects/event-driven-programming-java
mvn -q -DskipTests compile
```

Then manually run each JavaFX activity and verify behavior against expected outputs.

## Self-Assessment Answers (Week 6)

### LO1 - Basic JavaFX app
- Stage is the top-level window; Scene holds the visual tree.
- A button action can update a label directly on the JavaFX Application Thread.

### LO2 - Layout design
- `VBox` stacks vertically, `HBox` arranges horizontally, `GridPane` places in rows/columns, `BorderPane` composes page regions.
- FXML defines structure while Java handles behavior.

### LO3 - Architecture and thread model
- UI updates happen on the JavaFX Application Thread.
- Long-running work must be moved to background tasks in later weeks.

### LO4 - Functional application structure
- `@FXML` injects controls from FXML into the controller.
- The controller handles validation and user events without mixing layout XML with Java logic.

## Completion Checklist

- [x] Activity 1 implemented
- [x] Activity 2 implemented
- [x] Activity 3 FXML produced
- [x] Activity 4 controller wiring implemented
- [x] Activity 5 capstone dashboard implemented
- [x] Maven compilation passes
- [ ] Manual GUI evidence captured

## Screenshots / Evidence

Add screenshots here after manual execution:
- `evidence/activity1-window.png`
- `evidence/activity2-layouts.png`
- `evidence/activity4-login-success-fail.png`
- `evidence/activity5-dashboard.png`

# Week 6 - Introduction to Modern JavaFX

This week implements all lecturer activities from the Week 6 guide inside the existing project using Maven + JavaFX, without replacing earlier Swing/Observer work.

## Learning Outcomes Covered

1. Create a basic JavaFX application with a window and UI components.
2. Design UI layouts using both programmatic and FXML approaches.
3. Explain JavaFX architecture and threading model.
4. Build a functional JavaFX application with proper structure.

## Activity-by-Activity Implementation

### Activity 1 - Your First JavaFX Window (Programmatic)
- Class: `src/main/java/com/example/week06/Activity1FirstJavaFXWindow.java`
- Demonstrates `Stage`, `Scene`, `Node`, and a button action.
- Console output includes the current thread name on click.

### Activity 2 - JavaFX Layouts (Programmatic)
- Class: `src/main/java/com/example/week06/Activity2LayoutDemo.java`
- Demonstrates `HBox`, `VBox`, `GridPane`, and `BorderPane` together.

### Activity 3 - Scene Builder and FXML
- FXML file: `src/main/resources/com/example/week06/login.fxml`
- Includes `fx:id` wiring points for username/password/status controls.
- This file matches the activity expectation for a visual layout artifact.

### Activity 4 - Wiring FXML with a Controller
- Launcher: `src/main/java/com/example/week06/FXMLApp.java`
- Controller: `src/main/java/com/example/week06/LoginController.java`
- Demonstrates `@FXML` injection and button event handling.
- Validation paths implemented:
  - Empty fields
  - Valid login (`admin` / `password123`)
  - Invalid credentials

### Activity 5 - Capstone: JavaFX Dashboard
- Class: `src/main/java/com/example/week06/Activity5DashboardApp.java`
- CSS: `src/main/resources/com/example/week06/dashboard.css`
- Implements a top bar, sidebar, and center metric cards with external styling.

## IntelliJ IDEA Run Instructions

### Option A: Run from Maven
```bash
cd /home/user/IdeaProjects/event-driven-programming-java
mvn -q -DskipTests compile
mvn javafx:run -Djavafx.mainClass=com.example.week06.Activity1FirstJavaFXWindow
mvn javafx:run -Djavafx.mainClass=com.example.week06.Activity2LayoutDemo
mvn javafx:run -Djavafx.mainClass=com.example.week06.FXMLApp
mvn javafx:run -Djavafx.mainClass=com.example.week06.Activity5DashboardApp
```

### Option B: Run in IntelliJ
1. Open the Maven tool window and run `compile`.
2. Create an Application run configuration per class above.
3. Use classpath of module `event-driven-programming-java`.

## Expected Outputs (Lecturer-Aligned)

- Activity 1: window with a label and "Click Me!" button, label text changes on click, terminal prints JavaFX thread name.
- Activity 2: structured window showing top/left/center layout sections.
- Activity 4: login form opens; empty fields show error; valid credentials show success and clear fields; invalid credentials show failure.
- Activity 5: styled dashboard with dark top bar, light sidebar, and metric cards.

## Testing Instructions

```bash
cd /home/user/IdeaProjects/event-driven-programming-java
mvn -q -DskipTests compile
```

Then manually run each JavaFX activity and verify behavior against expected outputs.

## Self-Assessment Answers (Week 6)

### LO1 - Basic JavaFX app
- Stage is the top-level window; Scene holds the visual tree.
- A button action can update a label directly on the JavaFX Application Thread.

### LO2 - Layout design
- `VBox` stacks vertically, `HBox` arranges horizontally, `GridPane` places in rows/columns, `BorderPane` composes page regions.
- FXML defines structure while Java handles behavior.

### LO3 - Architecture and thread model
- UI updates happen on the JavaFX Application Thread.
- Long-running work must be moved to background tasks in later weeks.

### LO4 - Functional application structure
- `@FXML` injects controls from FXML into the controller.
- The controller handles validation and user events without mixing layout XML with Java logic.

## Completion Checklist

- [x] Activity 1 implemented
- [x] Activity 2 implemented
- [x] Activity 3 FXML produced
- [x] Activity 4 controller wiring implemented
- [x] Activity 5 capstone dashboard implemented
- [x] Maven compilation passes
- [ ] Manual GUI evidence captured

## Screenshots / Evidence

Add screenshots here after manual execution:
- `evidence/activity1-window.png`
- `evidence/activity2-layouts.png`
- `evidence/activity4-login-success-fail.png`
- `evidence/activity5-dashboard.png`

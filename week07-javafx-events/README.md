# Week 7 - Event Handling in JavaFX

This folder documents and verifies the Week 7 coursework activities implemented in JavaFX.

## Learning Outcomes Covered

1. Handle action, key, and mouse events in JavaFX.
2. Differentiate event filters and event handlers.
3. Implement drag-and-drop functionality.
4. Create and fire custom events.

## Activity Implementations

### Activity 1 - Event Filters vs Event Handlers
- File: `src/main/java/com/example/week07/EventPropagationDemo.java`
- Demonstrates capturing (`addEventFilter`) and bubbling (`addEventHandler`) phases.
- Console output order should match lecturer expected sequence.

### Activity 2 - Mouse and Key Events
- File: `src/main/java/com/example/week07/MouseKeyDemo.java`
- Tracks mouse coordinates in real time.
- Moves a shape using arrow keys and also supports click-to-move.

### Activity 3 - Drag and Drop
- File: `src/main/java/com/example/week07/DragDropDemo.java`
- Implements drag source, drop target, accepted transfer mode, and dropped state feedback.

### Activity 4 - Custom Events
- Files:
  - `src/main/java/com/example/week07/LoginSuccessEvent.java`
  - `src/main/java/com/example/week07/CustomEventDemo.java`
- Defines custom `EventType` and uses `fireEvent` + `addEventHandler` to decouple event producer/consumer.

## Run Instructions (IntelliJ / Maven)

### Maven
```bash
cd /home/user/IdeaProjects/event-driven-programming-java
mvn -DskipTests compile
mvn javafx:run -Djavafx.mainClass=com.example.week07.EventPropagationDemo
mvn javafx:run -Djavafx.mainClass=com.example.week07.MouseKeyDemo
mvn javafx:run -Djavafx.mainClass=com.example.week07.DragDropDemo
mvn javafx:run -Djavafx.mainClass=com.example.week07.CustomEventDemo
```

### IntelliJ
1. Create Application run configs for each class above.
2. Run each activity separately for demonstration.

## Expected Outputs

- Activity 1: console prints filter first, then button handler, then root handler.
- Activity 2: coordinates update on mouse move; circle moves with arrow keys.
- Activity 3: dropping item changes drop zone feedback text/color.
- Activity 4: submitting a username fires custom event and updates status label.

## Self-Assessment Answers

### LO1 - Action, key, mouse events
- `setOnMouseMoved` tracks coordinates.
- `setOnKeyPressed` with `KeyCode` handles movement logic.

### LO2 - Filters vs handlers
- Filters run in the capturing phase (top-down).
- Handlers run in the bubbling phase (target-up).
- `consume()` can stop propagation.

### LO3 - Drag and drop
- Source: `setOnDragDetected` + `Dragboard`.
- Target: `setOnDragOver` + `setOnDragDropped`.

### LO4 - Custom events
- Define a class extending `Event` with static `EventType`.
- Fire via `fireEvent(...)`; listen with `addEventHandler(...)`.

## Testing Checklist

- [x] Source files created for Activities 1-4
- [x] Static code check completed (`get_errors`)
- [ ] GUI behavior manually confirmed in desktop runtime
- [ ] Screenshots captured

## Evidence Placeholders

Add screenshots to:
- `docs/week07/evidence/activity1-propagation.png`
- `docs/week07/evidence/activity2-mouse-key.png`
- `docs/week07/evidence/activity3-drag-drop.png`
- `docs/week07/evidence/activity4-custom-event.png`


# Week 8 - Properties and Bindings in JavaFX

This week implements all lecturer activities for JavaFX properties, listeners, and bindings.

## Learning Outcomes Covered

1. Use JavaFX properties for observable models.
2. Implement ChangeListener and InvalidationListener.
3. Create unidirectional and bidirectional bindings.
4. Build a reactive UI that updates automatically.

## Activity Implementations

### Activity 1 - Observable Properties
- File: `src/main/java/com/example/week08/Person.java`
- Uses `StringProperty` and `IntegerProperty` with standard + property getters.

### Activity 2 - ChangeListener vs InvalidationListener
- File: `src/main/java/com/example/week08/ListenerDemo.java`
- Prints console output showing both listener types and value-change behavior.

### Activity 3 - Unidirectional Binding
- File: `src/main/java/com/example/week08/UnidirectionalDemo.java`
- Binds label text to text-field input with automatic updates.

### Activity 4 - Bidirectional Binding
- File: `src/main/java/com/example/week08/BidirectionalDemo.java`
- Binds slider value and text field using `NumberStringConverter`.

### Activity 5 - Capstone Reactive Registration Form
- File: `src/main/java/com/example/week08/ReactiveFormApp.java`
- Uses bindings for:
  - Character counter
  - Live preview
  - Submit button enable/disable validation

## Run Instructions

```bash
cd /home/user/IdeaProjects/event-driven-programming-java
mvn -DskipTests compile
mvn javafx:run -Djavafx.mainClass=com.example.week08.ListenerDemo
mvn javafx:run -Djavafx.mainClass=com.example.week08.UnidirectionalDemo
mvn javafx:run -Djavafx.mainClass=com.example.week08.BidirectionalDemo
mvn javafx:run -Djavafx.mainClass=com.example.week08.ReactiveFormApp
```

## Expected Outputs

- Activity 2: console output shows invalidation and change listener messages in expected order.
- Activity 3: greeting label updates while user types.
- Activity 4: moving slider updates text field and typing updates slider.
- Activity 5: submit button remains disabled until fields are valid.

## Self-Assessment Answers

- JavaFX properties are observable wrappers around values.
- `property()` getters are required for bindings/listeners.
- `InvalidationListener` signals that something changed.
- `ChangeListener` includes old/new values.
- `bind(...)` is one-way; `bindBidirectional(...)` is two-way.

## Testing Checklist

- [x] Activities 1-5 implemented
- [x] Static code check completed (`get_errors`)
- [ ] Manual GUI validation complete
- [ ] Screenshots captured

## Evidence Placeholders

- `docs/week08/evidence/activity2-listeners.png`
- `docs/week08/evidence/activity3-unidirectional.png`
- `docs/week08/evidence/activity4-bidirectional.png`
- `docs/week08/evidence/activity5-reactive-form.png`


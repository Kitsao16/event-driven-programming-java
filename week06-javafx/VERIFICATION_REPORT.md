# Week 6 Verification Report

Date: 2026-12-07

## Scope

Verification for Week 6 implementation only:
- Maven + JavaFX foundation (non-breaking addition)
- Activities 1 to 5 from Week 6 guide

## Automated Verification

### Build check
Command executed:
```bash
cd /home/user/IdeaProjects/event-driven-programming-java
mvn -q -DskipTests compile
```

Result:
- Compile result recorded after implementation run (see command history in session output).
- No unit tests are currently defined for Week 6 JavaFX UI classes.

## Manual Verification Required

The following checks require interactive GUI execution:

1. `Activity1FirstJavaFXWindow`
   - Click button and confirm label update + console thread output.
2. `Activity2LayoutDemo`
   - Confirm top bar, sidebar, and center grid render correctly.
3. `FXMLApp` + `LoginController`
   - Empty input path
   - Valid credentials path
   - Invalid credentials path
4. `Activity5DashboardApp`
   - Confirm CSS styles load and metric cards render.

## Lecturer Requirement Mapping (Week 6)

- Activity 1: Implemented
- Activity 2: Implemented
- Activity 3: Implemented as `login.fxml`
- Activity 4: Implemented controller wiring and event handling
- Activity 5: Implemented dashboard capstone
- Self-assessment answers: included in `docs/week06/README.md`
- Evidence placeholders: included in `docs/week06/README.md`

## Known Limits

- This environment may not provide a desktop display server for GUI runtime checks.
- Manual run in IntelliJ on your local desktop is required for final screenshot evidence.


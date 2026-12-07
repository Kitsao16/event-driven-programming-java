# Week 7 Verification Report

Date: 2026-12-07

## Scope

Verification for Week 7 activities:
- Activity 1: Filters vs Handlers
- Activity 2: Mouse and Key Events
- Activity 3: Drag and Drop
- Activity 4: Custom Events

## Automated Verification

### Static code problems check
- Tool-based error scan run on all Week 7 Java files.
- Result: no compile-time editor problems reported by the IDE checker.

### Maven compile command
- Not executed successfully in this environment because `mvn` is not installed (`command not found`).

## Manual Verification Required

1. Run `EventPropagationDemo` and confirm exact event order in console.
2. Run `MouseKeyDemo` and confirm mouse coordinate updates + keyboard movement.
3. Run `DragDropDemo` and confirm successful drop behavior and UI feedback.
4. Run `CustomEventDemo` and confirm custom event firing and status label update.

## Lecturer Alignment

- LO1: implemented through Activity 2
- LO2: implemented through Activity 1
- LO3: implemented through Activity 3
- LO4: implemented through Activity 4
- GitHub submission notes and self-assessment answers documented in `docs/week07/README.md`

## Known Environment Limits

- GUI runtime and screenshot capture require your local desktop session in IntelliJ.
- Maven-based compile/run requires Maven installation on this machine.


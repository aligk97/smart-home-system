# Smart Home Controller

Corrected Java Design Pattern project for SEN3006.

## Patterns
- Command Pattern: predefined modes are undoable command objects.
- Observer Pattern: device state changes are sent to LogPanel. LogPanel now stores and displays event history.
- Facade Pattern: SmartHomeAssistant is the single entry point for the client.

## Live Demo
From the project root, run:

```bash
cd src
javac Demo.java Main.java commands/*.java devices/*.java facade/*.java observer/*.java
java Demo
```

For the complete test scenario file, run:

```bash
java Main
```

## Corrections Made
- Cleaned unnecessary files from the submission package.
- Added Demo.java for the in-class presentation demo.
- Added viewEventLogs() to SmartHomeAssistant.
- Updated LogPanel to store event logs and print them later.
- Kept manual controls outside the undo stack, as described in the report and presentation.


## Included UML Diagram Files
- UML_Diagrams/Use_Case_Diagram.png
- UML_Diagrams/Class_Diagram.png
- UML_Diagrams/Sequence_Diagram.png

These are the updated diagrams also used in the presentation and report.

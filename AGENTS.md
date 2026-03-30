# AGENTS.md

## Project Snapshot
- Small Java OOP exercise in `src/us/mattgreen` with one executable entrypoint: `Main.main`.
- Core abstraction is `Talkable` (`talk()` + `getName()`), used polymorphically in `ArrayList<Talkable>`.
- Runtime behavior is print + file logging of each object's speech to `animals.txt`.

## Architecture and Data Flow
- `Main.java` wires app state through two static file helpers:
  - `FileOutput outFile = new FileOutput("animals.txt")`
  - `FileInput inFile = new FileInput("animals.txt")`
- `printOut(Talkable p)` is the central output adapter:
  - console: `name says=speech`
  - file: `name | speech`
- Model classes implementing `Talkable`:
  - `Dog extends Pet`, `Cat extends Pet`, `Teacher extends Person`
- Base classes split shared fields by concept:
  - `Pet` stores `protected name`
  - `Person` stores private `name` with getter/setter

## Important Project Conventions
- Package is always `us.mattgreen`; keep new classes in `src/us/mattgreen` unless reorganizing the whole app.
- New zoo participants should implement `Talkable` so they plug into `Main` loop without changing loop logic.
- Output format in file is currently strict `"<name> | <talk()>"`; preserve if downstream reading depends on it.
- Existing style uses simple constructors + POJO getters/setters, minimal frameworks, and broad `Exception` catches in file helpers.
- `animals.txt` is overwritten each run because `FileOutputStream(fileName)` is opened without append mode.

## Build / Run Workflow (Observed)
- No build tool wrapper (`pom.xml`/`build.gradle`) is present; project is run from IDE or manual `javac/java` commands.
- IntelliJ metadata exists (`adv-java-animals.iml`, `.idea/`), so IDE run config is likely the default workflow.
- In this environment, `javac` is not installed on PATH, so terminal compile/run could not be verified.

## Known Behavior Quirks to Respect
- `Main` reads file content twice via two input objects (`inFile.fileRead()` then a second `FileInput` loop); this duplicates console output.
- `inFile.fileClose()` is called before second read; second read works because a new `FileInput` is opened.
- `FileInput` error messages say `"File Write Error"` even on read paths; this is current behavior, not necessarily intentional.

## Safe Extension Points
- To add a new speaking type, follow `Dog`/`Cat`/`Teacher`: constructor + state + `talk()` + optional `toString()`.
- Register new instances only in the replacement block in `Main.main` (`// Lines to Replace Begin Here`).
- If modifying file I/O, update both `FileOutput` and `FileInput` together and verify `animals.txt` round-trip behavior.


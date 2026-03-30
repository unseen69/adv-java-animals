# AGENTS.md

## Project Snapshot
- Java console app in `src/us/mattgreen` using package `us.mattgreen` for all source files.
- Main use case: interactively create `Talkable` objects, print speech, persist to `animals.txt`, then read file back to console.
- Primary entrypoint is `Main.main` in `src/us/mattgreen/Main.java`.

## Existing AI Instructions
- Requested convention-file glob currently finds only `AGENTS.md` at project root.
- No `.github/copilot-instructions.md`, `README.md`, or other AI rule files were found.

## Runtime Flow (Cross-File)
- `Main.main` builds `ArrayList<Talkable> zoo` and delegates user-driven object creation to `ObjectCreator`.
- `ObjectCreator.addAnimal()` (`src/us/mattgreen/ObjectCreator.java`) prompts for `dog|cat|teacher` and constructs:
  - `new Dog(friendly, name)`
  - `new Cat(mousesKilled, name)`
  - `new Teacher(age, name)`
- `Main.printOut(Talkable)` is the shared output adapter:
  - console: `name says=speech`
  - file: `name | speech`
- After writing all entries, `Main` reopens `animals.txt` with `FileInput.fileReadLine()` and echoes every line.

## Core Types and Boundaries
- `Talkable` (`talk()`, `getName()`) is the polymorphic contract used by the main loop.
- `Dog`/`Cat` extend `Pet` (`protected name`), while `Teacher` extends `Person` (`private name` with getter/setter).
- File I/O is intentionally thin wrappers:
  - `FileOutput` writes lines and truncates file each run (`new FileOutputStream(fileName)` without append).
  - `FileInput` supports whole-file print (`fileRead`) and line-by-line reads (`fileReadLine`).

## Project-Specific Conventions
- Prefer simple POJO-style constructors/getters and direct `System.out.print*` prompting.
- Input validation pattern is loop-until-valid (`readInt`, `readBoolean`) with friendly retry messages.
- Keep persisted line format exact: ``<name> | <talk()>`` in `animals.txt`.
- Error handling in file wrappers uses broad catches and console messages; preserve tone/shape unless refactoring both wrappers.

## Developer Workflow (Observed)
- IntelliJ-first project (`adv-java-animals.iml`, `.idea/`); no Maven/Gradle wrapper is present.
- If running from terminal, compile/run manually from project root with standard Java tooling.

## Safe Extension Points
- Add new participant types by implementing `Talkable` (directly or via `Pet`/`Person`), then register in `ObjectCreator.addAnimal()` switch.
- Keep `Main` loop generic over `Talkable`; avoid type checks/casts in output path.
- If changing output format or storage location, update both write path (`Main.printOut`/`FileOutput`) and readback path (`FileInput` + `Main`).


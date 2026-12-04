# A2-Ziliang-Lu-25259146

PROG2004 Assessment 2 — Theme Park Attraction & Visitor Management System.

A console-based backbone for a theme park: staff operate rides and shows,
visitors queue for them, and the park records who has been served. There is no
graphical user interface; `AssignmentTwo.main` runs a scripted simulation and
prints everything to the console, and an optional manager console allows
interactive use.

## Student

- Name: Ziliang Lu
- Student ID: 25259146

## Project structure

```
A2-Ziliang-Lu-25259146/
  src/
    AssignmentTwo.java           entry point: part demos + class tests
    Person.java                  abstract parent of Staff and Visitor
    Staff.java                   staff member: gender, position, hourly rate
    Visitor.java                 visitor: gender, ticket, height, ordered by age
    InvalidPersonException.java  unchecked error for invalid person data
    Inspectable.java             interface for anything staff can inspect
    InspectionRecord.java        inspection state shared by Ride and Toilet
    Attraction.java              abstract parent of Ride and Show
    Ride.java                    ride: needs an operator and waiting visitors
    Show.java                    show: runs with an operator, even when empty
    Toilet.java                  toilet: inspectable, but not an attraction
    Park.java                    all attractions, lookup, seats and distinct visitors
    ParkFileException.java       checked error for save and load failures
    ParkFileStore.java           save and load the park as tagged text records
    ParkServiceCounter.java      shared total and concurrency peak
    ParkRunner.java              Runnable task that runs one attraction
    ParkConsole.java             interactive manager menu
    TestSupport.java             shared assertion counter and summary
  README.md
```

All eight parts of the assessment are implemented.

## Requirements

- JDK 17 or newer (checked with JDK 26).
- No third-party libraries and no IDE required.

Check the installation:

```powershell
java -version
javac -version
```

## Build

From the project folder:

```powershell
cd "A2-Ziliang-Lu-25259146"
javac -encoding UTF-8 -d out (Get-ChildItem src\*.java).FullName
```

With cmd:

```bat
javac -encoding UTF-8 -d out src\*.java
```

The compiled classes go into `out\`. The build is successful when
`out\AssignmentTwo.class` exists.

## Run the scripted demo and tests

```powershell
java -cp out AssignmentTwo
```

The program demonstrates Parts 1-8 in order: people, attractions and
inspection, waiting line, visit history, running a cycle, park reports, file
save/restore, and concurrent operation. After each part it calls the matching
`test()` method and prints a final summary such as:

```
Test summary: 120 passed, 0 failed.
```

## Run the interactive manager console

```powershell
java -cp out AssignmentTwo console
```

The menu is:

```
1. List all attractions
2. Show one attraction
3. Show park totals
4. Run one cycle
5. Add a visitor to a line
6. Inspect a ride
7. Save the park
8. Load the park
9. Show visitor counts
10. Remove a visitor from a line
11. Add an attraction
12. Remove an attraction
13. Change an attraction
0. Exit
```

Example: enter `1` to list the attractions, `3` for park totals, and `0` to
exit. The console starts with two demo attractions:

| Identifier | Name | Type | Capacity |
|---|---|---|---|
| 9001 | Dragon Coaster | Ride | 2 |
| 9002 | Starlight Circus | Show | 3 |

## Generated data files

- The demo and the tests write save files and test data into a `data\` folder,
  for example `data\park-backup.txt` and `data\test-park-roundtrip.txt`.
- The folder is created automatically on the first write; it does not need to
  exist before running.
- To restore, enter the same path in the console or pass it to the loader.
- `data\` is listed in `.gitignore` and is not committed; the submission zip
  only contains `src`, `README.md` and `.gitignore`.

## Tests

Tests live inside the class they check: `Person.test()`, `Staff.test()`,
`Visitor.test()`, `Attraction.test()`, `Ride.test()`, `Show.test()`,
`Toilet.test()`, `Park.test()`, `ParkFileStore.test()` and `ParkRunner.test()`.
The main method only calls them, and `TestSupport` prints the summary, for
example `Test summary: 120 passed, 0 failed.`

## Troubleshooting

| Symptom | Fix |
|---|---|
| `javac` is not recognized | Install a JDK and add it to `PATH`, then reopen the terminal |
| PowerShell rejects `*.java` | Use `(Get-ChildItem src\*.java).FullName` as shown above |
| Chinese output is garbled | Run `chcp 65001` or set the terminal encoding to UTF-8 |
| Code changes have no effect | Recompile with the `javac` command, then run again |
| `Could not find or load main class AssignmentTwo` | Run from the project root and make sure `out\AssignmentTwo.class` exists |

## Design notes

- `Person` and `Attraction` are abstract; shared state and validation live in
  the parent, subclasses add their own rules.
- `Inspectable` expresses a capability shared by `Ride` and `Toilet`, which do
  not share a parent class; `InspectionRecord` is reused by composition.
- Collections are chosen by meaning: `Queue` + `LinkedList` for FIFO,
  `ArrayList` for a history that allows duplicates, `HashMap` for one-step
  lookup by identifier, and `HashSet` for park-wide distinct visitors.
- Files use one tagged record per line, a two-pass restore, warning-based
  skipping of bad lines, and `try-with-resources` for every reader and writer.
- Concurrency uses `Runnable`, a fixed thread pool, a synchronized shared
  counter, and `awaitTermination` before the total is read.

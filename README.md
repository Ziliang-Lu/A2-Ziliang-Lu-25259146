# A2-Ziliang-Lu-25259146

PROG2004 Assessment 2 — Theme Park Attraction & Visitor Management System.

A console-based backbone for a theme park: staff operate rides and shows,
visitors queue for them, and the park records who has been served. There is no
user interface; `AssignmentTwo.main` runs a scripted simulation and prints
everything to the console.

## Student

- Name: Ziliang Lu
- Student ID: 25259146

## Project structure

```
A2-Ziliang-Lu-25259146/
  src/
    AssignmentTwo.java           entry point: part demos + tests
    Person.java                  abstract parent of Staff and Visitor
    Staff.java                   staff member: position, hourly rate, inspections
    Visitor.java                 visitor: ticket and height, ordered by age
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

## Build and run

Windows PowerShell, from the project folder:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src\*.java).FullName
java -cp out AssignmentTwo            # scripted demos and tests
java -cp out AssignmentTwo console    # interactive manager console
```

or with cmd:

```bat
javac -encoding UTF-8 -d out src\*.java
java -cp out AssignmentTwo
```

The program needs no third-party libraries (JDK 17 or newer; checked with
JDK 26).

## Tests

Tests live inside the class they check: `Person.test()`, `Staff.test()`,
`Visitor.test()`, `Attraction.test()`, `Ride.test()`, `Show.test()`,
`Toilet.test()`, `Park.test()`, `ParkFileStore.test()` and `ParkRunner.test()`.
The main method only calls them, and `TestSupport` prints the summary, for
example `Test summary: 113 passed, 0 failed.`

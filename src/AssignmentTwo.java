import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

/*
 * The entry point of the theme park system.
 *
 * The main method is the scripted simulation the brief asks for: there is no
 * user interface, so every demonstration prints what it did to the console.
 * The simulation is divided into the eight parts of the assessment. After each
 * part is demonstrated, the matching test method runs: test1() tests Part 1,
 * test2() will test Part 2, and so on. Every test prints PASS or FAIL for each
 * assertion, and the summary at the end reports how many held.
 *
 * Student: Ziliang Lu (25259146)
 */
public class AssignmentTwo {

    // The line of equals signs used around the title and the test summary.
    private static final String SEPARATOR_LINE =
        "==============================================================";

    // The number of assertions that held during this run.
    private static int testsPassed = 0;

    // The number of assertions that did not hold during this run.
    private static int testsFailed = 0;

    // Runs the whole simulation.
    // Each part is demonstrated first and tested immediately afterwards.
    public static void main(String[] arguments) {
        printBanner();

        // Part 1 - modelling the park's people
        runPartOne();
        test1();

        // Part 2 - modelling the park's attractions
        runPartTwo();
        test2();

        // Part 3 - the waiting line
        runPartThree();
        test3();

        // Part 4 - the visit history
        runPartFour();
        test4();

        // Part 5 - operating an attraction
        runPartFive();
        test5();

        // Part 6 - managing the park
        runPartSix();
        test6();

        // Part 7 - saving and restoring the park
        runPartSeven();
        test7();

        // Part 8 is added in the next step.

        printTestSummary();
    }

    // Prints the title block of the simulation.
    private static void printBanner() {
        System.out.println(SEPARATOR_LINE);
        System.out.println(" PROG2004 Assessment 2 - Theme Park Attraction System");
        System.out.println(" Student: Ziliang Lu (25259146)");
        System.out.println(SEPARATOR_LINE);
    }

    // Prints how many assertions held at the end of the run.
    private static void printTestSummary() {
        System.out.println("\n" + SEPARATOR_LINE);
        System.out.println(" Test summary: " + testsPassed + " passed, "
                           + testsFailed + " failed.");
        System.out.println(SEPARATOR_LINE);
    }

    // ------------------------------------------------------------------
    // Part 1 - modelling the park's people
    // ------------------------------------------------------------------

    // Demonstrates staff and visitors, ordering visitors by age, upcasting and
    // the rejection of invalid data.
    private static void runPartOne() {
        System.out.println("\n--- Part 1: modelling the park's people ---");
        demonstratePeople();
    }

    // Creates the Part 1 objects and prints what each demonstration proves.
    private static void demonstratePeople() {
        Staff rideOperator =
            new Staff("2001", "Dana Whitfield", 34, "Ride Operator", 31.5);
        Staff showOperator = new Staff("2002", "Noah Price", 22);

        Visitor amy = new Visitor("1001", "Amy Chen", 24, "Day Pass", 168);
        Visitor ben = new Visitor("1002", "Ben Carter", 24, "Annual Pass", 181);
        Visitor chloe = new Visitor("1003", "Chloe Reed", 19);

        System.out.println("\nStaff created:");
        System.out.println("  " + rideOperator);
        System.out.println("  " + showOperator);

        System.out.println("\nVisitors created:");
        System.out.println("  " + amy);
        System.out.println("  " + ben);
        System.out.println("  " + chloe);

        ArrayList<Visitor> visitors = new ArrayList<Visitor>();
        visitors.add(amy);
        visitors.add(ben);
        visitors.add(chloe);
        Collections.sort(visitors);

        System.out.println(
            "\nVisitors ordered by age (Comparable, ties by identifier):");
        for (Visitor visitor : visitors) {
            System.out.println("  " + visitor);
        }

        System.out.println(
            "\nUpcasting: one ArrayList<Person> holds staff and visitors");
        ArrayList<Person> people = new ArrayList<Person>();
        people.add(rideOperator);
        people.add(showOperator);
        people.add(amy);
        people.add(chloe);
        for (Person person : people) {
            System.out.println("  " + person.getRole() + " -> " + person);
        }

        Person upcastVisitor = new Visitor("1004", "Ella Ford", 41);
        System.out.println(
            "\nA Person variable holding a Visitor: " + upcastVisitor);

        System.out.println("\nInvalid data is rejected by the constructor:");
        try {
            Visitor rejectedVisitor = new Visitor("10A1", "Broken identifier", 30);
            System.out.println("  unexpected success: " + rejectedVisitor);
        } catch (InvalidPersonException exception) {
            System.out.println("  rejected " + exception.getFieldName()
                               + ": " + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Part 2 - modelling the park's attractions
    // ------------------------------------------------------------------

    // Demonstrates attractions, operator assignment and inspections.
    private static void runPartTwo() {
        System.out.println("\n--- Part 2: modelling the park's attractions ---");
        demonstrateAttractions();
    }

    // Creates a ride, a show and a toilet, then inspects the ride and toilet.
    private static void demonstrateAttractions() {
        Staff rideOperator =
            new Staff("2101", "Mia Turner", 29, "Ride Operator", 30.0);
        Staff showOperator =
            new Staff("2102", "Leo Grant", 35, "Show Operator", 28.5);
        Staff inspector =
            new Staff("2103", "Owen Blake", 41, "Safety Inspector", 38.5);

        Ride coaster = new Ride("5001", "Dragon Coaster", 2);
        Show circus = new Show("5002", "Starlight Circus", 8);
        Toilet toilet = new Toilet("6001", "Toilet near the gate");

        System.out.println("\nAttractions created:");
        System.out.println("  " + coaster);
        System.out.println("  " + circus);
        System.out.println("  " + toilet);

        System.out.println("\nAssigning and removing operators:");
        coaster.assignOperator(rideOperator);
        circus.assignOperator(showOperator);
        System.out.println("  " + coaster);
        System.out.println("  " + circus);
        coaster.removeOperator();
        coaster.assignOperator(rideOperator);

        System.out.println("\nInspecting the ride:");
        inspector.performInspection(coaster, "Brakes and restraints passed.");
        System.out.println("  Ride open after inspection: " + coaster.isOpen()
            + " | last result: " + coaster.getInspectionResult());

        System.out.println("\nInspecting the toilet:");
        inspector.performInspection(toilet, "Clean and fully stocked.");
        System.out.println("  Toilet open after inspection: " + toilet.isOpen()
            + " | last result: " + toilet.getInspectionResult());

        System.out.println("\nA show is not Inspectable: only rides and "
            + "toilets are inspected.");
    }

    // ------------------------------------------------------------------
    // Part 3 - the waiting line
    // ------------------------------------------------------------------

    // Demonstrates the first-in-first-out waiting line.
    private static void runPartThree() {
        System.out.println("\n--- Part 3: the waiting line ---");
        demonstrateWaitingLine();
    }

    // Adds visitors to a ride, displays the line and serves them in order.
    private static void demonstrateWaitingLine() {
        Staff operator =
            new Staff("3101", "Nina Brooks", 27, "Ride Operator", 30.0);
        Ride ghostTrain = new Ride("5003", "Ghost Train", 2);
        ghostTrain.assignOperator(operator);

        Visitor amy = new Visitor("1101", "Amy Chen", 24, "Day Pass", 168);
        Visitor ben = new Visitor("1102", "Ben Carter", 24, "Annual Pass", 181);
        Visitor chloe = new Visitor("1103", "Chloe Reed", 19);
        Visitor dylan = new Visitor("1104", "Dylan Shaw", 31);

        System.out.println("\nJoining the line:");
        ghostTrain.addVisitorToWaitingLine(amy);
        ghostTrain.addVisitorToWaitingLine(ben);
        ghostTrain.addVisitorToWaitingLine(chloe);
        ghostTrain.addVisitorToWaitingLine(dylan);
        ghostTrain.displayWaitingLine();

        System.out.println("\nServing the next visitor:");
        ghostTrain.removeNextVisitorFromWaitingLine();
        ghostTrain.displayWaitingLine();

        System.out.println("\nServing everyone else:");
        while (ghostTrain.hasWaitingVisitors()) {
            ghostTrain.removeNextVisitorFromWaitingLine();
        }
        ghostTrain.displayWaitingLine();
        ghostTrain.removeNextVisitorFromWaitingLine();
    }

    // ------------------------------------------------------------------
    // Part 4 - the visit history
    // ------------------------------------------------------------------

    // Demonstrates recording visits, checking a visitor and two orderings.
    private static void runPartFour() {
        System.out.println("\n--- Part 4: the visit history ---");
        demonstrateVisitHistory();
    }

    // Records four visits (one visitor twice) and shows both orders.
    private static void demonstrateVisitHistory() {
        Ride coaster = new Ride("5004", "History Coaster", 3);

        Visitor amy = new Visitor("1401", "Amy Chen", 24, "Day Pass", 168);
        Visitor ben = new Visitor("1402", "Ben Carter", 30, "Annual Pass", 181);
        Visitor zoe = new Visitor("1403", "Zoe Reed", 19, "Day Pass", 150);

        System.out.println("\nRecording four visits; Amy came twice:");
        coaster.recordServedVisitor(zoe);
        coaster.recordServedVisitor(amy);
        coaster.recordServedVisitor(ben);
        coaster.recordServedVisitor(amy);

        System.out.println("\nAmy is in the history: "
            + coaster.hasServedVisitor(amy));
        System.out.println("Number of visits recorded: "
            + coaster.getServedVisitorCount());

        System.out.println("\nHistory in service order:");
        coaster.displayVisitHistory();
        System.out.println("\nHistory ordered by age:");
        coaster.displayVisitHistoryByAge();
        System.out.println("\nHistory ordered by name, then height:");
        coaster.displayVisitHistoryByName();
    }

    // ------------------------------------------------------------------
    // Part 5 - operating an attraction
    // ------------------------------------------------------------------

    // Demonstrates cycles, capacity, refusals and an empty show.
    private static void runPartFive() {
        System.out.println("\n--- Part 5: operating an attraction ---");
        demonstrateCycleOperation();
    }

    // Runs rides and shows, including every refusal reason.
    private static void demonstrateCycleOperation() {
        Staff rideOperator =
            new Staff("4101", "Mia Turner", 29, "Ride Operator", 30.0);
        Staff showOperator =
            new Staff("4102", "Leo Grant", 35, "Show Operator", 28.5);
        Staff inspector =
            new Staff("4103", "Owen Blake", 41, "Safety Inspector", 38.5);

        Ride coaster = new Ride("5005", "Cycle Coaster", 2);
        Show circus = new Show("5006", "Evening Circus", 3);

        Visitor amy = new Visitor("1501", "Amy Chen", 24, "Day Pass", 168);
        Visitor ben = new Visitor("1502", "Ben Carter", 24, "Annual Pass", 181);
        Visitor chloe = new Visitor("1503", "Chloe Reed", 19);
        Visitor dylan = new Visitor("1504", "Dylan Shaw", 31);
        Visitor ella = new Visitor("1505", "Ella Ford", 41);

        coaster.assignOperator(rideOperator);
        System.out.println("\nRide before any cycle: waiting "
            + coaster.getWaitingVisitorCount() + ", history "
            + coaster.getServedVisitorCount() + ", cycles "
            + coaster.getCyclesRun() + ".");
        coaster.addVisitorToWaitingLine(amy);
        coaster.addVisitorToWaitingLine(ben);
        coaster.addVisitorToWaitingLine(chloe);
        coaster.addVisitorToWaitingLine(dylan);
        coaster.addVisitorToWaitingLine(ella);

        System.out.println("\nCycle 1 (capacity 2):");
        coaster.runCycle();
        System.out.println("  Ride now: waiting " + coaster.getWaitingVisitorCount()
            + ", history " + coaster.getServedVisitorCount()
            + ", cycles " + coaster.getCyclesRun() + ".");
        System.out.println("\nCycle 2 (capacity 2):");
        coaster.runCycle();
        System.out.println("  Ride now: waiting " + coaster.getWaitingVisitorCount()
            + ", history " + coaster.getServedVisitorCount()
            + ", cycles " + coaster.getCyclesRun() + ".");
        System.out.println("\nCycle 3 (one visitor left):");
        coaster.runCycle();
        System.out.println("  Ride now: waiting " + coaster.getWaitingVisitorCount()
            + ", history " + coaster.getServedVisitorCount()
            + ", cycles " + coaster.getCyclesRun() + ".");
        System.out.println("\nCycle 4 (empty line):");
        coaster.runCycle();

        System.out.println("\nClosed for inspection:");
        coaster.addVisitorToWaitingLine(amy);
        coaster.startInspection(inspector);
        coaster.runCycle();
        coaster.finishInspection("Reopened after the check.");

        System.out.println("\nNo operator:");
        coaster.removeOperator();
        coaster.runCycle();

        System.out.println("\nShow with an empty house:");
        circus.assignOperator(showOperator);
        circus.runCycle();
        System.out.println("  Show now: waiting " + circus.getWaitingVisitorCount()
            + ", history " + circus.getServedVisitorCount()
            + ", cycles " + circus.getCyclesRun() + ".");
        circus.removeOperator();
        System.out.println("\nShow without an operator:");
        circus.runCycle();
    }

    // ------------------------------------------------------------------
    // Part 6 - managing the park
    // ------------------------------------------------------------------

    // Demonstrates registration, lookup and the two park reports.
    private static void runPartSix() {
        System.out.println("\n--- Part 6: managing the park ---");
        demonstrateParkManagement();
    }

    // Registers two attractions, serves visitors across both and reports.
    private static void demonstrateParkManagement() {
        Park park = new Park("Sunny Harbour Park");
        Ride coaster = new Ride("6001", "Dragon Coaster", 2);
        Show circus = new Show("6002", "Starlight Circus", 3);

        System.out.println("\nRegistering attractions:");
        park.registerAttraction(coaster);
        park.registerAttraction(circus);
        System.out.println("  " + park + ".");

        Staff rideOperator =
            new Staff("6101", "Mia Turner", 29, "Ride Operator", 30.0);
        Staff showOperator =
            new Staff("6102", "Leo Grant", 35, "Show Operator", 28.5);
        coaster.assignOperator(rideOperator);
        circus.assignOperator(showOperator);

        Visitor amy = new Visitor("2001", "Amy Chen", 24, "Day Pass", 168);
        Visitor ben = new Visitor("2002", "Ben Carter", 24, "Annual Pass", 181);
        Visitor chloe = new Visitor("2003", "Chloe Reed", 19);
        Visitor dylan = new Visitor("2004", "Dylan Shaw", 31);

        coaster.addVisitorToWaitingLine(amy);
        coaster.addVisitorToWaitingLine(ben);
        coaster.addVisitorToWaitingLine(amy);
        coaster.addVisitorToWaitingLine(chloe);
        System.out.println("\nRunning the coaster twice:");
        coaster.runCycle();
        coaster.runCycle();

        circus.addVisitorToWaitingLine(amy);
        circus.addVisitorToWaitingLine(dylan);
        System.out.println("\nRunning the circus once:");
        circus.runCycle();

        System.out.println("\nLooking up attractions by identifier:");
        park.findAttractionByIdentifier("6001");
        park.findAttractionByIdentifier("9999");

        System.out.println("\nSeats per attraction:");
        park.displaySeatsByAttraction();
        System.out.println("  Total seats in the park: "
            + park.getTotalSeatsServed() + ".");
        System.out.println("  Distinct visitors in the park: "
            + park.getDistinctVisitorCount() + ".");
    }

    // ------------------------------------------------------------------
    // Part 7 - saving and restoring the park
    // ------------------------------------------------------------------

    // Demonstrates saving, loading, a missing file and a broken file.
    private static void runPartSeven() {
        System.out.println("\n--- Part 7: saving and restoring the park ---");
        demonstrateParkFileStore();
    }

    // Builds a park, saves it, loads it back and checks the bad-file paths.
    private static void demonstrateParkFileStore() {
        Park park = new Park("Sunny Harbour Park");
        Ride coaster = new Ride("7001", "Dragon Coaster", 2);
        Show circus = new Show("7002", "Starlight Circus", 3);
        park.registerAttraction(coaster);
        park.registerAttraction(circus);

        Staff rideOperator =
            new Staff("7101", "Mia Turner", 29, "Ride Operator", 30.0);
        Staff showOperator =
            new Staff("7102", "Leo Grant", 35, "Show Operator", 28.5);
        coaster.assignOperator(rideOperator);
        circus.assignOperator(showOperator);

        Visitor amy = new Visitor("2101", "Amy Chen", 24, "Day Pass", 168);
        Visitor ben = new Visitor("2102", "Ben Carter", 24, "Annual Pass", 181);
        Visitor chloe = new Visitor("2103", "Chloe Reed", 19);
        Visitor dylan = new Visitor("2104", "Dylan Shaw", 31);

        coaster.addVisitorToWaitingLine(amy);
        coaster.addVisitorToWaitingLine(ben);
        coaster.addVisitorToWaitingLine(chloe);
        coaster.runCycle();
        circus.addVisitorToWaitingLine(amy);
        circus.addVisitorToWaitingLine(dylan);
        circus.runCycle();

        ParkFileStore store = new ParkFileStore();
        try {
            store.save(park, "park-backup.txt");
            Park restored = store.load("park-backup.txt");
            System.out.println("\nRestored park: " + restored);
            System.out.println("  Attractions restored: "
                + restored.getAttractionCount());
            Attraction restoredCoaster =
                restored.findAttractionByIdentifier("7001");
            System.out.println("  Restored coaster operator: "
                + restoredCoaster.getOperator().getName());
            System.out.println("  Coaster waiting: "
                + restoredCoaster.getWaitingVisitorCount()
                + ", history: " + restoredCoaster.getServedVisitorCount());
            System.out.println("  Total seats: " + restored.getTotalSeatsServed()
                + ", distinct visitors: "
                + restored.getDistinctVisitorCount());
        } catch (ParkFileException exception) {
            System.out.println("  Could not save or load: "
                + exception.getMessage());
        }

        System.out.println("\nLoading a missing file:");
        try {
            store.load("missing-park-file.txt");
        } catch (ParkFileException exception) {
            System.out.println("  Reported: " + exception.getMessage());
        }

        System.out.println("\nLoading a file with broken lines:");
        writeBrokenParkFile();
        try {
            Park brokenPark = store.load("park-broken.txt");
            System.out.println("  Attractions restored: "
                + brokenPark.getAttractionCount());
            System.out.println("  Skipped records: "
                + store.getSkippedRecordCount());
        } catch (ParkFileException exception) {
            System.out.println("  Reported: " + exception.getMessage());
        }
    }

    // Writes a small file that contains one of each kind of faulty line.
    private static void writeBrokenParkFile() {
        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter("park-broken.txt"))) {
            writer.write("PARK|Broken Park");
            writer.newLine();
            writer.write("STAFF|2101|Mia Turner|29|Ride Operator|30.00");
            writer.newLine();
            writer.write("VISITOR|3001|Amy Chen|24|Day Pass|168");
            writer.newLine();
            writer.write("ATTRACTION|Ride|7001|Broken Ride|2|2101");
            writer.newLine();
            writer.write("VISITOR|this line is broken");
            writer.newLine();
            writer.write("WAITING|7001|9999");
            writer.newLine();
            writer.write("HISTORY|7001|3001");
            writer.newLine();
            writer.write("ATTRACTION|Show|7002|Broken Show|3|-");
            writer.newLine();
            writer.write("BROKEN|unknown record");
            writer.newLine();
        } catch (IOException exception) {
            System.out.println("  Could not write the broken file: "
                + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Tests
    // ------------------------------------------------------------------

    // Test 1 - Part 1: the people classes.
    // The assertions are grouped by class: Person first (the identifier rule,
    // the rejected values and upcasting), then Staff (defaults, rejected
    // values and equality), then Visitor (ordering, equality and defaults).
    private static void test1() {
        System.out.println("\n  Test1 - Part 1: Person, Staff and Visitor");

        // ---- Person: the static identifier rule ----
        check("Person.isValidIdentifier(\"1001\") is true",
              Person.isValidIdentifier("1001"));
        check("Person.isValidIdentifier(\"\") is false",
              !Person.isValidIdentifier(""));
        check("Person.isValidIdentifier(\"10A1\") is false",
              !Person.isValidIdentifier("10A1"));
        check("Person.isValidIdentifier(null) is false",
              !Person.isValidIdentifier(null));

        // ---- Person: invalid values are rejected ----
        String ageFieldName = null;
        try {
            new Visitor("9001", "Too Old", 130);
        } catch (InvalidPersonException exception) {
            ageFieldName = exception.getFieldName();
        }
        check("age 130 is rejected with field \"age\"",
              "age".equals(ageFieldName));

        String nameFieldName = null;
        try {
            new Staff("9002", "   ", 30);
        } catch (InvalidPersonException exception) {
            nameFieldName = exception.getFieldName();
        }
        check("a blank name is rejected with field \"name\"",
              "name".equals(nameFieldName));

        // ---- Person: upcasting and polymorphic methods ----
        Person visitorPerson =
            new Visitor("1005", "Grace Hall", 28, "Day Pass", 170);
        check("a Person variable holds a Visitor",
              visitorPerson instanceof Visitor);
        check("getRole() returns \"Visitor\"",
              "Visitor".equals(visitorPerson.getRole()));
        check("toString() uses the Visitor version",
              visitorPerson.toString().contains("Day Pass"));

        Person staffPerson =
            new Staff("2003", "Liam Stone", 45, "Show Operator", 29.0);
        check("getRole() returns \"Staff\"",
              "Staff".equals(staffPerson.getRole()));
        check("the same variable type holds a Staff",
              staffPerson instanceof Staff);

        // ---- Staff: the default constructor values ----
        Staff defaultStaff = new Staff("2010", "Default Position", 30);
        check("position defaults to \"" + Staff.DEFAULT_POSITION + "\"",
              Staff.DEFAULT_POSITION.equals(defaultStaff.getPosition()));
        check("rate defaults to " + Staff.DEFAULT_HOURLY_RATE,
              defaultStaff.getHourlyRate() == Staff.DEFAULT_HOURLY_RATE);
        check("toString() shows the position",
              defaultStaff.toString().contains(Staff.DEFAULT_POSITION));

        // ---- Staff: invalid values are rejected ----
        String rateFieldName = null;
        try {
            new Staff("2011", "Bad Rate", 30, "Operator", -1.0);
        } catch (InvalidPersonException exception) {
            rateFieldName = exception.getFieldName();
        }
        check("rate -1.0 is rejected with field \"hourlyRate\"",
              "hourlyRate".equals(rateFieldName));

        String positionFieldName = null;
        try {
            new Staff("2012", "No Position", 30, "  ", 20.0);
        } catch (InvalidPersonException exception) {
            positionFieldName = exception.getFieldName();
        }
        check("a blank position is rejected with field \"position\"",
              "position".equals(positionFieldName));

        // ---- Staff: equality by identifier and class ----
        Staff firstStaff =
            new Staff("2013", "Dana Whitfield", 34, "Ride Operator", 31.5);
        Staff secondStaff =
            new Staff("2013", "Dana Whitfield", 34, "Ride Operator", 32.0);
        check("the same identifier gives equals()",
              firstStaff.equals(secondStaff));
        check("the same identifier gives the same hashCode()",
              firstStaff.hashCode() == secondStaff.hashCode());
        Person otherKind = new Visitor("2013", "Different Kind", 33);
        check("a Staff is not equal to a Visitor with the same identifier",
              !firstStaff.equals(otherKind));

        // ---- Visitor: ordering by age ----
        ArrayList<Visitor> visitors = new ArrayList<Visitor>();
        visitors.add(new Visitor("3003", "Older", 40));
        visitors.add(new Visitor("3001", "Youngest", 19));
        visitors.add(new Visitor("3002", "Middle", 24));
        visitors.add(new Visitor("3004", "Same Age", 24));
        Collections.sort(visitors);
        check("the youngest visitor comes first",
              visitors.get(0).getAge() == 19);
        check("the oldest visitor comes last",
              visitors.get(3).getAge() == 40);
        boolean ascending = true;
        for (int index = 1; index < visitors.size(); index++) {
            if (visitors.get(index - 1).getAge()
                > visitors.get(index).getAge()) {
                ascending = false;
            }
        }
        check("the whole list is in ascending age order", ascending);
        check("the two 24-year-olds are ordered by identifier",
              visitors.get(1).getIdentifier()
                  .compareTo(visitors.get(2).getIdentifier()) < 0);

        // ---- Visitor: equality and de-duplication ----
        Visitor firstVisitor =
            new Visitor("4001", "Amy Chen", 24, "Day Pass", 168);
        Visitor secondVisitor =
            new Visitor("4001", "Amy Chen", 24, "Annual Pass", 180);
        check("the same identifier means the same visitor",
              firstVisitor.equals(secondVisitor));
        check("the same identifier gives the same hashCode()",
              firstVisitor.hashCode() == secondVisitor.hashCode());
        HashSet<Visitor> distinctVisitors = new HashSet<Visitor>();
        distinctVisitors.add(firstVisitor);
        distinctVisitors.add(secondVisitor);
        check("a HashSet keeps only one copy", distinctVisitors.size() == 1);

        // ---- Visitor: the default constructor values ----
        Visitor defaultVisitor = new Visitor("4002", "Chloe Reed", 17);
        check("ticket defaults to \"" + Visitor.DEFAULT_TICKET_TYPE + "\"",
              Visitor.DEFAULT_TICKET_TYPE.equals(defaultVisitor.getTicketType()));
        check("height defaults to " + Visitor.DEFAULT_HEIGHT_CENTIMETRES + " cm",
              defaultVisitor.getHeightCentimetres()
                  == Visitor.DEFAULT_HEIGHT_CENTIMETRES);
        check("toString() shows the ticket",
              defaultVisitor.toString().contains(Visitor.DEFAULT_TICKET_TYPE));
        check("toString() shows the height",
              defaultVisitor.toString()
                  .contains(Visitor.DEFAULT_HEIGHT_CENTIMETRES + " cm"));
    }

    // Test 2 - Part 2: attractions, operators and inspections.
    // The assertions cover the operator link, the two different run rules,
    // the inspection contract and the independence of the inspection records.
    private static void test2() {
        System.out.println("\n  Test2 - Part 2: Attraction, Ride, Show, Toilet");

        Staff operator =
            new Staff("2201", "Mia Turner", 29, "Ride Operator", 30.0);
        Staff inspector =
            new Staff("2202", "Owen Blake", 41, "Safety Inspector", 38.5);

        // ---- the operator link ----
        Ride ride = new Ride("5101", "Test Coaster", 2);
        check("a new ride has no operator", !ride.hasOperator());
        ride.assignOperator(operator);
        check("the operator is remembered", ride.hasOperator());
        check("the operator can be read back",
              operator.equals(ride.getOperator()));
        ride.removeOperator();
        check("the operator can be removed", !ride.hasOperator());

        // ---- the two run rules ----
        ride.assignOperator(operator);
        check("a ride with no visitors does not run", !ride.canRunCycle());
        Show show = new Show("5102", "Test Show", 4);
        check("a show with no operator does not run", !show.canRunCycle());
        show.assignOperator(operator);
        check("a show runs even with an empty house", show.canRunCycle());

        // ---- inspection closes the ride ----
        ride.startInspection(inspector);
        check("the ride is closed during inspection", !ride.isOpen());
        check("the status names the inspector",
              ride.getInspectionStatus().contains("Owen Blake"));
        check("a closed ride cannot run", !ride.canRunCycle());
        ride.finishInspection("Brakes passed.");
        check("the ride opens after inspection", ride.isOpen());
        check("the result is recorded",
              "Brakes passed.".equals(ride.getInspectionResult()));

        // ---- a toilet honours the same contract ----
        Toilet toilet = new Toilet("6101", "Test Toilet");
        toilet.startInspection(inspector);
        check("the toilet is closed during inspection", !toilet.isOpen());
        toilet.finishInspection("Clean.");
        check("the toilet opens after inspection", toilet.isOpen());
        check("the toilet records its result",
              "Clean.".equals(toilet.getInspectionResult()));

        // ---- the two records are independent ----
        check("the ride and the toilet keep separate results",
              !toilet.getInspectionResult().equals(ride.getInspectionResult()));

        // ---- a blank result is rejected ----
        boolean rejected = false;
        try {
            ride.startInspection(inspector);
            ride.finishInspection("   ");
        } catch (IllegalArgumentException exception) {
            rejected = true;
        }
        check("a blank inspection result is rejected", rejected);
        ride.finishInspection("Re-checked.");
        check("the ride is open again after the retry", ride.isOpen());
    }

    // Test 3 - Part 3: the waiting line.
    // The assertions cover the first-in-first-out order, the empty line, the
    // link between the line and the ride rule, and the unlimited line size.
    private static void test3() {
        System.out.println("\n  Test3 - Part 3: the waiting line");

        Staff operator =
            new Staff("3201", "Nina Brooks", 27, "Ride Operator", 30.0);
        Ride ride = new Ride("5201", "Test Ghost Train", 2);
        ride.assignOperator(operator);

        Visitor first = new Visitor("1201", "Amy Chen", 24);
        Visitor second = new Visitor("1202", "Ben Carter", 24);
        Visitor third = new Visitor("1203", "Chloe Reed", 19);

        // ---- an attraction starts with an empty line ----
        check("a new attraction has an empty line",
              ride.getWaitingVisitorCount() == 0);

        // ---- visitors join the end of the line ----
        ride.addVisitorToWaitingLine(first);
        ride.addVisitorToWaitingLine(second);
        ride.addVisitorToWaitingLine(third);
        check("three visitors are waiting",
              ride.getWaitingVisitorCount() == 3);

        // ---- the front visitor is served first ----
        Visitor served = ride.removeNextVisitorFromWaitingLine();
        check("the first visitor is served first", first.equals(served));
        check("the line shrinks to two",
              ride.getWaitingVisitorCount() == 2);
        served = ride.removeNextVisitorFromWaitingLine();
        check("the second visitor is served next", second.equals(served));
        served = ride.removeNextVisitorFromWaitingLine();
        check("the third visitor is served last", third.equals(served));
        check("the line is empty again", ride.getWaitingVisitorCount() == 0);

        // ---- an empty line is handled politely ----
        served = ride.removeNextVisitorFromWaitingLine();
        check("an empty line returns null", served == null);

        // ---- the line feeds the ride rule ----
        check("the ride cannot run without a waiting visitor",
              !ride.canRunCycle());
        ride.addVisitorToWaitingLine(first);
        check("the ride can run with a visitor waiting", ride.canRunCycle());

        // ---- the line has no fixed limit ----
        for (int number = 0; number < 20; number++) {
            ride.addVisitorToWaitingLine(
                new Visitor("1300" + number, "Guest " + number, 20));
        }
        check("the line holds twenty-one visitors",
              ride.getWaitingVisitorCount() == 21);

        // ---- a null visitor is rejected ----
        boolean rejected = false;
        try {
            ride.addVisitorToWaitingLine(null);
        } catch (IllegalArgumentException exception) {
            rejected = true;
        }
        check("a null visitor is rejected", rejected);
    }

    // Test 4 - Part 4: the visit history.
    // The assertions cover duplicates, membership, the count and the two
    // independent orderings (by age, and by name with height as the tie-break).
    private static void test4() {
        System.out.println("\n  Test4 - Part 4: the visit history");

        Ride ride = new Ride("5401", "History Test Ride", 2);
        Visitor amyTall = new Visitor("1601", "Amy Chen", 24, "Day Pass", 170);
        Visitor amyShort = new Visitor("1602", "Amy Chen", 24, "Day Pass", 150);
        Visitor ben = new Visitor("1603", "Ben Carter", 19, "Annual Pass", 181);

        check("a new attraction has an empty history",
              ride.getServedVisitorCount() == 0);
        check("an unknown visitor is not in the history",
              !ride.hasServedVisitor(amyTall));

        ride.recordServedVisitor(amyTall);
        ride.recordServedVisitor(ben);
        ride.recordServedVisitor(amyShort);
        check("three visits are recorded", ride.getServedVisitorCount() == 3);
        check("a visitor may appear more than once",
              ride.hasServedVisitor(amyTall) && ride.hasServedVisitor(ben));

        ArrayList<Visitor> history = ride.getVisitHistory();
        check("the history keeps service order",
              history.get(0).equals(amyTall) && history.get(1).equals(ben)
              && history.get(2).equals(amyShort));

        ArrayList<Visitor> byAge = new ArrayList<Visitor>(history);
        Collections.sort(byAge);
        check("age order starts with the youngest", byAge.get(0).getAge() == 19);
        check("age order ends with the oldest", byAge.get(2).getAge() == 24);

        ArrayList<Visitor> byName = new ArrayList<Visitor>(history);
        Collections.sort(byName, new Comparator<Visitor>() {
            @Override
            public int compare(Visitor first, Visitor second) {
                int nameComparison = first.getName().compareTo(second.getName());
                if (nameComparison != 0) {
                    return nameComparison;
                }
                return first.getHeightCentimetres()
                    - second.getHeightCentimetres();
            }
        });
        check("name order starts with Amy Chen",
              "Amy Chen".equals(byName.get(0).getName()));
        check("the same name is decided by height",
              byName.get(0).getHeightCentimetres() == 150);
        check("name order ends with Ben Carter",
              "Ben Carter".equals(byName.get(2).getName()));
        check("the original history is unchanged",
              history.get(0).equals(amyTall));
    }

    // Test 5 - Part 5: operating an attraction.
    // The assertions cover capacity, cycle counting, history updates and the
    // three refusal reasons for a ride, plus the empty show.
    private static void test5() {
        System.out.println("\n  Test5 - Part 5: operating an attraction");

        Staff operator =
            new Staff("4501", "Mia Turner", 29, "Ride Operator", 30.0);
        Staff inspector =
            new Staff("4502", "Owen Blake", 41, "Safety Inspector", 38.5);
        Ride ride = new Ride("5501", "Cycle Test Ride", 2);

        Visitor amy = new Visitor("1701", "Amy Chen", 24);
        Visitor ben = new Visitor("1702", "Ben Carter", 24);
        Visitor chloe = new Visitor("1703", "Chloe Reed", 19);

        // ---- no operator ----
        ride.addVisitorToWaitingLine(amy);
        ride.runCycle();
        check("a ride without an operator does not run",
              ride.getCyclesRun() == 0);
        check("the visitor is still waiting",
              ride.getWaitingVisitorCount() == 1);

        // ---- empty line ----
        ride.assignOperator(operator);
        ride.removeNextVisitorFromWaitingLine();
        ride.runCycle();
        check("a ride with an empty line does not run",
              ride.getCyclesRun() == 0);

        // ---- capacity and cycle count ----
        ride.addVisitorToWaitingLine(amy);
        ride.addVisitorToWaitingLine(ben);
        ride.addVisitorToWaitingLine(chloe);
        ride.runCycle();
        check("one cycle serves the capacity",
              ride.getServedVisitorCount() == 2);
        check("the third visitor is still waiting",
              ride.getWaitingVisitorCount() == 1);
        check("the first cycle is counted", ride.getCyclesRun() == 1);

        ride.runCycle();
        check("the second cycle serves the last visitor",
              ride.getServedVisitorCount() == 3);
        check("the line is empty", ride.getWaitingVisitorCount() == 0);
        check("two cycles are counted", ride.getCyclesRun() == 2);

        ride.runCycle();
        check("an empty ride does not run again", ride.getCyclesRun() == 2);

        // ---- closed for inspection ----
        ride.addVisitorToWaitingLine(amy);
        ride.startInspection(inspector);
        ride.runCycle();
        check("a closed ride does not run", ride.getCyclesRun() == 2);
        ride.finishInspection("Reopened.");

        // ---- show rules ----
        Show show = new Show("5502", "Cycle Test Show", 3);
        show.runCycle();
        check("a show without an operator does not run",
              show.getCyclesRun() == 0);
        show.assignOperator(operator);
        show.runCycle();
        check("a show runs to an empty house", show.getCyclesRun() == 1);
        check("an empty show records no visitor",
              show.getServedVisitorCount() == 0);

        show.addVisitorToWaitingLine(amy);
        show.addVisitorToWaitingLine(ben);
        show.addVisitorToWaitingLine(chloe);
        show.runCycle();
        check("a show serves its capacity", show.getServedVisitorCount() == 3);
    }

    // Test 6 - Part 6: managing the park.
    // The assertions cover registration, one-step lookup, seats and the
    // distinct visitor count, including duplicate objects for one person.
    private static void test6() {
        System.out.println("\n  Test6 - Part 6: managing the park");

        Park park = new Park("Test Park");
        Ride ride = new Ride("6101", "Test Coaster", 2);
        Show show = new Show("6102", "Test Circus", 3);

        park.registerAttraction(ride);
        park.registerAttraction(show);
        check("two attractions are registered",
              park.getAttractionCount() == 2);

        boolean duplicateRejected = false;
        try {
            park.registerAttraction(ride);
        } catch (IllegalArgumentException exception) {
            duplicateRejected = true;
        }
        check("a duplicate identifier is rejected", duplicateRejected);

        check("lookup returns the same object",
              park.findAttractionByIdentifier("6101") == ride);
        check("an unknown identifier returns null",
              park.findAttractionByIdentifier("9999") == null);

        Visitor amy = new Visitor("1801", "Amy Chen", 24);
        Visitor amyAgain = new Visitor("1801", "Amy Chen", 24);
        Visitor ben = new Visitor("1802", "Ben Carter", 24);
        ride.recordServedVisitor(amy);
        ride.recordServedVisitor(ben);
        show.recordServedVisitor(amyAgain);

        check("the ride has served two seats",
              ride.getServedVisitorCount() == 2);
        check("the show has served one seat",
              show.getServedVisitorCount() == 1);
        check("the park total counts every seat",
              park.getTotalSeatsServed() == 3);
        check("the park counts two distinct visitors",
              park.getDistinctVisitorCount() == 2);

        boolean nullRejected = false;
        try {
            park.registerAttraction(null);
        } catch (IllegalArgumentException exception) {
            nullRejected = true;
        }
        check("a null attraction is rejected", nullRejected);

        Park emptyPark = new Park("Empty Park");
        check("an empty park has no distinct visitors",
              emptyPark.getDistinctVisitorCount() == 0);
    }

    // Test 7 - Part 7: saving and restoring the park.
    // The assertions cover a full round trip, the order of the waiting line
    // and history, a missing file and a file with broken lines.
    private static void test7() {
        System.out.println("\n  Test7 - Part 7: saving and restoring the park");

        Park park = new Park("Test Park");
        Ride ride = new Ride("7101", "Saved Coaster", 2);
        Show show = new Show("7102", "Saved Circus", 3);
        park.registerAttraction(ride);
        park.registerAttraction(show);
        Staff operator =
            new Staff("7103", "Mia Turner", 29, "Ride Operator", 30.0);
        ride.assignOperator(operator);
        show.assignOperator(operator);

        Visitor amy = new Visitor("1701", "Amy Chen", 24);
        Visitor ben = new Visitor("1702", "Ben Carter", 24);
        Visitor chloe = new Visitor("1703", "Chloe Reed", 19);
        ride.addVisitorToWaitingLine(amy);
        ride.addVisitorToWaitingLine(ben);
        ride.addVisitorToWaitingLine(chloe);
        ride.runCycle();
        show.addVisitorToWaitingLine(amy);
        show.runCycle();

        ParkFileStore store = new ParkFileStore();
        boolean saved = true;
        try {
            store.save(park, "test-park-roundtrip.txt");
        } catch (ParkFileException exception) {
            saved = false;
        }
        check("the park can be saved", saved);

        Park restored = null;
        try {
            restored = store.load("test-park-roundtrip.txt");
        } catch (ParkFileException exception) {
            restored = null;
        }
        check("the park can be loaded", restored != null);
        check("both attractions are restored",
              restored.getAttractionCount() == 2);

        Attraction restoredRide = restored.findAttractionByIdentifier("7101");
        check("the ride keeps its operator",
              restoredRide.hasOperator()
              && "7103".equals(restoredRide.getOperator().getIdentifier()));
        check("the waiting line keeps its order",
              restoredRide.getWaitingVisitorCount() == 1
              && "1703".equals(restoredRide.getWaitingVisitors()
                  .get(0).getIdentifier()));
        check("the ride history keeps its order",
              restoredRide.getServedVisitorCount() == 2
              && "1701".equals(restoredRide.getVisitHistory()
                  .get(0).getIdentifier())
              && "1702".equals(restoredRide.getVisitHistory()
                  .get(1).getIdentifier()));
        check("the show history is restored",
              restored.findAttractionByIdentifier("7102")
                  .getServedVisitorCount() == 1);
        check("the seats and distinct visitors survive",
              restored.getTotalSeatsServed() == 3
              && restored.getDistinctVisitorCount() == 2);

        boolean missingReported = false;
        try {
            store.load("missing-test-park.txt");
        } catch (ParkFileException exception) {
            missingReported = true;
        }
        check("a missing file is reported", missingReported);

        writeBrokenTestFile();
        Park broken = null;
        try {
            broken = store.load("test-park-broken.txt");
        } catch (ParkFileException exception) {
            broken = null;
        }
        check("a broken file still loads a park", broken != null);
        check("the valid attractions survive",
              broken.getAttractionCount() == 2);
        check("the valid history survives",
              broken.findAttractionByIdentifier("7201")
                  .getServedVisitorCount() == 1);
        check("the broken records are counted",
              store.getSkippedRecordCount() == 3);
    }

    // Writes a file with a broken visitor line, an unknown reference and an
    // unknown record type, mixed with records that are still valid.
    private static void writeBrokenTestFile() {
        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter("test-park-broken.txt"))) {
            writer.write("PARK|Broken Test Park");
            writer.newLine();
            writer.write("STAFF|2201|Mia Turner|29|Ride Operator|30.00");
            writer.newLine();
            writer.write("VISITOR|3201|Amy Chen|24|Day Pass|168");
            writer.newLine();
            writer.write("ATTRACTION|Ride|7201|Broken Ride|2|2201");
            writer.newLine();
            writer.write("VISITOR|broken visitor line");
            writer.newLine();
            writer.write("WAITING|7201|9999");
            writer.newLine();
            writer.write("HISTORY|7201|3201");
            writer.newLine();
            writer.write("ATTRACTION|Show|7202|Broken Show|3|-");
            writer.newLine();
            writer.write("BROKEN|unknown record");
            writer.newLine();
        } catch (IOException exception) {
            System.out.println("  Could not write the broken file: "
                + exception.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Test helpers
    // ------------------------------------------------------------------

    // Records one assertion and prints it.
    // The helper is static because it belongs to the test run, not to any one
    // object. The first argument is the assertion text, the second is the
    // condition that must be true.
    private static void check(String description, boolean condition) {
        if (condition) {
            testsPassed++;
            System.out.println("      [PASS] " + description);
        } else {
            testsFailed++;
            System.out.println("      [FAIL] " + description);
        }
    }
}

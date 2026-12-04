import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/*
 * The entry point of the theme park system.
 *
 * The main method is the scripted simulation the brief asks for: there is no
 * user interface, so every demonstration prints what it did to the console.
 * The simulation is divided into the eight parts of the assessment. Each part
 * is demonstrated first, then the test method of the class under test runs.
 * Every test method lives in the class it checks, so main only calls them.
 *
 * Student: Ziliang Lu (25259146)
 */
public class AssignmentTwo {

    // The line of equals signs used around the title.
    private static final String SEPARATOR_LINE =
        "==============================================================";

    // Runs the whole simulation.
    // With the argument "console" it starts the interactive manager console;
    // otherwise it runs the scripted demos and the class tests.
    public static void main(String[] arguments) {
        if (arguments.length > 0 && "console".equalsIgnoreCase(arguments[0])) {
            ParkConsole.run();
            return;
        }
        printBanner();

        // Part 1 - modelling the park's people
        runPartOne();
        Person.test();
        Staff.test();
        Visitor.test();

        // Part 2 - modelling the park's attractions
        runPartTwo();
        Ride.test();
        Show.test();
        Toilet.test();

        // Part 3 - the waiting line
        runPartThree();

        // Part 4 - the visit history
        runPartFour();
        Attraction.test();

        // Part 5 - operating an attraction
        runPartFive();

        // Part 6 - managing the park
        runPartSix();
        Park.test();

        // Part 7 - saving and restoring the park
        runPartSeven();
        ParkFileStore.test();

        // Part 8 - running the park concurrently
        runPartEight();
        ParkRunner.test();

        TestSupport.printSummary();
    }

    // Prints the title block of the simulation.
    private static void printBanner() {
        System.out.println(SEPARATOR_LINE);
        System.out.println(" PROG2004 Assessment 2 - Theme Park Attraction System");
        System.out.println(" Student: Ziliang Lu (25259146)");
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

        System.out.println("\nVisitors stored in an array:");
        Visitor[] visitorGroup = {amy, ben, chloe};
        for (Visitor visitor : visitorGroup) {
            System.out.println("  " + visitor);
        }
        Staff[] staffGroup = {rideOperator, showOperator};
        System.out.println("\nStaff stored in an array:");
        for (Staff staff : staffGroup) {
            System.out.println("  " + staff);
        }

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
            store.save(park, "data/park-backup.txt");
            Park restored = store.load("data/park-backup.txt");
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
            store.load("data/missing-park-file.txt");
        } catch (ParkFileException exception) {
            System.out.println("  Reported: " + exception.getMessage());
        }

        System.out.println("\nLoading a file with broken lines:");
        writeBrokenParkFile();
        try {
            Park brokenPark = store.load("data/park-broken.txt");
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
        new File("data").mkdirs();
        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter("data/park-broken.txt"))) {
            writer.write("PARK|Broken Park");
            writer.newLine();
            writer.write("STAFF|2101|Mia Turner|29|Female|Ride Operator|30.00");
            writer.newLine();
            writer.write("VISITOR|3001|Amy Chen|24|Female|Day Pass|168");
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
    // Part 8 - running the park concurrently
    // ------------------------------------------------------------------

    // Demonstrates two attractions running at the same time.
    private static void runPartEight() {
        System.out.println("\n--- Part 8: running the park concurrently ---");
        demonstrateConcurrentOperation();
    }

    // Starts a ride and a show in a pool, waits for both and reports the total.
    private static void demonstrateConcurrentOperation() {
        Park park = new Park("Concurrent Harbour Park");
        Ride coaster = new Ride("8001", "Dragon Coaster", 2);
        Show circus = new Show("8002", "Starlight Circus", 3);
        park.registerAttraction(coaster);
        park.registerAttraction(circus);

        Staff rideOperator =
            new Staff("8101", "Mia Turner", 29, "Ride Operator", 30.0);
        Staff showOperator =
            new Staff("8102", "Leo Grant", 35, "Show Operator", 28.5);
        coaster.assignOperator(rideOperator);
        circus.assignOperator(showOperator);

        for (int number = 0; number < 6; number++) {
            coaster.addVisitorToWaitingLine(
                new Visitor("350" + number, "Rider " + number, 24));
            circus.addVisitorToWaitingLine(
                new Visitor("360" + number, "Guest " + number, 24));
        }

        ParkServiceCounter counter = new ParkServiceCounter();
        ParkRunner rideRunner = new ParkRunner(coaster, 3, counter, 60);
        ParkRunner showRunner = new ParkRunner(circus, 2, counter, 60);

        System.out.println("\nStarting both attractions in a pool of two threads:");
        ExecutorService executor = Executors.newFixedThreadPool(2);
        boolean terminated = false;
        try {
            executor.submit(rideRunner);
            executor.submit(showRunner);
            executor.shutdown();
            terminated = executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        } finally {
            if (!terminated) {
                executor.shutdownNow();
            }
        }

        System.out.println("\nFinal report:");
        System.out.println("  All runners finished: " + terminated);
        System.out.println("  Shared total: " + counter.getTotalVisitors());
        System.out.println("  History total: " + park.getTotalSeatsServed());
        System.out.println("  Maximum active runners: "
            + counter.getMaximumActiveRunners());
        System.out.println("  Ride cycles: " + coaster.getCyclesRun()
            + ", show cycles: " + circus.getCyclesRun());
    }
}

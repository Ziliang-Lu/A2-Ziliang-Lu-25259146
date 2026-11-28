import java.util.ArrayList;
import java.util.Collections;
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

        // Parts 2 to 8 are added in the next steps.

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



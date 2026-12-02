/*
 * Part 1 to Part 7: the small assertion helper shared by the test methods
 * that live in each business class.
 *
 * Every class owns a public static test() method, so the test code stays with
 * the class it checks and the main method only calls those test methods. The
 * counters and the final summary live here so all classes report into the same
 * total.
 */
public class TestSupport {

    // The line of equals signs used around the test summary.
    private static final String SEPARATOR_LINE =
        "==============================================================";

    // The number of assertions that held during this run.
    private static int testsPassed;

    // The number of assertions that did not hold during this run.
    private static int testsFailed;

    // Records one assertion and prints it.
    public static void check(String description, boolean condition) {
        if (condition) {
            testsPassed++;
            System.out.println("      [PASS] " + description);
        } else {
            testsFailed++;
            System.out.println("      [FAIL] " + description);
        }
    }

    // Prints how many assertions held at the end of the run.
    public static void printSummary() {
        System.out.println("\n" + SEPARATOR_LINE);
        System.out.println(" Test summary: " + testsPassed + " passed, "
            + testsFailed + " failed.");
        System.out.println(SEPARATOR_LINE);
    }
}

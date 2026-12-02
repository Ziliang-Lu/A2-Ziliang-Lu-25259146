/*
 * Part 2: a show in the park, such as a live performance.
 *
 * A show keeps the shared attraction machinery from Attraction and supplies
 * its own rule for running a cycle: it needs an operator, but it goes ahead
 * even when nobody is waiting, because a performance to an empty house still
 * counts as a cycle.
 *
 * A show is not Inspectable: performers on a stage are not a machine, so the
 * inspection contract is deliberately not implemented here.
 */
public class Show extends Attraction {

    // Creates a show with no operator and an empty waiting line.
    public Show(String identifier, String name, int capacityPerCycle) {
        super(identifier, name, capacityPerCycle);
    }

    // A show needs an operator and runs whether or not anyone is waiting.
    @Override
    public boolean canRunCycle() {
        return hasOperator();
    }

    // A show only ever refuses when it has no operator.
    @Override
    public String getRefusalReason() {
        if (!hasOperator()) {
            return "no operator";
        }
        return "ready to run";
    }

    // Returns the kind of attraction this object is.
    @Override
    public String getType() {
        return "Show";
    }

    // Returns all of the show's details on one line.
    @Override
    public String toString() {
        return buildSharedDescription();
    }

    // Tests the show rule: no operator refuses, an empty house still runs.
    public static void test() {
        Staff operator =
            new Staff("2301", "Leo Grant", 35, "Show Operator", 28.5);
        Show show = new Show("5502", "Cycle Test Show", 3);

        show.runCycle();
        TestSupport.check("a show without an operator does not run",
            show.getCyclesRun() == 0);
        show.assignOperator(operator);
        show.runCycle();
        TestSupport.check("a show runs to an empty house",
            show.getCyclesRun() == 1);
        TestSupport.check("an empty show records no visitor",
            show.getServedVisitorCount() == 0);

        show.addVisitorToWaitingLine(new Visitor("1701", "Amy Chen", 24));
        show.addVisitorToWaitingLine(new Visitor("1702", "Ben Carter", 24));
        show.addVisitorToWaitingLine(new Visitor("1703", "Chloe Reed", 19));
        show.runCycle();
        TestSupport.check("a show serves its capacity",
            show.getServedVisitorCount() == 3);
    }
}


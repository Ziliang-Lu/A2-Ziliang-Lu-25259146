import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/*
 * Part 2: the shared state and behaviour of every attraction in the park.
 *
 * A ride and a show have the same core: an identifier, a name, a waiting
 * line, a member of staff who operates it, a batch size and a count of the
 * cycles run today. All of that is written here once, and the two subclasses
 * add only what makes them different.
 *
 * The class is abstract because the park never holds a "generic attraction":
 * every object must be a Ride or a Show, which also forces each subclass to
 * answer canRunCycle() and getType() in its own way.
 */
public abstract class Attraction {

    // The identifier used to look this attraction up in the park.
    private final String identifier;

    // The name visitors see on the sign.
    private String name;

    // How many visitors one cycle can serve.
    private int capacityPerCycle;

    // The visitors waiting for this attraction, in the order they arrived.
    private final Queue<Visitor> waitingLine;

    // The visitors this attraction has served, in service order; duplicates allowed.
    private final ArrayList<Visitor> visitHistory;

    // The member of staff who operates this attraction, or null when nobody does.
    private Staff operator;

    // How many cycles this attraction has run today.
    private int cyclesRun;

    // Creates an attraction with an empty waiting line and no operator.
    // Throws IllegalArgumentException when a value cannot be used.
    protected Attraction(String identifier, String name, int capacityPerCycle) {
        this.identifier = requireText(identifier, "identifier");
        this.name = requireText(name, "name");
        this.capacityPerCycle = requireCapacity(capacityPerCycle);
        this.waitingLine = new LinkedList<Visitor>();
        this.visitHistory = new ArrayList<Visitor>();
        this.operator = null;
        this.cyclesRun = 0;
    }

    // Trims a piece of text and rejects an empty one.
    private static String requireText(String text, String fieldName) {
        if (text == null || text.trim().length() == 0) {
            throw new IllegalArgumentException(
                "The " + fieldName + " must not be empty.");
        }
        return text.trim();
    }

    // Checks that one cycle can serve at least one visitor.
    private static int requireCapacity(int capacityPerCycle) {
        if (capacityPerCycle < 1) {
            throw new IllegalArgumentException(
                "A capacity must be at least one, but was: " + capacityPerCycle);
        }
        return capacityPerCycle;
    }

    // Returns the identifier of this attraction.
    public String getIdentifier() {
        return identifier;
    }

    // Returns the name of this attraction.
    public String getName() {
        return name;
    }

    // Returns the member of staff who operates this attraction, or null.
    public Staff getOperator() {
        return operator;
    }

    // Returns how many visitors one cycle can serve.
    public int getCapacityPerCycle() {
        return capacityPerCycle;
    }

    // Changes the name shown on the sign.
    public void changeName(String name) {
        this.name = requireText(name, "name");
        System.out.println("  Attraction renamed to " + this.name + ".");
    }

    // Changes how many visitors one cycle can serve.
    public void changeCapacity(int capacityPerCycle) {
        this.capacityPerCycle = requireCapacity(capacityPerCycle);
        System.out.println("  " + name + " now serves up to "
            + this.capacityPerCycle + " visitor(s) per cycle.");
    }

    // Returns how many cycles this attraction has run today.
    public int getCyclesRun() {
        return cyclesRun;
    }

    // Tells whether a member of staff is currently operating this attraction.
    public boolean hasOperator() {
        return operator != null;
    }

    // Assigns a member of staff to operate this attraction.
    // Throws IllegalArgumentException when the operator is null.
    public void assignOperator(Staff operator) {
        if (operator == null) {
            throw new IllegalArgumentException("An operator must not be null.");
        }
        this.operator = operator;
        System.out.println("  " + operator.getName() + " now operates " + name + ".");
    }

    // Removes the current operator and says so on the console.
    public void removeOperator() {
        if (operator == null) {
            System.out.println("  " + name + " has no operator to remove.");
            return;
        }
        System.out.println("  " + operator.getName()
            + " no longer operates " + name + ".");
        this.operator = null;
    }

    // Adds a visitor to the end of the waiting line.
    // Throws IllegalArgumentException when the visitor is null.
    public void addVisitorToWaitingLine(Visitor visitor) {
        if (visitor == null) {
            throw new IllegalArgumentException("A visitor must not be null.");
        }
        waitingLine.add(visitor);
        System.out.println("  " + visitor.getName() + " joined the line for " + name
            + " at position " + waitingLine.size() + ".");
    }

    // Removes and returns the visitor at the front of the line.
    // Returns null and prints a message when the line is empty.
    public Visitor removeNextVisitorFromWaitingLine() {
        Visitor nextVisitor = waitingLine.poll();
        if (nextVisitor == null) {
            System.out.println("  The line for " + name + " is empty.");
            return null;
        }
        System.out.println("  " + nextVisitor.getName() + " is next for " + name + ".");
        return nextVisitor;
    }

    // Removes a waiting visitor by identifier; the history is not touched.
    // Returns true when the visitor was in the line.
    public boolean removeVisitorFromWaitingLine(String visitorIdentifier) {
        if (visitorIdentifier == null) {
            return false;
        }
        Iterator<Visitor> iterator = waitingLine.iterator();
        while (iterator.hasNext()) {
            Visitor visitor = iterator.next();
            if (visitor.getIdentifier().equals(visitorIdentifier)) {
                iterator.remove();
                System.out.println("  " + visitor.getName()
                    + " left the line for " + name + ".");
                return true;
            }
        }
        System.out.println("  No waiting visitor " + visitorIdentifier
            + " for " + name + ".");
        return false;
    }

    // Prints every waiting visitor in the order they joined.
    public void displayWaitingLine() {        System.out.println("  Waiting line for " + name + " ("
            + waitingLine.size() + " visitor(s)):");
        int position = 1;
        for (Visitor visitor : waitingLine) {
            System.out.println("    " + position + ". " + visitor);
            position++;
        }
    }

    // Returns how many visitors are waiting.
    public int getWaitingVisitorCount() {
        return waitingLine.size();
    }

    // Returns a copy of the waiting visitors, in the order they arrived.
    public ArrayList<Visitor> getWaitingVisitors() {
        return new ArrayList<Visitor>(waitingLine);
    }

    // Tells whether at least one visitor is waiting.
    public boolean hasWaitingVisitors() {
        return !waitingLine.isEmpty();
    }

    // Records a visitor this attraction has served.
    // The same visitor may be recorded again on a later visit.
    public void recordServedVisitor(Visitor visitor) {
        if (visitor == null) {
            throw new IllegalArgumentException("A served visitor must not be null.");
        }
        visitHistory.add(visitor);
        System.out.println("  " + visitor.getName() + " was recorded in the history of "
            + name + ".");
    }

    // Tells whether a visitor already appears in the visit history.
    public boolean hasServedVisitor(Visitor visitor) {
        return visitHistory.contains(visitor);
    }

    // Returns how many visits have been recorded; duplicates count.
    public int getServedVisitorCount() {
        return visitHistory.size();
    }

    // Returns a copy of the history in the order the visits happened.
    public ArrayList<Visitor> getVisitHistory() {
        return new ArrayList<Visitor>(visitHistory);
    }

    // Prints the history in the order the visits happened.
    public void displayVisitHistory() {
        printHistory("in service order", visitHistory);
    }

    // Prints the history ordered by age, using the natural order of Visitor.
    public void displayVisitHistoryByAge() {
        ArrayList<Visitor> ordered = new ArrayList<Visitor>(visitHistory);
        Collections.sort(ordered);
        printHistory("by age", ordered);
    }

    // Prints the history ordered by name, then by height, so the order does
    // not depend on age. The Comparator is an anonymous class because it is
    // used in this one place only.
    public void displayVisitHistoryByName() {
        ArrayList<Visitor> ordered = new ArrayList<Visitor>(visitHistory);
        Collections.sort(ordered, new Comparator<Visitor>() {
            @Override
            public int compare(Visitor first, Visitor second) {
                int byName = first.getName().compareTo(second.getName());
                if (byName != 0) {
                    return byName;
                }
                if (first.getHeightCentimetres() < second.getHeightCentimetres()) {
                    return -1;
                }
                if (first.getHeightCentimetres() > second.getHeightCentimetres()) {
                    return 1;
                }
                return 0;
            }
        });
        printHistory("by name and height", ordered);
    }

    // Prints one ordered view of the history.
    private void printHistory(String order, ArrayList<Visitor> visitors) {
        System.out.println("  Visit history of " + name + " (" + order + ", "
            + visitors.size() + " visit(s)):");
        int position = 1;
        for (Visitor visitor : visitors) {
            System.out.println("    " + position + ". " + visitor);
            position++;
        }
    }

    // Runs one cycle using the shared machinery: checks the rule, takes up to
    // capacityPerCycle visitors from the front of the line, records them in
    // the history and counts the cycle. Subclasses only supply the rule.
    public void runCycle() {
        if (!canRunCycle()) {
            System.out.println("  " + name + " did not run: "
                + getRefusalReason() + ".");
            return;
        }
        int servedVisitors = 0;
        while (servedVisitors < capacityPerCycle && hasWaitingVisitors()) {
            Visitor nextVisitor = removeNextVisitorFromWaitingLine();
            recordServedVisitor(nextVisitor);
            servedVisitors++;
        }
        cyclesRun++;
        if (servedVisitors == 0) {
            System.out.println("  " + name + " completed cycle " + cyclesRun
                + " to an empty house.");
        } else {
            String visitorWord = "visitors";
            if (servedVisitors == 1) {
                visitorWord = "visitor";
            }
            System.out.println("  " + name + " completed cycle " + cyclesRun
                + " with " + servedVisitors + " " + visitorWord + ".");
        }
    }

    // Answers whether this attraction may run a cycle right now.
    // Each subclass supplies its own rule.
    public abstract boolean canRunCycle();

    // Explains why this attraction cannot run a cycle right now.
    public abstract String getRefusalReason();

    // Returns the kind of attraction this object is: "Ride" or "Show".
    public abstract String getType();

    // Builds the description that every attraction shares.
    protected String buildSharedDescription() {
        String operatorName = "none";
        if (operator != null) {
            operatorName = operator.getName();
        }
        return "Identifier " + identifier + " | " + name + " | " + getType()
            + " | capacity " + capacityPerCycle + " | operator " + operatorName
            + " | cycles " + cyclesRun;
    }

    // Tests the waiting line and the visit history, including the two orders.
    public static void test() {
        Staff operator =
            new Staff("3201", "Nina Brooks", 27, "Ride Operator", 30.0);
        Ride ride = new Ride("5201", "Test Ghost Train", 2);
        ride.assignOperator(operator);

        Visitor first = new Visitor("1201", "Amy Chen", 24);
        Visitor second = new Visitor("1202", "Ben Carter", 24);
        Visitor third = new Visitor("1203", "Chloe Reed", 19);

        TestSupport.check("a new attraction has an empty line",
            ride.getWaitingVisitorCount() == 0);
        ride.addVisitorToWaitingLine(first);
        ride.addVisitorToWaitingLine(second);
        ride.addVisitorToWaitingLine(third);
        TestSupport.check("three visitors are waiting",
            ride.getWaitingVisitorCount() == 3);

        Visitor served = ride.removeNextVisitorFromWaitingLine();
        TestSupport.check("the first visitor is served first",
            first.equals(served));
        TestSupport.check("the line shrinks to two",
            ride.getWaitingVisitorCount() == 2);
        served = ride.removeNextVisitorFromWaitingLine();
        TestSupport.check("the second visitor is served next",
            second.equals(served));
        served = ride.removeNextVisitorFromWaitingLine();
        TestSupport.check("the third visitor is served last",
            third.equals(served));
        TestSupport.check("the line is empty again",
            ride.getWaitingVisitorCount() == 0);
        served = ride.removeNextVisitorFromWaitingLine();
        TestSupport.check("an empty line returns null", served == null);

        ride.addVisitorToWaitingLine(first);
        for (int number = 0; number < 20; number++) {
            ride.addVisitorToWaitingLine(
                new Visitor("1300" + number, "Guest " + number, 20));
        }
        TestSupport.check("the line holds twenty-one visitors",
            ride.getWaitingVisitorCount() == 21);
        boolean queueRejected = false;
        try {
            ride.addVisitorToWaitingLine(null);
        } catch (IllegalArgumentException exception) {
            queueRejected = true;
        }
        TestSupport.check("a null visitor is rejected", queueRejected);

        Ride historyRide = new Ride("5401", "History Test Ride", 2);
        Visitor amyTall = new Visitor("1601", "Amy Chen", 24, "Day Pass", 170);
        Visitor amyShort = new Visitor("1602", "Amy Chen", 24, "Day Pass", 150);
        Visitor ben = new Visitor("1603", "Ben Carter", 19, "Annual Pass", 181);
        TestSupport.check("a new attraction has an empty history",
            historyRide.getServedVisitorCount() == 0);
        TestSupport.check("an unknown visitor is not in the history",
            !historyRide.hasServedVisitor(amyTall));

        historyRide.recordServedVisitor(amyTall);
        historyRide.recordServedVisitor(ben);
        historyRide.recordServedVisitor(amyShort);
        TestSupport.check("three visits are recorded",
            historyRide.getServedVisitorCount() == 3);
        TestSupport.check("a visitor may appear more than once",
            historyRide.hasServedVisitor(amyTall)
            && historyRide.hasServedVisitor(ben));

        ArrayList<Visitor> history = historyRide.getVisitHistory();
        TestSupport.check("the history keeps service order",
            history.get(0).equals(amyTall) && history.get(1).equals(ben)
            && history.get(2).equals(amyShort));

        ArrayList<Visitor> byAge = new ArrayList<Visitor>(history);
        Collections.sort(byAge);
        TestSupport.check("age order starts with the youngest",
            byAge.get(0).getAge() == 19);
        TestSupport.check("age order ends with the oldest",
            byAge.get(2).getAge() == 24);

        ArrayList<Visitor> byName = new ArrayList<Visitor>(history);
        Collections.sort(byName, new Comparator<Visitor>() {
            @Override
            public int compare(Visitor firstVisitor, Visitor secondVisitor) {
                int nameComparison = firstVisitor.getName()
                    .compareTo(secondVisitor.getName());
                if (nameComparison != 0) {
                    return nameComparison;
                }
                return firstVisitor.getHeightCentimetres()
                    - secondVisitor.getHeightCentimetres();
            }
        });
        TestSupport.check("name order starts with Amy Chen",
            "Amy Chen".equals(byName.get(0).getName()));
        TestSupport.check("the same name is decided by height",
            byName.get(0).getHeightCentimetres() == 150);
        TestSupport.check("name order ends with Ben Carter",
            "Ben Carter".equals(byName.get(2).getName()));
        TestSupport.check("the original history is unchanged",
            history.get(0).equals(amyTall));

        ride.changeName("Renamed Ghost Train");
        TestSupport.check("the name can be changed",
            "Renamed Ghost Train".equals(ride.getName()));
        ride.changeCapacity(3);
        TestSupport.check("the capacity can be changed",
            ride.getCapacityPerCycle() == 3);
        TestSupport.check("a waiting visitor can be removed",
            ride.removeVisitorFromWaitingLine("1201"));
        TestSupport.check("an unknown waiting visitor is reported",
            !ride.removeVisitorFromWaitingLine("9999"));
    }
}


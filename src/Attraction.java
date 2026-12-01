import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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
    private final String name;

    // How many visitors one cycle can serve.
    private final int capacityPerCycle;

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

    // Prints every waiting visitor in the order they joined.
    public void displayWaitingLine() {
        System.out.println("  Waiting line for " + name + " ("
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
}

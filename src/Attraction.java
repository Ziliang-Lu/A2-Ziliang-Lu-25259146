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

    // Tells whether at least one visitor is waiting.
    public boolean hasWaitingVisitors() {
        return !waitingLine.isEmpty();
    }

    // Answers whether this attraction may run a cycle right now.
    // Each subclass supplies its own rule.
    public abstract boolean canRunCycle();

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

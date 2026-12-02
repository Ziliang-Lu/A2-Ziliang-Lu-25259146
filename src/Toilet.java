/*
 * Part 2: a toilet in the park.
 *
 * A toilet is NOT an attraction: it has no waiting line, serves no visitors
 * and is not a Ride or a Show. It exists here because it must be inspected,
 * and inspection is a capability rather than a kind of attraction. That is why
 * Toilet implements Inspectable but does not extend Attraction.
 *
 * Like a ride, a toilet holds its inspection state in an InspectionRecord, so
 * the two classes share the same behaviour without sharing a parent.
 */
public class Toilet implements Inspectable {

    // The identifier used to refer to this toilet.
    private final String identifier;

    // The name shown to visitors and staff, for example "Toilet near the gate".
    private final String name;

    // The inspection state of this toilet.
    private final InspectionRecord inspectionRecord;

    // Creates a toilet that has not been inspected yet.
    // Throws IllegalArgumentException when the identifier or name is empty.
    public Toilet(String identifier, String name) {
        this.identifier = requireText(identifier, "identifier");
        this.name = requireText(name, "name");
        this.inspectionRecord = new InspectionRecord();
    }

    // Trims a piece of text and rejects an empty one.
    private static String requireText(String text, String fieldName) {
        if (text == null || text.trim().length() == 0) {
            throw new IllegalArgumentException(
                "The " + fieldName + " must not be empty.");
        }
        return text.trim();
    }

    // Returns the identifier of this toilet.
    public String getIdentifier() {
        return identifier;
    }

    // Returns the name of this toilet.
    @Override
    public String getName() {
        return name;
    }

    // Closes the toilet for an inspection and remembers the inspector.
    @Override
    public void startInspection(Staff inspector) {
        inspectionRecord.start(inspector);
    }

    // Records the result and opens the toilet again.
    @Override
    public void finishInspection(String result) {
        inspectionRecord.finish(result);
    }

    // Tells whether the toilet can currently be used.
    @Override
    public boolean isOpen() {
        return !inspectionRecord.isClosed();
    }

    // Returns a short description of the inspection state.
    @Override
    public String getInspectionStatus() {
        return inspectionRecord.getStatus();
    }

    // Returns the result of the last inspection.
    @Override
    public String getInspectionResult() {
        return inspectionRecord.getResult();
    }

    // Returns all of the toilet's details on one line.
    @Override
    public String toString() {
        return "Identifier " + identifier + " | " + name + " | Toilet | "
            + getInspectionStatus();
    }

    // Tests the inspection contract shared with Ride.
    public static void test() {
        Staff inspector =
            new Staff("2401", "Owen Blake", 41, "Safety Inspector", 38.5);
        Toilet toilet = new Toilet("6101", "Test Toilet");

        toilet.startInspection(inspector);
        TestSupport.check("the toilet is closed during inspection",
            !toilet.isOpen());
        toilet.finishInspection("Clean.");
        TestSupport.check("the toilet opens after inspection", toilet.isOpen());
        TestSupport.check("the toilet records its result",
            "Clean.".equals(toilet.getInspectionResult()));
    }
}



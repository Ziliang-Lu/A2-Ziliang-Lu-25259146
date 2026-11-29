/*
 * Part 2: a ride in the park, such as a roller coaster.
 *
 * A ride keeps the shared attraction machinery from Attraction and adds the
 * inspection behaviour it needs as a machine. The inspection state itself is
 * kept in an InspectionRecord, so the fields are not copied from Toilet.
 *
 * A ride runs a cycle only when all three conditions hold: it has an operator,
 * at least one visitor is waiting, and it is not closed for an inspection.
 */
public class Ride extends Attraction implements Inspectable {

    // The inspection state of this ride.
    private final InspectionRecord inspectionRecord;

    // Creates a ride with no operator and an empty waiting line.
    public Ride(String identifier, String name, int capacityPerCycle) {
        super(identifier, name, capacityPerCycle);
        this.inspectionRecord = new InspectionRecord();
    }

    // A ride needs an operator, a waiting visitor and an open attraction.
    @Override
    public boolean canRunCycle() {
        return hasOperator() && hasWaitingVisitors() && isOpen();
    }

    // Explains which of the three conditions is missing.
    @Override
    public String getRefusalReason() {
        if (!hasOperator()) {
            return "no operator";
        }
        if (!isOpen()) {
            return "closed for inspection";
        }
        if (!hasWaitingVisitors()) {
            return "no visitors waiting";
        }
        return "ready to run";
    }

    // Returns the kind of attraction this object is.
    @Override
    public String getType() {
        return "Ride";
    }

    // Closes the ride for an inspection and remembers the inspector.
    @Override
    public void startInspection(Staff inspector) {
        inspectionRecord.start(inspector);
    }

    // Records the result and opens the ride again.
    @Override
    public void finishInspection(String result) {
        inspectionRecord.finish(result);
    }

    // Tells whether the ride can currently be used.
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

    // Returns all of the ride's details on one line.
    @Override
    public String toString() {
        return buildSharedDescription() + " | " + getInspectionStatus();
    }
}

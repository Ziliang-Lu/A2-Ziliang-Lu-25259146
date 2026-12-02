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

    // Tests the operator link, the three refusal reasons, capacity and the
    // inspection state.
    public static void test() {
        Staff operator =
            new Staff("2201", "Mia Turner", 29, "Ride Operator", 30.0);
        Staff inspector =
            new Staff("2202", "Owen Blake", 41, "Safety Inspector", 38.5);
        Ride ride = new Ride("5101", "Test Coaster", 2);

        TestSupport.check("a new ride has no operator", !ride.hasOperator());
        ride.assignOperator(operator);
        TestSupport.check("the operator is remembered", ride.hasOperator());
        TestSupport.check("the operator can be read back",
            operator.equals(ride.getOperator()));
        ride.removeOperator();
        TestSupport.check("the operator can be removed", !ride.hasOperator());

        ride.addVisitorToWaitingLine(new Visitor("1701", "Amy Chen", 24));
        ride.runCycle();
        TestSupport.check("a ride without an operator does not run",
            ride.getCyclesRun() == 0);
        TestSupport.check("the visitor is still waiting",
            ride.getWaitingVisitorCount() == 1);

        ride.assignOperator(operator);
        ride.removeNextVisitorFromWaitingLine();
        ride.runCycle();
        TestSupport.check("a ride with an empty line does not run",
            ride.getCyclesRun() == 0);

        Visitor amy = new Visitor("1701", "Amy Chen", 24);
        Visitor ben = new Visitor("1702", "Ben Carter", 24);
        Visitor chloe = new Visitor("1703", "Chloe Reed", 19);
        ride.addVisitorToWaitingLine(amy);
        ride.addVisitorToWaitingLine(ben);
        ride.addVisitorToWaitingLine(chloe);
        ride.runCycle();
        TestSupport.check("one cycle serves the capacity",
            ride.getServedVisitorCount() == 2);
        TestSupport.check("the third visitor is still waiting",
            ride.getWaitingVisitorCount() == 1);
        TestSupport.check("the first cycle is counted", ride.getCyclesRun() == 1);
        ride.runCycle();
        TestSupport.check("the second cycle serves the last visitor",
            ride.getServedVisitorCount() == 3);
        TestSupport.check("the line is empty", ride.getWaitingVisitorCount() == 0);
        TestSupport.check("two cycles are counted", ride.getCyclesRun() == 2);
        ride.runCycle();
        TestSupport.check("an empty ride does not run again",
            ride.getCyclesRun() == 2);

        ride.addVisitorToWaitingLine(amy);
        ride.startInspection(inspector);
        ride.runCycle();
        TestSupport.check("a closed ride does not run", ride.getCyclesRun() == 2);
        TestSupport.check("the ride is closed during inspection", !ride.isOpen());
        TestSupport.check("the status names the inspector",
            ride.getInspectionStatus().contains("Owen Blake"));
        ride.finishInspection("Reopened.");
        TestSupport.check("the ride opens after inspection", ride.isOpen());
        TestSupport.check("the result is recorded",
            "Reopened.".equals(ride.getInspectionResult()));
    }
}

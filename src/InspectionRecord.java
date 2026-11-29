/*
 * Part 2: the inspection state shared by a ride and a toilet.
 *
 * Ride and Toilet do not share a parent class, so the fields and the small
 * amount of logic behind an inspection live here and both classes hold one
 * InspectionRecord. This is composition: each inspectable object has-a
 * record, and neither class copies the same fields twice.
 *
 * While an inspection is running the record is closed, which makes isOpen()
 * false for the object that owns it. Finishing the inspection stores the
 * result and opens the record again.
 */
public class InspectionRecord {

    // True while an inspection is running.
    private boolean closed;

    // The member of staff who started the current inspection, or null.
    private Staff inspector;

    // The result of the last inspection.
    private String result;

    // Creates a record for an object that has not been inspected yet.
    public InspectionRecord() {
        this.closed = false;
        this.inspector = null;
        this.result = "not inspected yet";
    }

    // Closes the record and remembers who is inspecting the object.
    // Throws IllegalArgumentException when no inspector is supplied.
    public void start(Staff inspector) {
        if (inspector == null) {
            throw new IllegalArgumentException("An inspector must not be null.");
        }
        this.inspector = inspector;
        this.closed = true;
        this.result = "inspection in progress";
    }

    // Stores the result and opens the record again.
    // Throws IllegalArgumentException when the result is null or blank.
    public void finish(String result) {
        this.result = requireResult(result);
        this.closed = false;
    }

    // Tells whether an inspection is currently running.
    public boolean isClosed() {
        return closed;
    }

    // Returns the result of the last inspection.
    public String getResult() {
        return result;
    }

    // Returns a short description of the current state.
    public String getStatus() {
        if (closed) {
            return "closed for inspection by " + inspector.getName();
        }
        return "open";
    }

    // Trims the result and rejects an empty one.
    private static String requireResult(String result) {
        if (result == null || result.trim().length() == 0) {
            throw new IllegalArgumentException(
                "An inspection result must not be empty.");
        }
        return result.trim();
    }
}

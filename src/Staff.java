/*
 * Part 1: a member of the park's staff.
 *
 * On top of the shared details every person has, a staff member records the
 * position they work in (for example "Ride Operator") and the hourly rate
 * they are paid. Both values are checked before they are stored.
 *
 * Two constructors are offered: the short one supplies a sensible default
 * position and hourly rate, and the long one takes the real values. The short
 * constructor delegates to the long one with this(...), so the checking code
 * exists once.
 */
public class Staff extends Person {

    // The position used when the caller does not supply one.
    public static final String DEFAULT_POSITION = "Attendant";

    // The hourly rate used when the caller does not supply one.
    public static final double DEFAULT_HOURLY_RATE = 25.0;

    // The position this staff member works in: trimmed, never empty.
    private final String position;

    // The hourly rate this staff member is paid: zero or more.
    private final double hourlyRate;

    // Creates a staff member with the default position and hourly rate.
    public Staff(String identifier, String name, int age) {
        this(identifier, name, age, "Not specified",
            DEFAULT_POSITION, DEFAULT_HOURLY_RATE);
    }

    // Creates a staff member with a recorded gender and the default position.
    public Staff(String identifier, String name, int age, String gender) {
        this(identifier, name, age, gender,
            DEFAULT_POSITION, DEFAULT_HOURLY_RATE);
    }

    // Creates a staff member with the given position and hourly rate.
    // Throws InvalidPersonException when the position is blank or the hourly
    // rate is negative.
    public Staff(String identifier, String name, int age, String position,
                 double hourlyRate) {
        this(identifier, name, age, "Not specified", position, hourlyRate);
    }

    // Creates a staff member with all of the details.
    // Throws InvalidPersonException when a value cannot be used.
    public Staff(String identifier, String name, int age, String gender,
                 String position, double hourlyRate) {
        super(identifier, name, age, gender);
        this.position = requirePosition(position);
        this.hourlyRate = requireRate(hourlyRate);
    }

    // Trims the position and rejects an empty one.
    // Throws InvalidPersonException when the position is null or blank.
    private static String requirePosition(String position) {
        if (position == null || position.trim().length() == 0) {
            throw new InvalidPersonException("position",
                "A position must not be empty.");
        }
        return position.trim();
    }

    // Checks that the hourly rate is not negative.
    // Throws InvalidPersonException when the rate is negative.
    private static double requireRate(double hourlyRate) {
        if (hourlyRate < 0) {
            throw new InvalidPersonException("hourlyRate",
                "An hourly rate cannot be negative, but was: " + hourlyRate);
        }
        return hourlyRate;
    }

    // Returns the position this staff member works in.
    public String getPosition() {
        return position;
    }

    // Returns the hourly rate this staff member is paid.
    public double getHourlyRate() {
        return hourlyRate;
    }

    // Inspects any inspectable object: closes it, records the result and
    // opens it again. The object stays closed for the whole inspection, so it
    // cannot serve visitors while the check is running.
    // Throws IllegalArgumentException when the target is null or the result
    // is null or blank.
    public void performInspection(Inspectable target, String result) {
        if (target == null) {
            throw new IllegalArgumentException(
                "An inspectable target must not be null.");
        }
        if (result == null || result.trim().length() == 0) {
            throw new IllegalArgumentException(
                "An inspection result must not be empty.");
        }
        target.startInspection(this);
        System.out.println("  " + getName() + " started inspecting "
            + target.getName() + " (" + target.getInspectionStatus() + ").");
        target.finishInspection(result);
        System.out.println("  " + getName() + " finished inspecting "
            + target.getName() + ": " + target.getInspectionResult()
            + " (" + target.getInspectionStatus() + ").");
    }

    // Returns the kind of person this object is.
    @Override
    public String getRole() {
        return "Staff";
    }

    // Returns all of the staff member's details on one line.
    @Override
    public String toString() {
        return buildSharedDetails() + " | Staff | " + position
               + " | $" + String.format("%.2f", hourlyRate) + "/hour";
    }

    // Tests the constructor defaults, the rejected values, equality and the
    // inspection method that lives in Staff.
    public static void test() {
        Staff defaultStaff = new Staff("2010", "Default Position", 30);
        TestSupport.check("position defaults to \"" + DEFAULT_POSITION + "\"",
            DEFAULT_POSITION.equals(defaultStaff.getPosition()));
        TestSupport.check("rate defaults to " + DEFAULT_HOURLY_RATE,
            defaultStaff.getHourlyRate() == DEFAULT_HOURLY_RATE);
        TestSupport.check("toString() shows the position",
            defaultStaff.toString().contains(DEFAULT_POSITION));

        String rateFieldName = null;
        try {
            new Staff("2011", "Bad Rate", 30, "Operator", -1.0);
        } catch (InvalidPersonException exception) {
            rateFieldName = exception.getFieldName();
        }
        TestSupport.check("rate -1.0 is rejected with field \"hourlyRate\"",
            "hourlyRate".equals(rateFieldName));

        String positionFieldName = null;
        try {
            new Staff("2012", "No Position", 30, "  ", 20.0);
        } catch (InvalidPersonException exception) {
            positionFieldName = exception.getFieldName();
        }
        TestSupport.check("a blank position is rejected with field \"position\"",
            "position".equals(positionFieldName));

        Staff firstStaff =
            new Staff("2013", "Dana Whitfield", 34, "Ride Operator", 31.5);
        Staff secondStaff =
            new Staff("2013", "Dana Whitfield", 34, "Ride Operator", 32.0);
        TestSupport.check("the same identifier gives equals()",
            firstStaff.equals(secondStaff));
        TestSupport.check("the same identifier gives the same hashCode()",
            firstStaff.hashCode() == secondStaff.hashCode());
        Person otherKind = new Visitor("2013", "Different Kind", 33);
        TestSupport.check("a Staff is not equal to a Visitor with the same identifier",
            !firstStaff.equals(otherKind));

        Staff inspector =
            new Staff("2014", "Owen Blake", 41, "Safety Inspector", 38.5);
        Ride ride = new Ride("5101", "Test Coaster", 2);
        ride.startInspection(inspector);
        TestSupport.check("an inspected ride is closed", !ride.isOpen());
        TestSupport.check("the status names the inspector",
            ride.getInspectionStatus().contains("Owen Blake"));
        ride.finishInspection("Brakes passed.");
        TestSupport.check("the inspected ride opens again", ride.isOpen());
        TestSupport.check("the inspection result is recorded",
            "Brakes passed.".equals(ride.getInspectionResult()));

        boolean rejected = false;
        try {
            ride.startInspection(inspector);
            ride.finishInspection("   ");
        } catch (IllegalArgumentException exception) {
            rejected = true;
        }
        TestSupport.check("a blank inspection result is rejected", rejected);
        ride.finishInspection("Re-checked.");
        TestSupport.check("the ride opens after a valid retry", ride.isOpen());
    }
}

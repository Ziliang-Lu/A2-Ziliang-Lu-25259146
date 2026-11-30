/*
 * Part 1: a visitor to the park.
 *
 * On top of the shared details every person has, a visitor records the ticket
 * they hold and their height in centimetres, because some rides have a
 * minimum height. Two constructors are offered: the short one supplies a
 * default ticket and height, the long one takes the real values.
 *
 * The class implements Comparable<Visitor> so a list of visitors can be
 * ordered by age with Collections.sort(). Ties are broken by identifier,
 * which keeps the order stable when two visitors are the same age.
 */
public class Visitor extends Person implements Comparable<Visitor> {

    // The ticket used when the caller does not supply one.
    public static final String DEFAULT_TICKET_TYPE = "Day Pass";

    // The height used when the caller does not supply one, in centimetres.
    public static final int DEFAULT_HEIGHT_CENTIMETRES = 140;

    // The ticket this visitor holds: trimmed, never empty.
    private final String ticketType;

    // The height of this visitor in centimetres: between 30 and 250.
    private final int heightCentimetres;

    // Creates a visitor with the default ticket and height.
    public Visitor(String identifier, String name, int age) {
        this(identifier, name, age, DEFAULT_TICKET_TYPE,
             DEFAULT_HEIGHT_CENTIMETRES);
    }

    // Creates a visitor with the given ticket and height.
    // Throws InvalidPersonException when the ticket is blank or the height is
    // outside the range the park accepts.
    public Visitor(String identifier, String name, int age, String ticketType,
                   int heightCentimetres) {
        super(identifier, name, age);
        this.ticketType = requireTicketType(ticketType);
        this.heightCentimetres = requireHeight(heightCentimetres);
    }

    // Trims the ticket type and rejects an empty one.
    // Throws InvalidPersonException when the ticket type is null or blank.
    private static String requireTicketType(String ticketType) {
        if (ticketType == null || ticketType.trim().length() == 0) {
            throw new InvalidPersonException("ticketType",
                "A ticket type must not be empty.");
        }
        return ticketType.trim();
    }

    // Checks that the height is a believable value.
    // Throws InvalidPersonException when the height is outside 30 to 250.
    private static int requireHeight(int heightCentimetres) {
        if (heightCentimetres < 30 || heightCentimetres > 250) {
            throw new InvalidPersonException("heightCentimetres",
                "A height must be between 30 and 250 centimetres, but was: "
                + heightCentimetres);
        }
        return heightCentimetres;
    }

    // Returns the ticket this visitor holds.
    public String getTicketType() {
        return ticketType;
    }

    // Returns the height of this visitor.
    public int getHeightCentimetres() {
        return heightCentimetres;
    }

    // Returns the kind of person this object is.
    @Override
    public String getRole() {
        return "Visitor";
    }

    // Orders two visitors by age, then by identifier when the ages are equal.
    // Returns a negative number when this visitor is younger, zero when both
    // the age and the identifier match, and a positive number otherwise.
    @Override
    public int compareTo(Visitor other) {
        if (getAge() < other.getAge()) {
            return -1;
        }
        if (getAge() > other.getAge()) {
            return 1;
        }
        return getIdentifier().compareTo(other.getIdentifier());
    }

    // Returns all of the visitor's details on one line.
    @Override
    public String toString() {
        return buildSharedDetails() + " | Visitor | " + ticketType
               + " | " + heightCentimetres + " cm";
    }
}

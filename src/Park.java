import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;

/*
 * Part 6: the whole park, holding every attraction at once.
 *
 * The park stores its attractions in a HashMap keyed by identifier, so any
 * attraction can be found with one get() instead of a loop. It also reports
 * two different totals: seats served (every visit counts) and distinct
 * visitors (a visitor who came several times counts once).
 *
 * The distinct count is built from a HashSet<Visitor>. That only works because
 * Visitor overrides equals() and hashCode() by identifier, so two objects for
 * the same person are treated as one element.
 */
public class Park {

    // The name of this park.
    private final String name;

    // Attractions keyed by identifier, so one get() finds any of them.
    private final HashMap<String, Attraction> attractions;

    // Creates an empty park.
    // Throws IllegalArgumentException when the name is empty.
    public Park(String name) {
        this.name = requireText(name, "name");
        this.attractions = new HashMap<String, Attraction>();
    }

    // Trims a piece of text and rejects an empty one.
    private static String requireText(String text, String fieldName) {
        if (text == null || text.trim().length() == 0) {
            throw new IllegalArgumentException(
                "The " + fieldName + " must not be empty.");
        }
        return text.trim();
    }

    // Returns the name of this park.
    public String getName() {
        return name;
    }

    // Registers an attraction under its identifier.
    // Throws IllegalArgumentException when the attraction is null or its
    // identifier is already registered.
    public void registerAttraction(Attraction attraction) {
        if (attraction == null) {
            throw new IllegalArgumentException("An attraction must not be null.");
        }
        String identifier = attraction.getIdentifier();
        if (attractions.containsKey(identifier)) {
            throw new IllegalArgumentException(
                "An attraction with identifier " + identifier
                + " is already registered.");
        }
        attractions.put(identifier, attraction);
        System.out.println("  " + attraction.getName() + " (" + identifier
            + ") registered in " + name + ".");
    }

    // Returns the attraction with the given identifier, or null when none is
    // registered. The lookup is one get() on the map.
    public Attraction findAttractionByIdentifier(String identifier) {
        Attraction found = attractions.get(identifier);
        if (found == null) {
            System.out.println("  No attraction with identifier " + identifier
                + " in " + name + ".");
            return null;
        }
        System.out.println("  Found " + identifier + ": " + found.getName()
            + " (" + found.getType() + ").");
        return found;
    }

    // Returns how many attractions are registered.
    public int getAttractionCount() {
        return attractions.size();
    }

    // Returns a copy of all registered attractions.
    public ArrayList<Attraction> getAttractions() {
        return new ArrayList<Attraction>(attractions.values());
    }

    // Prints how many seats each attraction has served, sorted by identifier.
    public void displaySeatsByAttraction() {
        ArrayList<Attraction> ordered = getAttractions();
        Collections.sort(ordered, new Comparator<Attraction>() {
            @Override
            public int compare(Attraction first, Attraction second) {
                return first.getIdentifier().compareTo(second.getIdentifier());
            }
        });
        System.out.println("  Seats served in " + name + ":");
        for (Attraction attraction : ordered) {
            System.out.println("    " + attraction.getName() + ": "
                + attraction.getServedVisitorCount() + " seat(s).");
        }
    }

    // Returns the total number of seats served across all attractions; a
    // visitor who came several times counts several times.
    public int getTotalSeatsServed() {
        int totalSeats = 0;
        for (Attraction attraction : attractions.values()) {
            totalSeats = totalSeats + attraction.getServedVisitorCount();
        }
        return totalSeats;
    }

    // Returns the visitors served anywhere in the park, without duplicates.
    // A visitor who attended two attractions appears once.
    public HashSet<Visitor> getDistinctVisitors() {
        HashSet<Visitor> visitors = new HashSet<Visitor>();
        for (Attraction attraction : attractions.values()) {
            visitors.addAll(attraction.getVisitHistory());
        }
        return visitors;
    }

    // Returns how many different visitors the park has served.
    public int getDistinctVisitorCount() {
        return getDistinctVisitors().size();
    }

    // Returns a one-line description of the park.
    @Override
    public String toString() {
        return "Park " + name + " with " + attractions.size()
            + " attraction(s)";
    }
}

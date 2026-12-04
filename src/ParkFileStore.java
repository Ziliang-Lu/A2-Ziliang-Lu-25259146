import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/*
 * Part 7: saving the park to a text file and loading it back.
 *
 * One file holds the whole park, one record per line, with a leading tag that
 * says what the line is (PARK, STAFF, VISITOR, ATTRACTION, WAITING, HISTORY).
 * The pipe character separates the values. Saving writes staff and visitors
 * first, then the attractions, then the waiting lines and histories, so every
 * reference can be resolved when the file is read back.
 *
 * Loading is deliberately forgiving: a missing file is reported as a
 * ParkFileException, but a malformed line or an unknown reference only adds a
 * warning and is skipped, so one bad line cannot destroy the rest of the park.
 * Both reading and writing use try-with-resources, so the file is always
 * closed, whether the operation succeeds or fails.
 */
public class ParkFileStore {

    // The number of records skipped during the last load.
    private int skippedRecordCount;

    // The warnings collected during the last load.
    private final ArrayList<String> warnings;

    // Creates a store that remembers the warnings of its last load.
    public ParkFileStore() {
        this.skippedRecordCount = 0;
        this.warnings = new ArrayList<String>();
    }

    // Creates the folder that will hold the file when it does not exist yet.
    private void ensureParentDirectory(String filePath) {
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
    }

    // Saves the park to the given file.
    // Throws ParkFileException when the file cannot be written.
    public void save(Park park, String filePath) throws ParkFileException {
        if (park == null) {
            throw new IllegalArgumentException("A park must not be null.");
        }
        ensureParentDirectory(filePath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writeLine(writer, "PARK|" + park.getName());

            ArrayList<Staff> staffMembers = collectStaffMembers(park);
            for (Staff staff : staffMembers) {
                writeLine(writer, formatStaff(staff));
            }

            ArrayList<Visitor> visitors = collectVisitors(park);
            for (Visitor visitor : visitors) {
                writeLine(writer, formatVisitor(visitor));
            }

            ArrayList<Attraction> attractions = park.getAttractions();
            sortAttractionsByIdentifier(attractions);
            for (Attraction attraction : attractions) {
                writeLine(writer, formatAttraction(attraction));
                for (Visitor visitor : attraction.getWaitingVisitors()) {
                    writeLine(writer, "WAITING|" + attraction.getIdentifier()
                        + "|" + visitor.getIdentifier());
                }
                for (Visitor visitor : attraction.getVisitHistory()) {
                    writeLine(writer, "HISTORY|" + attraction.getIdentifier()
                        + "|" + visitor.getIdentifier());
                }
            }
        } catch (IOException exception) {
            throw new ParkFileException("Could not save the park to " + filePath
                + ".", exception);
        }
        System.out.println("  Park saved to " + filePath + " ("
            + park.getAttractionCount() + " attraction(s)).");
    }

    // Loads a park from the given file.
    // Throws ParkFileException when the file cannot be read; malformed lines
    // are skipped and reported through getWarnings().
    public Park load(String filePath) throws ParkFileException {
        skippedRecordCount = 0;
        warnings.clear();
        ArrayList<String> lines = new ArrayList<String>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();
            while (line != null) {
                lines.add(line);
                line = reader.readLine();
            }
        } catch (IOException exception) {
            throw new ParkFileException("Could not read the park from " + filePath
                + ".", exception);
        }
        return parseLines(lines);
    }

    // Returns how many records were skipped during the last load.
    public int getSkippedRecordCount() {
        return skippedRecordCount;
    }

    // Returns the warnings collected during the last load.
    public ArrayList<String> getWarnings() {
        return new ArrayList<String>(warnings);
    }

    // Writes one line and starts a new one.
    private void writeLine(BufferedWriter writer, String line) throws IOException {
        writer.write(line);
        writer.newLine();
    }

    // Returns the staff members who operate at least one attraction.
    private ArrayList<Staff> collectStaffMembers(Park park) {
        HashMap<String, Staff> byIdentifier = new HashMap<String, Staff>();
        for (Attraction attraction : park.getAttractions()) {
            if (attraction.hasOperator()) {
                Staff operator = attraction.getOperator();
                byIdentifier.put(operator.getIdentifier(), operator);
            }
        }
        ArrayList<Staff> staffMembers =
            new ArrayList<Staff>(byIdentifier.values());
        Collections.sort(staffMembers, new Comparator<Staff>() {
            @Override
            public int compare(Staff first, Staff second) {
                return first.getIdentifier().compareTo(second.getIdentifier());
            }
        });
        return staffMembers;
    }

    // Returns every visitor who is waiting or has been served, without repeats.
    private ArrayList<Visitor> collectVisitors(Park park) {
        HashMap<String, Visitor> byIdentifier = new HashMap<String, Visitor>();
        for (Attraction attraction : park.getAttractions()) {
            for (Visitor visitor : attraction.getWaitingVisitors()) {
                byIdentifier.put(visitor.getIdentifier(), visitor);
            }
            for (Visitor visitor : attraction.getVisitHistory()) {
                byIdentifier.put(visitor.getIdentifier(), visitor);
            }
        }
        ArrayList<Visitor> visitors =
            new ArrayList<Visitor>(byIdentifier.values());
        Collections.sort(visitors, new Comparator<Visitor>() {
            @Override
            public int compare(Visitor first, Visitor second) {
                return first.getIdentifier().compareTo(second.getIdentifier());
            }
        });
        return visitors;
    }

    // Sorts attractions by identifier so the file is always written the same way.
    private void sortAttractionsByIdentifier(ArrayList<Attraction> attractions) {
        Collections.sort(attractions, new Comparator<Attraction>() {
            @Override
            public int compare(Attraction first, Attraction second) {
                return first.getIdentifier().compareTo(second.getIdentifier());
            }
        });
    }

    // Formats one staff record.
    private String formatStaff(Staff staff) {
        return "STAFF|" + staff.getIdentifier() + "|" + staff.getName() + "|"
            + staff.getAge() + "|" + staff.getGender() + "|"
            + staff.getPosition() + "|"
            + String.format("%.2f", staff.getHourlyRate());
    }

    // Formats one visitor record.
    private String formatVisitor(Visitor visitor) {
        return "VISITOR|" + visitor.getIdentifier() + "|" + visitor.getName()
            + "|" + visitor.getAge() + "|" + visitor.getGender() + "|"
            + visitor.getTicketType() + "|"
            + visitor.getHeightCentimetres();
    }

    // Formats one attraction record; "-" means the attraction has no operator.
    private String formatAttraction(Attraction attraction) {
        String operatorIdentifier = "-";
        if (attraction.hasOperator()) {
            operatorIdentifier = attraction.getOperator().getIdentifier();
        }
        return "ATTRACTION|" + attraction.getType() + "|"
            + attraction.getIdentifier() + "|" + attraction.getName() + "|"
            + attraction.getCapacityPerCycle() + "|" + operatorIdentifier;
    }

    // Reads every line, builds the objects, and applies the waiting lines and
    // histories once all the attractions exist.
    private Park parseLines(ArrayList<String> lines) {
        String parkName = null;
        HashMap<String, Staff> staffByIdentifier =
            new HashMap<String, Staff>();
        HashMap<String, Visitor> visitorByIdentifier =
            new HashMap<String, Visitor>();
        HashMap<String, Attraction> attractionByIdentifier =
            new HashMap<String, Attraction>();
        HashMap<String, String> operatorByIdentifier =
            new HashMap<String, String>();
        ArrayList<String[]> waitingRecords = new ArrayList<String[]>();
        ArrayList<String[]> historyRecords = new ArrayList<String[]>();

        for (int index = 0; index < lines.size(); index++) {
            String line = lines.get(index).trim();
            if (line.length() == 0) {
                continue;
            }
            String[] parts = line.split("\\|", -1);
            String tag = parts[0];
            try {
                if ("PARK".equals(tag)) {
                    requireFieldCount(parts, 2, tag);
                    parkName = parts[1];
                } else if ("STAFF".equals(tag)) {
                    Staff staff = parseStaff(parts);
                    staffByIdentifier.put(staff.getIdentifier(), staff);
                } else if ("VISITOR".equals(tag)) {
                    Visitor visitor = parseVisitor(parts);
                    visitorByIdentifier.put(visitor.getIdentifier(), visitor);
                } else if ("ATTRACTION".equals(tag)) {
                    Attraction attraction = parseAttraction(parts);
                    if (attractionByIdentifier.containsKey(
                            attraction.getIdentifier())) {
                        throw new IllegalArgumentException(
                            "duplicate attraction identifier "
                            + attraction.getIdentifier());
                    }
                    attractionByIdentifier.put(attraction.getIdentifier(),
                        attraction);
                    operatorByIdentifier.put(attraction.getIdentifier(),
                        parts[5]);
                } else if ("WAITING".equals(tag)) {
                    requireFieldCount(parts, 3, tag);
                    waitingRecords.add(new String[] {parts[1], parts[2]});
                } else if ("HISTORY".equals(tag)) {
                    requireFieldCount(parts, 3, tag);
                    historyRecords.add(new String[] {parts[1], parts[2]});
                } else {
                    throw new IllegalArgumentException(
                        "unknown record type " + tag);
                }
            } catch (RuntimeException exception) {
                addWarning(index + 1, exception.getMessage());
            }
        }

        if (parkName == null || parkName.trim().length() == 0) {
            parkName = "Restored Park";
        }
        Park park = new Park(parkName);

        ArrayList<Attraction> attractions =
            new ArrayList<Attraction>(attractionByIdentifier.values());
        sortAttractionsByIdentifier(attractions);
        for (Attraction attraction : attractions) {
            try {
                park.registerAttraction(attraction);
            } catch (IllegalArgumentException exception) {
                addWarning(0, exception.getMessage());
            }
        }
        for (Attraction attraction : attractions) {
            String operatorIdentifier =
                operatorByIdentifier.get(attraction.getIdentifier());
            if (operatorIdentifier == null || "-".equals(operatorIdentifier)) {
                continue;
            }
            Staff operator = staffByIdentifier.get(operatorIdentifier);
            if (operator == null) {
                addWarning(0, "unknown operator " + operatorIdentifier
                    + " for attraction " + attraction.getIdentifier());
            } else {
                attraction.assignOperator(operator);
            }
        }
        applyWaitingRecords(waitingRecords, attractionByIdentifier,
            visitorByIdentifier);
        applyHistoryRecords(historyRecords, attractionByIdentifier,
            visitorByIdentifier);
        return park;
    }

    // Builds one staff member from a record.
    private Staff parseStaff(String[] parts) {
        requireFieldCount(parts, 7, "STAFF");
        return new Staff(parts[1], parts[2], Integer.parseInt(parts[3]),
            parts[4], parts[5], Double.parseDouble(parts[6]));
    }

    // Builds one visitor from a record.
    private Visitor parseVisitor(String[] parts) {
        requireFieldCount(parts, 7, "VISITOR");
        return new Visitor(parts[1], parts[2], Integer.parseInt(parts[3]),
            parts[4], parts[5], Integer.parseInt(parts[6]));
    }

    // Builds one ride or show from a record.
    private Attraction parseAttraction(String[] parts) {
        requireFieldCount(parts, 6, "ATTRACTION");
        String type = parts[1];
        String identifier = parts[2];
        String name = parts[3];
        int capacity = Integer.parseInt(parts[4]);
        if ("Ride".equals(type)) {
            return new Ride(identifier, name, capacity);
        }
        if ("Show".equals(type)) {
            return new Show(identifier, name, capacity);
        }
        throw new IllegalArgumentException("unknown attraction type " + type);
    }

    // Rebuilds the waiting lines in their saved order.
    private void applyWaitingRecords(ArrayList<String[]> records,
            HashMap<String, Attraction> attractions,
            HashMap<String, Visitor> visitors) {
        for (String[] record : records) {
            Attraction attraction = attractions.get(record[0]);
            Visitor visitor = visitors.get(record[1]);
            if (attraction == null || visitor == null) {
                addWarning(0, "unknown reference in WAITING record: "
                    + record[0] + " -> " + record[1]);
            } else {
                attraction.addVisitorToWaitingLine(visitor);
            }
        }
    }

    // Rebuilds the visit histories in their saved order.
    private void applyHistoryRecords(ArrayList<String[]> records,
            HashMap<String, Attraction> attractions,
            HashMap<String, Visitor> visitors) {
        for (String[] record : records) {
            Attraction attraction = attractions.get(record[0]);
            Visitor visitor = visitors.get(record[1]);
            if (attraction == null || visitor == null) {
                addWarning(0, "unknown reference in HISTORY record: "
                    + record[0] + " -> " + record[1]);
            } else {
                attraction.recordServedVisitor(visitor);
            }
        }
    }

    // Checks that a record has the expected number of fields.
    private void requireFieldCount(String[] parts, int expected, String tag) {
        if (parts.length != expected) {
            throw new IllegalArgumentException(tag + " needs " + expected
                + " fields but had " + parts.length);
        }
    }

    // Records one skipped record and prints it.
    private void addWarning(int lineNumber, String message) {
        skippedRecordCount++;
        String prefix = "Restore";
        if (lineNumber > 0) {
            prefix = "Line " + lineNumber;
        }
        String warning = prefix + ": " + message;
        warnings.add(warning);
        System.out.println("  Warning: " + warning);
    }

    // Tests a full round trip, a missing file and a file with broken lines.
    public static void test() {
        Park park = new Park("Test Park");
        Ride ride = new Ride("7101", "Saved Coaster", 2);
        Show show = new Show("7102", "Saved Circus", 3);
        park.registerAttraction(ride);
        park.registerAttraction(show);
        Staff operator =
            new Staff("7103", "Mia Turner", 29, "Ride Operator", 30.0);
        ride.assignOperator(operator);
        show.assignOperator(operator);

        Visitor amy = new Visitor("1701", "Amy Chen", 24);
        Visitor ben = new Visitor("1702", "Ben Carter", 24);
        Visitor chloe = new Visitor("1703", "Chloe Reed", 19);
        ride.addVisitorToWaitingLine(amy);
        ride.addVisitorToWaitingLine(ben);
        ride.addVisitorToWaitingLine(chloe);
        ride.runCycle();
        show.addVisitorToWaitingLine(amy);
        show.runCycle();

        ParkFileStore store = new ParkFileStore();
        boolean saved = true;
        try {
            store.save(park, "data/test-park-roundtrip.txt");
        } catch (ParkFileException exception) {
            saved = false;
        }
        TestSupport.check("the park can be saved", saved);

        Park restored = null;
        try {
            restored = store.load("data/test-park-roundtrip.txt");
        } catch (ParkFileException exception) {
            restored = null;
        }
        TestSupport.check("the park can be loaded", restored != null);
        TestSupport.check("both attractions are restored",
            restored.getAttractionCount() == 2);

        Attraction restoredRide = restored.findAttractionByIdentifier("7101");
        TestSupport.check("the ride keeps its operator",
            restoredRide.hasOperator()
            && "7103".equals(restoredRide.getOperator().getIdentifier()));
        TestSupport.check("the waiting line keeps its order",
            restoredRide.getWaitingVisitorCount() == 1
            && "1703".equals(restoredRide.getWaitingVisitors()
                .get(0).getIdentifier()));
        TestSupport.check("the ride history keeps its order",
            restoredRide.getServedVisitorCount() == 2
            && "1701".equals(restoredRide.getVisitHistory()
                .get(0).getIdentifier())
            && "1702".equals(restoredRide.getVisitHistory()
                .get(1).getIdentifier()));
        TestSupport.check("the show history is restored",
            restored.findAttractionByIdentifier("7102")
                .getServedVisitorCount() == 1);
        TestSupport.check("the seats and distinct visitors survive",
            restored.getTotalSeatsServed() == 3
            && restored.getDistinctVisitorCount() == 2);

        boolean missingReported = false;
        try {
            store.load("data/missing-test-park.txt");
        } catch (ParkFileException exception) {
            missingReported = true;
        }
        TestSupport.check("a missing file is reported", missingReported);

        writeBrokenTestFile();
        Park broken = null;
        try {
            broken = store.load("data/test-park-broken.txt");
        } catch (ParkFileException exception) {
            broken = null;
        }
        TestSupport.check("a broken file still loads a park", broken != null);
        TestSupport.check("the valid attractions survive",
            broken.getAttractionCount() == 2);
        TestSupport.check("the valid history survives",
            broken.findAttractionByIdentifier("7201")
                .getServedVisitorCount() == 1);
        TestSupport.check("the broken records are counted",
            store.getSkippedRecordCount() == 3);
    }

    // Writes a file with a broken visitor line, an unknown reference and an
    // unknown record type, mixed with records that are still valid.
    private static void writeBrokenTestFile() {
        new File("data").mkdirs();
        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter("data/test-park-broken.txt"))) {
            writer.write("PARK|Broken Test Park");
            writer.newLine();
            writer.write("STAFF|2201|Mia Turner|29|Female|Ride Operator|30.00");
            writer.newLine();
            writer.write("VISITOR|3201|Amy Chen|24|Female|Day Pass|168");
            writer.newLine();
            writer.write("ATTRACTION|Ride|7201|Broken Ride|2|2201");
            writer.newLine();
            writer.write("VISITOR|broken visitor line");
            writer.newLine();
            writer.write("WAITING|7201|9999");
            writer.newLine();
            writer.write("HISTORY|7201|3201");
            writer.newLine();
            writer.write("ATTRACTION|Show|7202|Broken Show|3|-");
            writer.newLine();
            writer.write("BROKEN|unknown record");
            writer.newLine();
        } catch (IOException exception) {
            System.out.println("  Could not write the broken file: "
                + exception.getMessage());
        }
    }
}

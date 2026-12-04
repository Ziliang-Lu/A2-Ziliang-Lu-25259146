import java.util.Scanner;

/*
 * Interactive park manager console.
 *
 * The scripted demos in AssignmentTwo show every part automatically. This
 * class adds the interactive side the teacher asked for: a manager can list
 * all attractions, open one attraction, see the park totals, run a cycle, add
 * a visitor to a line, inspect a ride, and save or load the park.
 *
 * It starts only when the program is run with the argument "console", so the
 * automatic demos and the tests keep working without any keyboard input.
 */
public class ParkConsole {

    // The park being managed.
    private Park park;

    // Reads the manager's choices from the keyboard.
    private final Scanner scanner;

    // Saves and loads the park.
    private final ParkFileStore store;

    // Creates a console for the given park.
    public ParkConsole(Park park) {
        if (park == null) {
            throw new IllegalArgumentException("A park must not be null.");
        }
        this.park = park;
        this.scanner = new Scanner(System.in);
        this.store = new ParkFileStore();
    }

    // Starts the console with a prepared demo park.
    public static void run() {
        new ParkConsole(createDemoPark()).start();
    }

    // Builds a small park so the manager has something to look at.
    private static Park createDemoPark() {
        Park park = new Park("Interactive Harbour Park");
        Ride coaster = new Ride("9001", "Dragon Coaster", 2);
        Show circus = new Show("9002", "Starlight Circus", 3);
        park.registerAttraction(coaster);
        park.registerAttraction(circus);

        Staff rideOperator = new Staff("9101", "Mia Turner", 29, "Female",
            "Ride Operator", 30.0);
        Staff showOperator = new Staff("9102", "Leo Grant", 35, "Male",
            "Show Operator", 28.5);
        coaster.assignOperator(rideOperator);
        circus.assignOperator(showOperator);

        coaster.addVisitorToWaitingLine(
            new Visitor("9201", "Amy Chen", 24, "Female", "Day Pass", 168));
        coaster.addVisitorToWaitingLine(
            new Visitor("9202", "Ben Carter", 24, "Male", "Annual Pass", 181));
        coaster.addVisitorToWaitingLine(
            new Visitor("9203", "Chloe Reed", 19, "Female"));
        circus.addVisitorToWaitingLine(
            new Visitor("9204", "Dylan Shaw", 31, "Male"));
        return park;
    }

    // Runs the menu until the manager chooses to exit.
    public void start() {
        System.out.println("\n--- Park manager console ---");
        printMenu();
        boolean running = true;
        while (running) {
            String choice = readLine("Choose (0-13, m=menu): ");
            try {
                if ("m".equalsIgnoreCase(choice)) {
                    printMenu();
                } else if ("1".equals(choice)) {
                    displayAttractions();
                } else if ("2".equals(choice)) {
                    displayAttractionDetails();
                } else if ("3".equals(choice)) {
                    displayParkSummary();
                } else if ("4".equals(choice)) {
                    runOneCycle();
                } else if ("5".equals(choice)) {
                    addVisitorToWaitingLine();
                } else if ("6".equals(choice)) {
                    inspectAttraction();
                } else if ("7".equals(choice)) {
                    savePark();
                } else if ("8".equals(choice)) {
                    loadPark();
                } else if ("9".equals(choice)) {
                    displayVisitorCounts();
                } else if ("10".equals(choice)) {
                    removeVisitorFromLine();
                } else if ("11".equals(choice)) {
                    addAttraction();
                } else if ("12".equals(choice)) {
                    removeAttraction();
                } else if ("13".equals(choice)) {
                    changeAttraction();
                } else if ("0".equals(choice)) {
                    running = false;
                } else {
                    System.out.println("  Unknown option: " + choice);
                }
            } catch (RuntimeException exception) {
                System.out.println("  Problem: " + exception.getMessage());
            }
        }        System.out.println("  Console closed.");
    }

    // Prints the menu.
    private void printMenu() {
        System.out.println("\n1. List all attractions");
        System.out.println("2. Show one attraction");
        System.out.println("3. Show park totals");
        System.out.println("4. Run one cycle");
        System.out.println("5. Add a visitor to a line");
        System.out.println("6. Inspect a ride");
        System.out.println("7. Save the park");
        System.out.println("8. Load the park");
        System.out.println("9. Show visitor counts");
        System.out.println("10. Remove a visitor from a line");
        System.out.println("11. Add an attraction");
        System.out.println("12. Remove an attraction");
        System.out.println("13. Change an attraction");
        System.out.println("0. Exit");
    }

    // Lists every attraction with its waiting and history counts.
    private void displayAttractions() {
        System.out.println("  Attractions in " + park.getName() + ":");
        for (Attraction attraction : park.getAttractions()) {
            String operator = "none";
            if (attraction.hasOperator()) {
                operator = attraction.getOperator().getName();
            }
            System.out.println("    " + attraction.getIdentifier() + " | "
                + attraction.getName() + " | " + attraction.getType()
                + " | operator " + operator + " | waiting "
                + attraction.getWaitingVisitorCount() + " | served "
                + attraction.getServedVisitorCount() + " | cycles "
                + attraction.getCyclesRun());
        }
    }

    // Shows the queue and history of one attraction.
    private void displayAttractionDetails() {
        Attraction attraction =
            park.findAttractionByIdentifier(readLine("Attraction id: "));
        if (attraction == null) {
            return;
        }
        System.out.println("  " + attraction);
        attraction.displayWaitingLine();
        attraction.displayVisitHistory();
        System.out.println("  Seats served: "
            + attraction.getServedVisitorCount());
    }

    // Shows the park-wide totals.
    private void displayParkSummary() {
        park.displaySeatsByAttraction();
        System.out.println("  Total seats: " + park.getTotalSeatsServed());
        System.out.println("  Distinct visitors: "
            + park.getDistinctVisitorCount());
    }

    // Runs one cycle of the chosen attraction.
    private void runOneCycle() {
        Attraction attraction =
            park.findAttractionByIdentifier(readLine("Attraction id: "));
        if (attraction != null) {
            attraction.runCycle();
        }
    }

    // Adds a new visitor to the line of one attraction.
    private void addVisitorToWaitingLine() {
        String identifier = readLine("Visitor id: ");
        String name = readLine("Visitor name: ");
        String gender = readLine("Gender: ");
        int age = Integer.parseInt(readLine("Age: "));
        Visitor visitor = new Visitor(identifier, name, age, gender);
        Attraction attraction =
            park.findAttractionByIdentifier(readLine("Attraction id: "));
        if (attraction != null) {
            attraction.addVisitorToWaitingLine(visitor);
        }
    }

    // Inspects a ride through the manager's duty inspector.
    private void inspectAttraction() {
        Attraction attraction =
            park.findAttractionByIdentifier(readLine("Attraction id: "));
        if (!(attraction instanceof Inspectable)) {
            System.out.println("  That attraction cannot be inspected.");
            return;
        }
        Staff inspector = new Staff("9999", "Duty Inspector", 40,
            "Other", "Safety Inspector", 35.0);
        String result = readLine("Inspection result: ");
        inspector.performInspection((Inspectable) attraction, result);
    }

    // Saves the park to a file chosen by the manager.
    private void savePark() {
        String path = readLine("File path: ");
        try {
            store.save(park, path);
        } catch (ParkFileException exception) {
            System.out.println("  Problem: " + exception.getMessage());
        }
    }

    // Loads a park from a file chosen by the manager.
    private void loadPark() {
        String path = readLine("File path: ");
        try {
            park = store.load(path);
            System.out.println("  Loaded " + park);
        } catch (ParkFileException exception) {
            System.out.println("  Problem: " + exception.getMessage());
        }
    }

    // Shows how many visitors are waiting, served and distinct.
    private void displayVisitorCounts() {
        System.out.println("  Distinct visitors: "
            + park.getDistinctVisitorCount());
        System.out.println("  Waiting visitors: "
            + park.getTotalWaitingVisitors());
        for (Attraction attraction : park.getAttractions()) {
            System.out.println("    " + attraction.getName() + ": waiting "
                + attraction.getWaitingVisitorCount() + ", served "
                + attraction.getServedVisitorCount());
        }
    }

    // Removes one visitor from a waiting line; history is not changed.
    private void removeVisitorFromLine() {
        Attraction attraction =
            park.findAttractionByIdentifier(readLine("Attraction id: "));
        if (attraction == null) {
            return;
        }
        String visitorIdentifier = readLine("Visitor id: ");
        attraction.removeVisitorFromWaitingLine(visitorIdentifier);
    }

    // Adds a new ride or show and gives it a default operator.
    private void addAttraction() {
        String type = readLine("Type (Ride/Show): ");
        String identifier = readLine("Identifier: ");
        String name = readLine("Name: ");
        int capacity = Integer.parseInt(readLine("Capacity per cycle: "));
        Attraction attraction;
        if ("Ride".equalsIgnoreCase(type)) {
            attraction = new Ride(identifier, name, capacity);
        } else if ("Show".equalsIgnoreCase(type)) {
            attraction = new Show(identifier, name, capacity);
        } else {
            System.out.println("  Unknown attraction type: " + type);
            return;
        }
        park.registerAttraction(attraction);
        Staff operator = new Staff("9998", "Console Operator", 30, "Other",
            "Operator", 25.0);
        attraction.assignOperator(operator);
    }

    // Removes an attraction by identifier.
    private void removeAttraction() {
        park.removeAttraction(readLine("Attraction id: "));
    }

    // Changes the name and the capacity of an attraction.
    private void changeAttraction() {
        Attraction attraction =
            park.findAttractionByIdentifier(readLine("Attraction id: "));
        if (attraction == null) {
            return;
        }
        attraction.changeName(readLine("New name: "));
        int capacity = Integer.parseInt(readLine("New capacity per cycle: "));
        attraction.changeCapacity(capacity);
    }

    // Reads one line, returning an empty string at end of input.
    private String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return "";
        }
        return scanner.nextLine().trim();
    }
}

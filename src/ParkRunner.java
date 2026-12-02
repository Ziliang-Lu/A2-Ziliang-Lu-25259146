import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/*
 * Part 8: one task that runs an attraction for a number of cycles.
 *
 * The runner is a Runnable, so several of them can be handed to a thread pool
 * and executed at the same time. After every cycle it reads how many visitors
 * the cycle served and adds that number to the shared ParkServiceCounter.
 * The pause makes the two runners overlap visibly; without it the tasks might
 * finish so quickly that the output never interleaves.
 */
public class ParkRunner implements Runnable {

    // The attraction this runner operates.
    private final Attraction attraction;

    // How many cycles this runner should attempt.
    private final int cyclesToRun;

    // The park-wide counter shared by all runners.
    private final ParkServiceCounter counter;

    // How long to pause after each cycle, in milliseconds.
    private final int pauseMilliseconds;

    // Creates a runner for one attraction.
    // Throws IllegalArgumentException when a value cannot be used.
    public ParkRunner(Attraction attraction, int cyclesToRun,
                      ParkServiceCounter counter, int pauseMilliseconds) {
        if (attraction == null) {
            throw new IllegalArgumentException("An attraction must not be null.");
        }
        if (counter == null) {
            throw new IllegalArgumentException("A counter must not be null.");
        }
        if (cyclesToRun < 1) {
            throw new IllegalArgumentException(
                "A runner needs at least one cycle.");
        }
        if (pauseMilliseconds < 0) {
            throw new IllegalArgumentException(
                "The pause cannot be negative.");
        }
        this.attraction = attraction;
        this.cyclesToRun = cyclesToRun;
        this.counter = counter;
        this.pauseMilliseconds = pauseMilliseconds;
    }

    // Runs the cycles and updates the shared counter after every cycle.
    @Override
    public void run() {
        counter.runnerStarted();
        try {
            System.out.println("  " + Thread.currentThread().getName()
                + " started " + attraction.getName() + ".");
            for (int cycle = 1; cycle <= cyclesToRun; cycle++) {
                int before = attraction.getServedVisitorCount();
                attraction.runCycle();
                int served = attraction.getServedVisitorCount() - before;
                if (served > 0) {
                    counter.addVisitors(served);
                }
                pause();
            }
            System.out.println("  " + Thread.currentThread().getName()
                + " finished " + attraction.getName() + ".");
        } finally {
            counter.runnerFinished();
        }
    }

    // Pauses between cycles so the runners overlap visibly.
    private void pause() {
        try {
            Thread.sleep(pauseMilliseconds);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }

    // Tests that two runners overlap, share the counter and finish before the
    // total is read.
    public static void test() {
        Park park = new Park("Concurrent Test Park");
        Ride ride = new Ride("8101", "Concurrent Coaster", 2);
        Show show = new Show("8102", "Concurrent Circus", 3);
        park.registerAttraction(ride);
        park.registerAttraction(show);

        Staff operator =
            new Staff("8103", "Mia Turner", 29, "Ride Operator", 30.0);
        ride.assignOperator(operator);
        show.assignOperator(operator);
        for (int number = 0; number < 6; number++) {
            ride.addVisitorToWaitingLine(
                new Visitor("330" + number, "Rider " + number, 24));
            show.addVisitorToWaitingLine(
                new Visitor("340" + number, "Guest " + number, 24));
        }

        ParkServiceCounter counter = new ParkServiceCounter();
        ParkRunner rideRunner = new ParkRunner(ride, 3, counter, 20);
        ParkRunner showRunner = new ParkRunner(show, 2, counter, 20);

        ExecutorService executor = Executors.newFixedThreadPool(2);
        boolean terminated = false;
        try {
            executor.submit(rideRunner);
            executor.submit(showRunner);
            executor.shutdown();
            terminated = executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        } finally {
            if (!terminated) {
                executor.shutdownNow();
            }
        }

        int expectedTotal = park.getTotalSeatsServed();
        TestSupport.check("the pool finished before the total was read",
            terminated);
        TestSupport.check("both attractions really overlapped",
            counter.getMaximumActiveRunners() >= 2);
        TestSupport.check("the shared total matches the histories",
            counter.getTotalVisitors() == expectedTotal);
        TestSupport.check("the shared total is positive",
            counter.getTotalVisitors() > 0);
        TestSupport.check("the ride ran the requested cycles",
            ride.getCyclesRun() == 3);
        TestSupport.check("the show ran the requested cycles",
            show.getCyclesRun() == 2);
    }
}

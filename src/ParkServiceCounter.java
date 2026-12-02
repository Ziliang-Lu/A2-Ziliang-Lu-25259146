/*
 * Part 8: the park-wide total of visitors served, shared by every runner.
 *
 * Several threads add to the same total while the park runs, and count++ is
 * not an atomic operation, so addVisitors() and getTotalVisitors() are
 * synchronized. The counter also tracks how many runners are active at the
 * same time, which lets the test prove that the attractions really overlapped
 * instead of running one after another.
 */
public class ParkServiceCounter {

    // The total number of visitors served across the whole park.
    private int totalVisitors;

    // How many runners are running right now.
    private int activeRunners;

    // The largest number of runners that were active at the same time.
    private int maximumActiveRunners;

    // Creates a counter for a park that has not served anyone yet.
    public ParkServiceCounter() {
        this.totalVisitors = 0;
        this.activeRunners = 0;
        this.maximumActiveRunners = 0;
    }

    // Adds the visitors served by one cycle.
    // Throws IllegalArgumentException when the number is negative.
    public synchronized void addVisitors(int visitors) {
        if (visitors < 0) {
            throw new IllegalArgumentException(
                "Served visitors cannot be negative.");
        }
        totalVisitors = totalVisitors + visitors;
    }

    // Returns the total number of visitors served so far.
    public synchronized int getTotalVisitors() {
        return totalVisitors;
    }

    // Records that one runner has started.
    public synchronized void runnerStarted() {
        activeRunners++;
        if (activeRunners > maximumActiveRunners) {
            maximumActiveRunners = activeRunners;
        }
    }

    // Records that one runner has finished.
    public synchronized void runnerFinished() {
        activeRunners--;
    }

    // Returns the largest number of runners that overlapped.
    public synchronized int getMaximumActiveRunners() {
        return maximumActiveRunners;
    }
}

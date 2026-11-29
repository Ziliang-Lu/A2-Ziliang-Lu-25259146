/*
 * Part 2: a show in the park, such as a live performance.
 *
 * A show keeps the shared attraction machinery from Attraction and supplies
 * its own rule for running a cycle: it needs an operator, but it goes ahead
 * even when nobody is waiting, because a performance to an empty house still
 * counts as a cycle.
 *
 * A show is not Inspectable: performers on a stage are not a machine, so the
 * inspection contract is deliberately not implemented here.
 */
public class Show extends Attraction {

    // Creates a show with no operator and an empty waiting line.
    public Show(String identifier, String name, int capacityPerCycle) {
        super(identifier, name, capacityPerCycle);
    }

    // A show needs an operator and runs whether or not anyone is waiting.
    @Override
    public boolean canRunCycle() {
        return hasOperator();
    }

    // A show only ever refuses when it has no operator.
    @Override
    public String getRefusalReason() {
        if (!hasOperator()) {
            return "no operator";
        }
        return "ready to run";
    }

    // Returns the kind of attraction this object is.
    @Override
    public String getType() {
        return "Show";
    }

    // Returns all of the show's details on one line.
    @Override
    public String toString() {
        return buildSharedDescription();
    }
}

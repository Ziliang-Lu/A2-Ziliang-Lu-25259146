/*
 * Part 2: the contract shared by everything a member of staff can inspect.
 *
 * A ride and a toilet have nothing in common except that both must be checked
 * for safety: neither shares a parent class, so the shared idea is expressed
 * as an interface instead of inheritance. Anything that implements this
 * interface can be closed for an inspection, record the result, report its
 * state and be opened again afterwards.
 *
 * Running a cycle does NOT belong here: a toilet never serves visitors, so
 * that behaviour stays in Attraction.
 */
public interface Inspectable {

    // Returns the name shown to the member of staff who inspects the object.
    String getName();

    // Closes the object for an inspection and remembers who is inspecting it.
    void startInspection(Staff inspector);

    // Records the result of the inspection and opens the object again.
    void finishInspection(String result);

    // Tells whether the object can currently be used.
    boolean isOpen();

    // Returns a short description of the current inspection state.
    String getInspectionStatus();

    // Returns the result of the last inspection.
    String getInspectionResult();
}

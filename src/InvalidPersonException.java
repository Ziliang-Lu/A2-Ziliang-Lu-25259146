/*
 * Part 1: the error raised when a person is given a value the park cannot use.
 *
 * The exception is unchecked because it extends IllegalArgumentException: a
 * bad identifier, name or age is a programming mistake in the code that
 * creates the object. The constructor cannot repair it, and the caller should
 * fix the value rather than be forced to catch an exception at every line.
 *
 * The name of the rejected field is stored as well as the message so a test,
 * or later a data loader, can tell exactly which value was refused.
 */
public class InvalidPersonException extends IllegalArgumentException {

    // The name of the value that was rejected, for example "age".
    private final String fieldName;

    // Creates the exception with the name of the rejected value and a
    // sentence that explains the problem.
    public InvalidPersonException(String fieldName, String message) {
        super(message);
        this.fieldName = fieldName;
    }

    // Returns the name of the value that was rejected.
    public String getFieldName() {
        return fieldName;
    }
}

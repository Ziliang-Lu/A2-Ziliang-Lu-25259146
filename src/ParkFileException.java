/*
 * Part 7: the checked error raised when the park cannot be saved or loaded.
 *
 * File problems are outside the program's control: the disk may be full, the
 * path may be wrong, or the file may not be readable. Because the caller can
 * reasonably recover (report the problem and carry on, or try another file),
 * this is a checked exception and every call has to deal with it.
 */
public class ParkFileException extends Exception {

    // Creates an exception with a message that explains the file problem.
    public ParkFileException(String message) {
        super(message);
    }

    // Creates an exception that also keeps the original I/O cause.
    public ParkFileException(String message, Throwable cause) {
        super(message, cause);
    }
}

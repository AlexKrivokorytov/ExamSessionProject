package exception;

/**
 * Виключення бізнес-логіки програми.
 */
public class UniException extends RuntimeException {
    public UniException(String message) {
        super(message);
    }
}

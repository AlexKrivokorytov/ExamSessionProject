package exception;

/**
 * Базове виключення для бізнес-логіки програми.
 * Модуль 8: Обробка виключних ситуацій.
 */
public class UniException extends RuntimeException {
    public UniException(String message) {
        super(message);
    }
}

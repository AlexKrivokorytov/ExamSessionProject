package com.student.management.exception;

/**
 * Базове виключення для бізнес-логіки програми.
 */
public class UniException extends RuntimeException {
    public UniException(String message) {
        super(message);
    }
}

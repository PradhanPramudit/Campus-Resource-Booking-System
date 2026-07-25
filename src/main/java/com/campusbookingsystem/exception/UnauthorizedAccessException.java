package com.campusbookingsystem.exception;

/**
 * Thrown when a user attempts to perform an action for which they do not
 * have the required role or permission.
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class UnauthorizedAccessException extends Exception {

    /** Constructs an {@code UnauthorizedAccessException} with no detail message. */
    public UnauthorizedAccessException() {
        super();
    }

    /**
     * Constructs an {@code UnauthorizedAccessException} with the specified detail message.
     *
     * @param message a human-readable description of the access violation
     */
    public UnauthorizedAccessException(String message) {
        super(message);
    }
}

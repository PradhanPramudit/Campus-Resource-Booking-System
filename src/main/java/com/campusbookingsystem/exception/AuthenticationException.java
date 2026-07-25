package com.campusbookingsystem.exception;

/**
 * Thrown when a login attempt fails due to invalid credentials or a locked
 * or deactivated account.
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class AuthenticationException extends Exception {

    /** Constructs an {@code AuthenticationException} with no detail message. */
    public AuthenticationException() {
        super();
    }

    /**
     * Constructs an {@code AuthenticationException} with the specified detail message.
     *
     * @param message a human-readable description of the authentication failure
     */
    public AuthenticationException(String message) {
        super(message);
    }
}

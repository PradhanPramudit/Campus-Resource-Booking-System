package com.campusbookingsystem.exception;

/**
 * Thrown when a user attempts to create a booking that overlaps with an
 * existing active booking for the same resource or the same user slot.
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class DuplicateBookingException extends Exception {

    /** Constructs a {@code DuplicateBookingException} with no detail message. */
    public DuplicateBookingException() {
        super();
    }

    /**
     * Constructs a {@code DuplicateBookingException} with the specified detail message.
     *
     * @param message a human-readable description of the booking conflict
     */
    public DuplicateBookingException(String message) {
        super(message);
    }
}

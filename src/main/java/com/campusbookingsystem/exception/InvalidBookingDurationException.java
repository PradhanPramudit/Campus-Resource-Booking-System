package com.campusbookingsystem.exception;

/**
 * Thrown when a booking request specifies a duration that violates the
 * system's booking rules (zero, negative, or exceeds the maximum allowed slot).
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class InvalidBookingDurationException extends Exception {

    /** Constructs an {@code InvalidBookingDurationException} with no detail message. */
    public InvalidBookingDurationException() {
        super();
    }

    /**
     * Constructs an {@code InvalidBookingDurationException} with the specified detail message.
     *
     * @param message a human-readable description of the invalid duration condition
     */
    public InvalidBookingDurationException(String message) {
        super(message);
    }
}

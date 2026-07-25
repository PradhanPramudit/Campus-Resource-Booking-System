package com.campusbookingsystem.exception;

/**
 * Thrown when a campus resource is not available for the requested time slot.
 *
 * <p>Typical causes include the resource already being booked, the resource
 * being marked as under maintenance, or the resource having been deactivated
 * by an administrator.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class ResourceUnavailableException extends Exception {

    /** Constructs a {@code ResourceUnavailableException} with no detail message. */
    public ResourceUnavailableException() {
        super();
    }

    /**
     * Constructs a {@code ResourceUnavailableException} with the specified detail message.
     *
     * @param message a human-readable description of why the resource is unavailable
     */
    public ResourceUnavailableException(String message) {
        super(message);
    }
}

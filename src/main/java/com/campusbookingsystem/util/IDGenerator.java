package com.campusbookingsystem.util;

/**
 * Utility class for generating unique identifiers for domain entities.
 *
 * <p>In Phase 2 this class will produce deterministic, prefixed IDs for
 * users, resources, bookings, and activity log entries formatted as
 * {@code USR-0001}, {@code RES-0023}, {@code BKG-0100}, {@code LOG-0001}.</p>
 *
 * <p>This class is not instantiable; all methods will be static.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public final class IDGenerator {

    private IDGenerator() {
        throw new UnsupportedOperationException("IDGenerator is a utility class and cannot be instantiated.");
    }

    /**
     * Generates the next unique user ID.
     *
     * @return a new user ID string, e.g. {@code "USR-0001"}
     */
    public static String generateUserId() {
        // Phase 2 – read current max ID from users.csv, increment, and format
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Generates the next unique resource ID.
     *
     * @return a new resource ID string, e.g. {@code "RES-0001"}
     */
    public static String generateResourceId() {
        // Phase 2 – read current max ID from resources.csv, increment, and format
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Generates the next unique booking ID.
     *
     * @return a new booking ID string, e.g. {@code "BKG-0001"}
     */
    public static String generateBookingId() {
        // Phase 2 – read current max ID from bookings.csv, increment, and format
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Generates the next unique activity log entry ID.
     *
     * @return a new log entry ID string, e.g. {@code "LOG-0001"}
     */
    public static String generateLogId() {
        // Phase 2 – read current max ID from activity_logs.csv, increment, and format
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }
}

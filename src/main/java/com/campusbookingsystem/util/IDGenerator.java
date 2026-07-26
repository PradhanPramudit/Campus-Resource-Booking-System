package com.campusbookingsystem.util;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Utility class for generating unique, formatted identifiers for domain entities.
 *
 * <p>IDs are generated using thread-safe {@link AtomicInteger} counters and
 * formatted with zero-padded numbers:
 * <ul>
 *   <li>Users    – {@code USR001}, {@code USR002}, …</li>
 *   <li>Resources – {@code RES001}, {@code RES002}, …</li>
 *   <li>Bookings – {@code BK001},  {@code BK002},  …</li>
 *   <li>Logs     – {@code LOG001}, {@code LOG002}, …</li>
 * </ul>
 * </p>
 *
 * <p><strong>Phase 4 note:</strong> counters will be initialised from the
 * highest existing ID found in the CSV files rather than starting from 1.</p>
 *
 * @author  IIMS Development Team
 * @version 3.0-SNAPSHOT (Phase 3)
 */
public final class IDGenerator {

    // -------------------------------------------------------------------------
    // Static counters (thread-safe)
    // -------------------------------------------------------------------------

    private static final AtomicInteger userCounter     = new AtomicInteger(0);
    private static final AtomicInteger resourceCounter = new AtomicInteger(0);
    private static final AtomicInteger bookingCounter  = new AtomicInteger(0);
    private static final AtomicInteger logCounter      = new AtomicInteger(0);

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private IDGenerator() {
        throw new UnsupportedOperationException("IDGenerator is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Public API
    // -------------------------------------------------------------------------

    /**
     * Generates the next unique user ID.
     *
     * @return a zero-padded user ID, e.g. {@code "USR001"}
     */
    public static String generateUserId() {
        return String.format("USR%03d", userCounter.incrementAndGet());
    }

    /**
     * Generates the next unique resource ID.
     *
     * @return a zero-padded resource ID, e.g. {@code "RES001"}
     */
    public static String generateResourceId() {
        return String.format("RES%03d", resourceCounter.incrementAndGet());
    }

    /**
     * Generates the next unique booking ID.
     *
     * @return a zero-padded booking ID, e.g. {@code "BK001"}
     */
    public static String generateBookingId() {
        return String.format("BK%03d", bookingCounter.incrementAndGet());
    }

    /**
     * Generates the next unique activity log entry ID.
     *
     * @return a zero-padded log ID, e.g. {@code "LOG001"}
     */
    public static String generateLogId() {
        return String.format("LOG%03d", logCounter.incrementAndGet());
    }

    // -------------------------------------------------------------------------
    // Counter reset helpers (useful for testing)
    // -------------------------------------------------------------------------

    /**
     * Resets all ID counters to zero.
     *
     * <p>Intended for use in unit tests only; do not call in production code.</p>
     */
    public static void resetAllCounters() {
        userCounter.set(0);
        resourceCounter.set(0);
        bookingCounter.set(0);
        logCounter.set(0);
    }

    /**
     * Seeds the user counter so the next generated ID starts after
     * the given value.  Used when loading existing data from CSV.
     *
     * @param lastUsedNumber the highest numeric suffix already in use
     */
    public static void seedUserCounter(int lastUsedNumber) {
        userCounter.set(lastUsedNumber);
    }

    /**
     * Seeds the resource counter so the next generated ID starts after
     * the given value.
     *
     * @param lastUsedNumber the highest numeric suffix already in use
     */
    public static void seedResourceCounter(int lastUsedNumber) {
        resourceCounter.set(lastUsedNumber);
    }

    /**
     * Seeds the booking counter so the next generated ID starts after
     * the given value.
     *
     * @param lastUsedNumber the highest numeric suffix already in use
     */
    public static void seedBookingCounter(int lastUsedNumber) {
        bookingCounter.set(lastUsedNumber);
    }

    /**
     * Seeds the log counter so the next generated ID starts after
     * the given value.
     *
     * @param lastUsedNumber the highest numeric suffix already in use
     */
    public static void seedLogCounter(int lastUsedNumber) {
        logCounter.set(lastUsedNumber);
    }
}

package com.campusbookingsystem.util;

import java.time.LocalDateTime;

/**
 * Utility class for date and time operations used throughout the application.
 *
 * <p>In Phase 2 this class will provide formatting, parsing, overlap-detection,
 * and duration-calculation helpers used by the booking and reporting layers.</p>
 *
 * <p>This class is not instantiable; all methods will be static.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public final class DateTimeUtil {

    private DateTimeUtil() {
        throw new UnsupportedOperationException("DateTimeUtil is a utility class and cannot be instantiated.");
    }

    /**
     * Formats a {@link LocalDateTime} as a human-readable display string.
     *
     * @param dateTime the date-time value to format
     * @return a formatted string, e.g. {@code "25 Jul 2026  10:30"}
     */
    public static String format(LocalDateTime dateTime) {
        // Phase 2 – use DateTimeFormatter with the application's locale
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Parses an ISO-8601 date-time string into a {@link LocalDateTime}.
     *
     * @param isoDateTime the string to parse, e.g. {@code "2026-07-25T10:30:00"}
     * @return the corresponding {@link LocalDateTime}
     */
    public static LocalDateTime parse(String isoDateTime) {
        // Phase 2 – delegate to LocalDateTime.parse(isoDateTime)
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Returns the current date and time according to the system clock.
     *
     * @return the current {@link LocalDateTime}
     */
    public static LocalDateTime now() {
        // Phase 2 – return LocalDateTime.now()
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Determines whether two time intervals overlap.
     *
     * @param startA start of the first interval
     * @param endA   end of the first interval
     * @param startB start of the second interval
     * @param endB   end of the second interval
     * @return {@code true} if the intervals overlap; {@code false} otherwise
     */
    public static boolean overlaps(LocalDateTime startA, LocalDateTime endA,
                                   LocalDateTime startB, LocalDateTime endB) {
        // Phase 2 – implement: startA < endB && startB < endA
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Calculates the duration between two date-time values in minutes.
     *
     * @param start the start date-time
     * @param end   the end date-time
     * @return the duration in minutes
     */
    public static long durationInMinutes(LocalDateTime start, LocalDateTime end) {
        // Phase 2 – return ChronoUnit.MINUTES.between(start, end)
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }
}

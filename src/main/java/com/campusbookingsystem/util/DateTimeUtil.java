package com.campusbookingsystem.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Utility class for formatting and parsing date/time values throughout the
 * IIMS UniVerse application.
 *
 * <p>All formatters use the patterns defined in {@link Constants}:
 * <ul>
 *   <li>Date pattern    – {@value Constants#DATE_PATTERN}</li>
 *   <li>Time pattern    – {@value Constants#TIME_PATTERN}</li>
 *   <li>DateTime pattern – {@value Constants#DATE_TIME_PATTERN}</li>
 * </ul>
 * </p>
 *
 * <p>This class is not instantiable; all methods are static.</p>
 *
 * @author  IIMS Development Team
 * @version 3.0-SNAPSHOT (Phase 3)
 */
public final class DateTimeUtil {

    // -------------------------------------------------------------------------
    // Formatters (created once; DateTimeFormatter is thread-safe)
    // -------------------------------------------------------------------------

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern(Constants.DATE_PATTERN);

    private static final DateTimeFormatter TIME_FORMATTER =
            DateTimeFormatter.ofPattern(Constants.TIME_PATTERN);

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern(Constants.DATE_TIME_PATTERN);

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private DateTimeUtil() {
        throw new UnsupportedOperationException("DateTimeUtil is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Formatting
    // -------------------------------------------------------------------------

    /**
     * Formats a {@link LocalDate} using the application date pattern
     * ({@value Constants#DATE_PATTERN}).
     *
     * @param date the date to format; must not be {@code null}
     * @return the formatted date string, e.g. {@code "26/07/2026"}
     * @throws IllegalArgumentException if {@code date} is {@code null}
     */
    public static String formatDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        return date.format(DATE_FORMATTER);
    }

    /**
     * Formats a {@link LocalTime} using the application time pattern
     * ({@value Constants#TIME_PATTERN}).
     *
     * @param time the time to format; must not be {@code null}
     * @return the formatted time string, e.g. {@code "09:30"}
     * @throws IllegalArgumentException if {@code time} is {@code null}
     */
    public static String formatTime(LocalTime time) {
        if (time == null) {
            throw new IllegalArgumentException("time must not be null");
        }
        return time.format(TIME_FORMATTER);
    }

    /**
     * Formats a {@link LocalDateTime} using the application date-time pattern
     * ({@value Constants#DATE_TIME_PATTERN}).
     *
     * @param dateTime the date-time to format; must not be {@code null}
     * @return the formatted string, e.g. {@code "26/07/2026 09:30"}
     * @throws IllegalArgumentException if {@code dateTime} is {@code null}
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("dateTime must not be null");
        }
        return dateTime.format(DATE_TIME_FORMATTER);
    }

    // -------------------------------------------------------------------------
    // Parsing
    // -------------------------------------------------------------------------

    /**
     * Parses a date string using the application date pattern
     * ({@value Constants#DATE_PATTERN}).
     *
     * @param dateString the string to parse, e.g. {@code "26/07/2026"}
     * @return the parsed {@link LocalDate}
     * @throws IllegalArgumentException if {@code dateString} is {@code null} or blank
     * @throws DateTimeParseException   if the string does not match the expected pattern
     */
    public static LocalDate parseDate(String dateString) {
        if (ValidationUtil.isNullOrEmpty(dateString)) {
            throw new IllegalArgumentException("dateString must not be null or empty");
        }
        return LocalDate.parse(dateString.trim(), DATE_FORMATTER);
    }

    /**
     * Parses a time string using the application time pattern
     * ({@value Constants#TIME_PATTERN}).
     *
     * @param timeString the string to parse, e.g. {@code "09:30"}
     * @return the parsed {@link LocalTime}
     * @throws IllegalArgumentException if {@code timeString} is {@code null} or blank
     * @throws DateTimeParseException   if the string does not match the expected pattern
     */
    public static LocalTime parseTime(String timeString) {
        if (ValidationUtil.isNullOrEmpty(timeString)) {
            throw new IllegalArgumentException("timeString must not be null or empty");
        }
        return LocalTime.parse(timeString.trim(), TIME_FORMATTER);
    }

    /**
     * Parses a date-time string using the application date-time pattern
     * ({@value Constants#DATE_TIME_PATTERN}).
     *
     * @param dateTimeString the string to parse, e.g. {@code "26/07/2026 09:30"}
     * @return the parsed {@link LocalDateTime}
     * @throws IllegalArgumentException if {@code dateTimeString} is {@code null} or blank
     * @throws DateTimeParseException   if the string does not match the expected pattern
     */
    public static LocalDateTime parseDateTime(String dateTimeString) {
        if (ValidationUtil.isNullOrEmpty(dateTimeString)) {
            throw new IllegalArgumentException("dateTimeString must not be null or empty");
        }
        return LocalDateTime.parse(dateTimeString.trim(), DATE_TIME_FORMATTER);
    }

    // -------------------------------------------------------------------------
    // Convenience
    // -------------------------------------------------------------------------

    /**
     * Returns the current date and time.
     *
     * @return {@link LocalDateTime#now()}
     */
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    /**
     * Returns today's date.
     *
     * @return {@link LocalDate#now()}
     */
    public static LocalDate today() {
        return LocalDate.now();
    }
}

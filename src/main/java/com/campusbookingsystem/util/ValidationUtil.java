package com.campusbookingsystem.util;

/**
 * Utility class providing common input validation methods.
 *
 * <p>In Phase 2 this class will validate form fields such as user IDs,
 * email addresses, phone numbers, booking dates, and durations before
 * they are passed to the service layer.</p>
 *
 * <p>This class is not instantiable; all methods will be static.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public final class ValidationUtil {

    private ValidationUtil() {
        throw new UnsupportedOperationException("ValidationUtil is a utility class and cannot be instantiated.");
    }

    /**
     * Returns {@code true} if the given string is non-{@code null} and not blank.
     *
     * @param value the string to test
     * @return {@code true} if non-null and non-blank; {@code false} otherwise
     */
    public static boolean isNotBlank(String value) {
        // Phase 2 – return value != null && !value.isBlank()
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Returns {@code true} if the given string is a valid email address.
     *
     * @param email the email address to validate
     * @return {@code true} if the format is valid; {@code false} otherwise
     */
    public static boolean isValidEmail(String email) {
        // Phase 2 – implement regex-based email validation
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Returns {@code true} if the given string represents a positive integer.
     *
     * @param value the string to test
     * @return {@code true} if the string parses to a positive integer; {@code false} otherwise
     */
    public static boolean isPositiveInteger(String value) {
        // Phase 2 – parse and check > 0
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Returns {@code true} if the password meets the system's complexity requirements.
     *
     * @param password the password to validate
     * @return {@code true} if the password is strong enough; {@code false} otherwise
     */
    public static boolean isStrongPassword(String password) {
        // Phase 2 – enforce minimum length, uppercase, digit, and special-char rules
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }
}

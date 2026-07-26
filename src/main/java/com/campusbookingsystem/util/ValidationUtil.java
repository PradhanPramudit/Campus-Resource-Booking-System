package com.campusbookingsystem.util;

import java.util.regex.Pattern;

/**
 * Utility class providing common input validation methods.
 *
 * <p>This class is used throughout the application to guard against null,
 * blank, or malformed input before data reaches the service or repository
 * layers.  All methods are static and the class is not instantiable.</p>
 *
 * @author  IIMS Development Team
 * @version 3.0-SNAPSHOT (Phase 3)
 */
public final class ValidationUtil {

    // -------------------------------------------------------------------------
    // Compiled regex patterns (created once at class-load time)
    // -------------------------------------------------------------------------

    /**
     * RFC-5322-inspired email pattern sufficient for university system usage.
     * Accepts {@code name@domain.tld} style addresses.
     */
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$");

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private ValidationUtil() {
        throw new UnsupportedOperationException("ValidationUtil is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // String validation
    // -------------------------------------------------------------------------

    /**
     * Returns {@code true} if the given string is {@code null} or contains only
     * whitespace characters (i.e. is blank).
     *
     * @param value the string to test
     * @return {@code true} if null or blank; {@code false} otherwise
     */
    public static boolean isNullOrEmpty(String value) {
        return value == null || value.isBlank();
    }

    /**
     * Returns {@code true} if the given string is a syntactically valid
     * email address.
     *
     * <p>Validation is intentionally lenient (no DNS lookup) and is appropriate
     * for form-level checks only.</p>
     *
     * @param email the email address string to validate
     * @return {@code true} if the format is valid; {@code false} otherwise
     */
    public static boolean isValidEmail(String email) {
        if (isNullOrEmpty(email)) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    // -------------------------------------------------------------------------
    // Numeric validation
    // -------------------------------------------------------------------------

    /**
     * Returns {@code true} if the given integer is strictly greater than zero.
     *
     * @param number the integer to test
     * @return {@code true} if {@code number > 0}; {@code false} otherwise
     */
    public static boolean isPositiveNumber(int number) {
        return number > 0;
    }

    /**
     * Returns {@code true} if the given double is strictly greater than zero.
     *
     * @param number the double to test
     * @return {@code true} if {@code number > 0.0}; {@code false} otherwise
     */
    public static boolean isPositiveNumber(double number) {
        return number > 0.0;
    }

    // -------------------------------------------------------------------------
    // Convenience helpers
    // -------------------------------------------------------------------------

    /**
     * Returns {@code true} if the given string is non-null and non-blank
     * (inverse of {@link #isNullOrEmpty(String)}).
     *
     * @param value the string to test
     * @return {@code true} if non-null and non-blank; {@code false} otherwise
     */
    public static boolean isNotBlank(String value) {
        return !isNullOrEmpty(value);
    }

    /**
     * Returns {@code true} if the given string represents a positive integer.
     *
     * @param value the string to test
     * @return {@code true} if the string parses to a positive integer; {@code false} otherwise
     */
    public static boolean isPositiveInteger(String value) {
        if (isNullOrEmpty(value)) {
            return false;
        }
        try {
            return Integer.parseInt(value.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Returns {@code true} if the given password meets minimum complexity requirements:
     * at least 8 characters, one uppercase letter, one digit, and one special character.
     *
     * @param password the password to validate
     * @return {@code true} if the password is strong enough; {@code false} otherwise
     */
    public static boolean isStrongPassword(String password) {
        if (isNullOrEmpty(password) || password.length() < 8) {
            return false;
        }
        boolean hasUpper   = password.chars().anyMatch(Character::isUpperCase);
        boolean hasDigit   = password.chars().anyMatch(Character::isDigit);
        boolean hasSpecial = password.chars().anyMatch(c -> !Character.isLetterOrDigit(c));
        return hasUpper && hasDigit && hasSpecial;
    }
}

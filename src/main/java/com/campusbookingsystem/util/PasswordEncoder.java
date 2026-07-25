package com.campusbookingsystem.util;

/**
 * Utility class for encoding and verifying user passwords.
 *
 * <p>In Phase 2 this class will implement a one-way hashing algorithm
 * (e.g. BCrypt or PBKDF2) so that plain-text passwords are never stored
 * in the CSV data files.</p>
 *
 * <p>This class is not instantiable; all methods will be static.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public final class PasswordEncoder {

    private PasswordEncoder() {
        throw new UnsupportedOperationException("PasswordEncoder is a utility class and cannot be instantiated.");
    }

    /**
     * Hashes a plain-text password using a secure one-way algorithm.
     *
     * @param plainTextPassword the raw password supplied by the user
     * @return a hashed representation of the password
     */
    public static String encode(String plainTextPassword) {
        // Phase 2 – implement BCrypt / PBKDF2 hashing
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Verifies that a plain-text password matches a previously hashed password.
     *
     * @param plainTextPassword the raw password to verify
     * @param hashedPassword    the stored hashed password to compare against
     * @return {@code true} if the passwords match; {@code false} otherwise
     */
    public static boolean matches(String plainTextPassword, String hashedPassword) {
        // Phase 2 – implement comparison using the chosen hashing algorithm
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }
}

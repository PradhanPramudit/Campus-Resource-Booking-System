package com.campusbookingsystem.util;

/**
 * Utility class for encoding and verifying user passwords.
 *
 * <p>The hashing algorithm (BCrypt or PBKDF2) will be selected and implemented
 * in Phase 4 when the authentication service is built.  Method signatures are
 * defined here so that all callers can be written against this API without
 * waiting for the implementation.</p>
 *
 * <p>This class is not instantiable; all methods are static.</p>
 *
 * @author  IIMS Development Team
 * @version 3.0-SNAPSHOT (Phase 3)
 */
public final class PasswordEncoder {

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private PasswordEncoder() {
        throw new UnsupportedOperationException("PasswordEncoder is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Method signatures (Phase 4 implementation pending)
    // -------------------------------------------------------------------------

    /**
     * Encodes (hashes) a plain-text password using a secure one-way algorithm.
     *
     * <p>Will be implemented in Phase 4 using BCrypt or PBKDF2 with a random
     * salt so that identical passwords produce different hashes.</p>
     *
     * @param plainTextPassword the raw password supplied by the user;
     *                          must not be {@code null} or blank
     * @return a secure hash of the password suitable for storage in the CSV file
     * @throws UnsupportedOperationException until Phase 4 implementation is complete
     */
    public static String encode(String plainTextPassword) {
        throw new UnsupportedOperationException("Not implemented yet – Phase 4");
    }

    /**
     * Verifies whether a plain-text password matches a previously encoded hash.
     *
     * <p>Will be implemented in Phase 4 alongside {@link #encode(String)}.</p>
     *
     * @param plainTextPassword the raw password to verify
     * @param encodedPassword   the stored hash to compare against
     * @return {@code true} if the password matches the hash; {@code false} otherwise
     * @throws UnsupportedOperationException until Phase 4 implementation is complete
     */
    public static boolean verify(String plainTextPassword, String encodedPassword) {
        throw new UnsupportedOperationException("Not implemented yet – Phase 4");
    }
}

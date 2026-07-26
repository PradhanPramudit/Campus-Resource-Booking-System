package com.campusbookingsystem.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utility class for encoding and verifying user passwords using SHA-256.
 *
 * <p>Passwords are hashed with {@link MessageDigest} using the SHA-256
 * algorithm and returned as a 64-character lowercase hexadecimal string.
 * No salt is applied in this phase; salting may be added in a future phase.</p>
 *
 * <p>This class is not instantiable; all methods are static.</p>
 *
 * @author  IIMS Development Team
 * @version 4.0-SNAPSHOT (Phase 4A)
 */
public final class PasswordEncoder {

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private PasswordEncoder() {
        throw new UnsupportedOperationException("PasswordEncoder is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Public API
    // -------------------------------------------------------------------------

    /**
     * Encodes a plain-text password by computing its SHA-256 hash and
     * returning the result as a 64-character lowercase hexadecimal string.
     *
     * @param password the plain-text password to encode; must not be {@code null}
     * @return the SHA-256 hex digest of the password
     * @throws IllegalArgumentException if {@code password} is {@code null}
     * @throws RuntimeException         if the SHA-256 algorithm is not available
     *                                  (should never occur on standard JVMs)
     */
    public static String encode(String password) {
        if (password == null) {
            throw new IllegalArgumentException("password must not be null");
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return toHexString(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            // SHA-256 is guaranteed by the Java spec; this branch is unreachable
            throw new RuntimeException("SHA-256 algorithm unavailable on this JVM", e);
        }
    }

    /**
     * Verifies whether a plain-text password matches a previously encoded hash.
     *
     * <p>The raw password is encoded with {@link #encode(String)} and compared
     * against the stored hash.  The comparison is performed in constant time
     * via {@link MessageDigest#isEqual(byte[], byte[])} to guard against
     * timing-based side-channel attacks.</p>
     *
     * @param rawPassword     the plain-text password to verify; must not be {@code null}
     * @param encodedPassword the stored SHA-256 hex hash to compare against;
     *                        must not be {@code null}
     * @return {@code true} if the hashes match; {@code false} otherwise
     * @throws IllegalArgumentException if either argument is {@code null}
     */
    public static boolean verify(String rawPassword, String encodedPassword) {
        if (rawPassword == null) {
            throw new IllegalArgumentException("rawPassword must not be null");
        }
        if (encodedPassword == null) {
            throw new IllegalArgumentException("encodedPassword must not be null");
        }
        String hashedInput = encode(rawPassword);
        // Constant-time comparison by converting both hex strings back to bytes
        return MessageDigest.isEqual(
                hashedInput.getBytes(StandardCharsets.UTF_8),
                encodedPassword.getBytes(StandardCharsets.UTF_8));
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Converts a byte array to a lowercase hexadecimal string.
     *
     * @param bytes the byte array to convert
     * @return a lowercase hex string of length {@code bytes.length * 2}
     */
    private static String toHexString(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xFF & b);
            if (hex.length() == 1) {
                sb.append('0');   // zero-pad single digit
            }
            sb.append(hex);
        }
        return sb.toString();
    }
}

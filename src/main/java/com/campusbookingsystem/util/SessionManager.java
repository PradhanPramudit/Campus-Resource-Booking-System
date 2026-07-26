package com.campusbookingsystem.util;

import com.campusbookingsystem.model.user.User;

/**
 * Singleton-style in-memory session manager for the IIMS UniVerse application.
 *
 * <p>Tracks the single user who is currently logged in.  This class holds no
 * authentication logic; that responsibility belongs to the service layer (Phase 4).
 * Controllers call {@link #login(User)} after a successful credential check and
 * {@link #logout()} when the user exits.</p>
 *
 * <p>This class is not instantiable; all state and methods are static.</p>
 *
 * @author  IIMS Development Team
 * @version 3.0-SNAPSHOT (Phase 3)
 */
public final class SessionManager {

    // -------------------------------------------------------------------------
    // Session state
    // -------------------------------------------------------------------------

    /**
     * The currently logged-in user, or {@code null} when no session is active.
     */
    private static User currentUser;

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private SessionManager() {
        throw new UnsupportedOperationException("SessionManager is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Session lifecycle
    // -------------------------------------------------------------------------

    /**
     * Starts a new session for the given user.
     *
     * <p>No credential verification is performed here; this method simply
     * stores the reference.  Authentication is handled by the service layer.</p>
     *
     * @param user the authenticated {@link User} to store; must not be {@code null}
     * @throws IllegalArgumentException if {@code user} is {@code null}
     */
    public static void login(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Cannot start a session with a null user.");
        }
        currentUser = user;
    }

    /**
     * Ends the current session by clearing the stored user reference.
     *
     * <p>Safe to call even when no session is active (no-op in that case).</p>
     */
    public static void logout() {
        currentUser = null;
    }

    // -------------------------------------------------------------------------
    // Session queries
    // -------------------------------------------------------------------------

    /**
     * Returns the currently logged-in user.
     *
     * @return the current {@link User}, or {@code null} if no session is active
     */
    public static User getCurrentUser() {
        return currentUser;
    }

    /**
     * Returns {@code true} if a user session is currently active.
     *
     * @return {@code true} if a user is logged in; {@code false} otherwise
     */
    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    /**
     * Convenience method: returns the current user's ID, or {@code null}
     * if no session is active.
     *
     * @return the logged-in user's ID, or {@code null}
     */
    public static String getCurrentUserId() {
        return currentUser != null ? currentUser.getUserId() : null;
    }

    /**
     * Convenience method: returns the current user's display name, or
     * {@code null} if no session is active.
     *
     * @return the logged-in user's full name, or {@code null}
     */
    public static String getCurrentUserName() {
        return currentUser != null ? currentUser.getFullName() : null;
    }

    /**
     * Convenience method: returns the string representation of the current
     * user's role (e.g. {@code "STUDENT"}), or {@code null} if no session
     * is active.
     *
     * @return the logged-in user's role as a string, or {@code null}
     */
    public static String getCurrentUserRole() {
        return currentUser != null ? currentUser.getRole().name() : null;
    }
}

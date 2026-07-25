package com.campusbookingsystem.util;

/**
 * In-memory session manager that tracks the currently authenticated user.
 *
 * <p>In Phase 2 this class will store the logged-in user's ID, name, and role
 * after successful authentication, and expose helper methods for role-based
 * access control across controllers.</p>
 *
 * <p>This class is not instantiable; all state and methods will be static.
 * Only one user session is active at any given time.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public final class SessionManager {

    /** ID of the currently logged-in user, or {@code null} if no session is active. */
    private static String currentUserId;

    /** Display name of the currently logged-in user. */
    private static String currentUserName;

    /** Role of the currently logged-in user (e.g. STUDENT, STAFF, ADMIN). */
    private static String currentUserRole;

    private SessionManager() {
        throw new UnsupportedOperationException("SessionManager is a utility class and cannot be instantiated.");
    }

    /**
     * Stores session data after a successful login.
     *
     * @param userId   the authenticated user's unique ID
     * @param userName the authenticated user's display name
     * @param role     the authenticated user's role
     */
    public static void login(String userId, String userName, String role) {
        // Phase 2 – populate currentUserId, currentUserName, currentUserRole
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /** Clears all session data on logout. */
    public static void logout() {
        // Phase 2 – set all static fields to null
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Returns {@code true} if a user session is currently active.
     *
     * @return {@code true} if logged in; {@code false} otherwise
     */
    public static boolean isLoggedIn() {
        // Phase 2 – return currentUserId != null
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Returns the ID of the currently logged-in user.
     *
     * @return the current user ID, or {@code null} if no session is active
     */
    public static String getCurrentUserId() {
        // Phase 2 – return currentUserId
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Returns the display name of the currently logged-in user.
     *
     * @return the current user name, or {@code null} if no session is active
     */
    public static String getCurrentUserName() {
        // Phase 2 – return currentUserName
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Returns the role of the currently logged-in user.
     *
     * @return the current user role, or {@code null} if no session is active
     */
    public static String getCurrentUserRole() {
        // Phase 2 – return currentUserRole
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }
}

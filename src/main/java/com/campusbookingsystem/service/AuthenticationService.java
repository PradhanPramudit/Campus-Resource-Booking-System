package com.campusbookingsystem.service;

import com.campusbookingsystem.exception.FileStorageException;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.repository.UserRepository;
import com.campusbookingsystem.util.PasswordEncoder;
import com.campusbookingsystem.util.SessionManager;

import java.util.Optional;

/**
 * Service responsible for authenticating users in the IIMS UniVerse system.
 *
 * <p>Authentication flow:
 * <ol>
 *   <li>Load all users from the CSV store via {@link UserRepository}.</li>
 *   <li>Find the user whose username matches the supplied credential.</li>
 *   <li>Verify the supplied password against the stored SHA-256 hash using
 *       {@link PasswordEncoder}.</li>
 *   <li>On success, store the user in the in-memory session via
 *       {@link SessionManager}.</li>
 *   <li>Return an {@link Optional} containing the authenticated user, or
 *       {@link Optional#empty()} on failure.</li>
 * </ol>
 * </p>
 *
 * <p>This class contains no JavaFX code; all UI concerns belong in controllers.</p>
 *
 * @author  IIMS Development Team
 * @version 5.0-SNAPSHOT (Phase 5)
 */
public class AuthenticationService {

    // -------------------------------------------------------------------------
    // Dependencies
    // -------------------------------------------------------------------------

    private final UserRepository userRepository;

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /**
     * Constructs an {@code AuthenticationService} with a default
     * {@link UserRepository}.
     */
    public AuthenticationService() {
        this.userRepository = new UserRepository();
    }

    /**
     * Constructs an {@code AuthenticationService} with an injected
     * {@link UserRepository}.  Primarily used for testing.
     *
     * @param userRepository the repository to use for user lookups
     */
    public AuthenticationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // -------------------------------------------------------------------------
    // Public API
    // -------------------------------------------------------------------------

    /**
     * Attempts to authenticate a user with the given credentials.
     *
     * <p>Returns {@link Optional#empty()} (rather than throwing) if the username
     * is not found or the password does not match, so that controllers can
     * distinguish a failed login from an I/O error.</p>
     *
     * @param username the login username supplied by the user
     * @param password the plain-text password supplied by the user
     * @return an {@link Optional} containing the authenticated {@link User}
     *         on success, or {@link Optional#empty()} on failure
     * @throws FileStorageException if the users data file cannot be read
     */
    public Optional<User> authenticate(String username, String password)
            throws FileStorageException {

        // 1. Find user by username
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            return Optional.empty();
        }

        User user = userOpt.get();

        // 2. Verify password
        String storedHash = user.getEncodedPassword();
        if (storedHash == null || !PasswordEncoder.verify(password, storedHash)) {
            return Optional.empty();
        }

        // 3. Store in session
        SessionManager.login(user);

        return Optional.of(user);
    }

    /**
     * Logs out the current user by clearing the session.
     */
    public void logout() {
        SessionManager.logout();
    }

    /**
     * Returns the currently authenticated user from the session.
     *
     * @return the current {@link User}, or {@code null} if no session is active
     */
    public User getCurrentUser() {
        return SessionManager.getCurrentUser();
    }

    /**
     * Returns {@code true} if a user is currently authenticated.
     *
     * @return {@code true} if a session is active
     */
    public boolean isLoggedIn() {
        return SessionManager.isLoggedIn();
    }
}

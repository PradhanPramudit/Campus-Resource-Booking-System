package com.campusbookingsystem.model.user;

import com.campusbookingsystem.model.Identifiable;
import com.campusbookingsystem.model.enums.Role;

/**
 * Abstract base class representing any registered user of the IIMS UniVerse system.
 *
 * <p>Concrete subclasses ({@link Student}, {@link Staff}, {@link Admin}) inherit all
 * fields and methods defined here.  Authentication and password-verification logic
 * will be implemented in Phase 3 via the service layer; the methods declared here
 * intentionally throw {@link UnsupportedOperationException} as placeholders.</p>
 *
 * <p>Encapsulation: all fields are {@code private}; access is through getters/setters.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public abstract class User implements Identifiable {

    // -------------------------------------------------------------------------
    // Fields
    // -------------------------------------------------------------------------

    /** Unique system-generated identifier, e.g. {@code "USR-0001"}. */
    private String userId;

    /** Unique login username chosen by or assigned to the user. */
    private String username;

    /** BCrypt/PBKDF2-encoded password hash (plain text is never stored). */
    private String encodedPassword;

    /** User's full display name. */
    private String fullName;

    /** Institutional email address. */
    private String email;

    /** Role that determines which features the user can access. */
    private Role role;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor required by serialisation and JavaFX
     * property-binding frameworks.
     */
    public User() {
    }

    // -------------------------------------------------------------------------
    // Identifiable
    // -------------------------------------------------------------------------

    /**
     * Returns this user's unique ID (delegates to {@link #getUserId()}).
     *
     * @return the user ID string, e.g. {@code "USR001"}
     */
    @Override
    public String getId() {
        return userId;
    }

    /**
     * Parameterized constructor that initialises all core fields.
     *
     * @param userId          unique system-generated user ID
     * @param username        unique login username
     * @param encodedPassword pre-encoded (hashed) password
     * @param fullName        user's full display name
     * @param email           institutional email address
     * @param role            the {@link Role} assigned to this user
     */
    public User(String userId,
                String username,
                String encodedPassword,
                String fullName,
                String email,
                Role role) {
        this.userId          = userId;
        this.username        = username;
        this.encodedPassword = encodedPassword;
        this.fullName        = fullName;
        this.email           = email;
        this.role            = role;
    }

    // -------------------------------------------------------------------------
    // Placeholder methods (Phase 3 – implemented in AuthService)
    // -------------------------------------------------------------------------

    /**
     * Initiates a login session for this user.
     *
     * <p>Will be implemented in Phase 3 via {@code AuthService}.</p>
     *
     * @throws UnsupportedOperationException always – not yet implemented
     */
    public void login() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Terminates the current login session for this user.
     *
     * <p>Will be implemented in Phase 3 via {@code SessionManager}.</p>
     *
     * @throws UnsupportedOperationException always – not yet implemented
     */
    public void logout() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Verifies whether the supplied plain-text password matches the stored hash.
     *
     * <p>Will be implemented in Phase 3 via {@code PasswordEncoder}.</p>
     *
     * @param plainTextPassword the raw password to verify
     * @return {@code true} if the password matches; {@code false} otherwise
     * @throws UnsupportedOperationException always – not yet implemented
     */
    public boolean verifyPassword(String plainTextPassword) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    /**
     * Returns the unique user ID.
     *
     * @return the user ID string, e.g. {@code "USR-0001"}
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Returns the unique login username.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the encoded (hashed) password.
     *
     * @return the encoded password string
     */
    public String getEncodedPassword() {
        return encodedPassword;
    }

    /**
     * Returns the user's full display name.
     *
     * @return the full name
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Returns the user's institutional email address.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns the {@link Role} assigned to this user.
     *
     * @return the user role
     */
    public Role getRole() {
        return role;
    }

    // -------------------------------------------------------------------------
    // Setters
    // -------------------------------------------------------------------------

    /**
     * Sets the unique user ID.
     *
     * @param userId the new user ID
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }

    /**
     * Sets the unique login username.
     *
     * @param username the new username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Sets the encoded (hashed) password.
     *
     * @param encodedPassword the new encoded password
     */
    public void setEncodedPassword(String encodedPassword) {
        this.encodedPassword = encodedPassword;
    }

    /**
     * Sets the user's full display name.
     *
     * @param fullName the new full name
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Sets the user's institutional email address.
     *
     * @param email the new email address
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Sets the {@link Role} assigned to this user.
     *
     * @param role the new role
     */
    public void setRole(Role role) {
        this.role = role;
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this user.
     *
     * @return a formatted string containing the user's core fields
     */
    @Override
    public String toString() {
        return "User{" +
                "userId='"          + userId          + '\'' +
                ", username='"      + username        + '\'' +
                ", fullName='"      + fullName        + '\'' +
                ", email='"         + email           + '\'' +
                ", role="           + role            +
                '}';
    }
}

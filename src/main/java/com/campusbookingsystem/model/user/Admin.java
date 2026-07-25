package com.campusbookingsystem.model.user;

import com.campusbookingsystem.model.enums.Role;

/**
 * Represents an administrator user of the IIMS UniVerse system.
 *
 * <p>Administrators have full system access, including user management,
 * resource CRUD operations, booking oversight, and activity log review.
 * This class adds no extra fields beyond those inherited from {@link User};
 * role is fixed to {@link Role#ADMIN} by convention via the parameterized
 * constructor.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public class Admin extends User {

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor.
     * Sets the inherited role to {@link Role#ADMIN}.
     */
    public Admin() {
        super();
        setRole(Role.ADMIN);
    }

    /**
     * Parameterized constructor that delegates to {@link User} and enforces
     * the {@link Role#ADMIN} role.
     *
     * @param userId          unique system-generated user ID
     * @param username        unique login username
     * @param encodedPassword pre-encoded (hashed) password
     * @param fullName        administrator's full display name
     * @param email           institutional email address
     */
    public Admin(String userId,
                 String username,
                 String encodedPassword,
                 String fullName,
                 String email) {
        super(userId, username, encodedPassword, fullName, email, Role.ADMIN);
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this administrator.
     *
     * @return a formatted string prefixed with {@code Admin}
     */
    @Override
    public String toString() {
        return "Admin{" +
                "userId='"     + getUserId()   + '\'' +
                ", username='" + getUsername() + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", email='"    + getEmail()    + '\'' +
                ", role="      + getRole()     +
                '}';
    }
}

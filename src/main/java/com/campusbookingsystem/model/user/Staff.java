package com.campusbookingsystem.model.user;

import com.campusbookingsystem.model.enums.Role;

/**
 * Represents a staff user of the IIMS UniVerse system.
 *
 * <p>Staff members can manage campus resources and approve or reject
 * booking requests submitted by students.  This class adds no extra
 * fields beyond those inherited from {@link User}; role is fixed to
 * {@link Role#STAFF} by convention via the parameterized constructor.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public class Staff extends User {

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor.
     * Sets the inherited role to {@link Role#STAFF}.
     */
    public Staff() {
        super();
        setRole(Role.STAFF);
    }

    /**
     * Parameterized constructor that delegates to {@link User} and enforces
     * the {@link Role#STAFF} role.
     *
     * @param userId          unique system-generated user ID
     * @param username        unique login username
     * @param encodedPassword pre-encoded (hashed) password
     * @param fullName        staff member's full display name
     * @param email           institutional email address
     */
    public Staff(String userId,
                 String username,
                 String encodedPassword,
                 String fullName,
                 String email) {
        super(userId, username, encodedPassword, fullName, email, Role.STAFF);
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this staff member.
     *
     * @return a formatted string prefixed with {@code Staff}
     */
    @Override
    public String toString() {
        return "Staff{" +
                "userId='"     + getUserId()   + '\'' +
                ", username='" + getUsername() + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", email='"    + getEmail()    + '\'' +
                ", role="      + getRole()     +
                '}';
    }
}

package com.campusbookingsystem.model.user;

import com.campusbookingsystem.model.enums.Role;

/**
 * Represents a student user of the IIMS UniVerse system.
 *
 * <p>Students can browse available campus resources and create, view,
 * and cancel their own bookings.  This class adds no extra fields beyond
 * those inherited from {@link User}; role is fixed to {@link Role#STUDENT}
 * by convention via the parameterized constructor.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public class Student extends User {

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor.
     * Sets the inherited role to {@link Role#STUDENT}.
     */
    public Student() {
        super();
        setRole(Role.STUDENT);
    }

    /**
     * Parameterized constructor that delegates to {@link User} and enforces
     * the {@link Role#STUDENT} role.
     *
     * @param userId          unique system-generated user ID
     * @param username        unique login username
     * @param encodedPassword pre-encoded (hashed) password
     * @param fullName        student's full display name
     * @param email           institutional email address
     */
    public Student(String userId,
                   String username,
                   String encodedPassword,
                   String fullName,
                   String email) {
        super(userId, username, encodedPassword, fullName, email, Role.STUDENT);
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this student.
     *
     * @return a formatted string prefixed with {@code Student}
     */
    @Override
    public String toString() {
        return "Student{" +
                "userId='"     + getUserId()   + '\'' +
                ", username='" + getUsername() + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", email='"    + getEmail()    + '\'' +
                ", role="      + getRole()     +
                '}';
    }
}

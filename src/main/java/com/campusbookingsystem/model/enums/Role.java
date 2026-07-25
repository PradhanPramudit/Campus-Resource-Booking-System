package com.campusbookingsystem.model.enums;

/**
 * Represents the role assigned to a user account within the IIMS UniVerse system.
 *
 * <p>The role determines which screens and operations a user can access:
 * <ul>
 *   <li>{@link #STUDENT} – can browse resources and create/cancel their own bookings.</li>
 *   <li>{@link #STAFF}   – can manage resources and approve or reject booking requests.</li>
 *   <li>{@link #ADMIN}   – has full system access including user management and audit logs.</li>
 * </ul>
 * </p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public enum Role {

    /** A student who can browse and book campus resources. */
    STUDENT,

    /** A staff member who can manage resources and approve bookings. */
    STAFF,

    /** A system administrator with full access to all features. */
    ADMIN
}

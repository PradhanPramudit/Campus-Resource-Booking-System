package com.campusbookingsystem.model.enums;

/**
 * Represents the availability state of a campus resource in the IIMS UniVerse system.
 *
 * <p>Only resources in the {@link #AVAILABLE} state can be selected for a new booking.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public enum ResourceStatus {

    /** The resource is free and can be booked. */
    AVAILABLE,

    /** The resource has been reserved (booking is pending approval). */
    RESERVED,

    /** The resource is fully booked for the requested time slot. */
    BOOKED,

    /** The resource is temporarily unavailable due to maintenance. */
    MAINTENANCE
}

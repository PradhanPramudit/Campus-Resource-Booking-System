package com.campusbookingsystem.model.enums;

/**
 * Represents the lifecycle state of a booking in the IIMS UniVerse system.
 *
 * <p>State transitions (Phase 3+):
 * <pre>
 *   PENDING ──► APPROVED ──► COMPLETED
 *      │             │
 *      ▼             ▼
 *   REJECTED      CANCELLED
 * </pre>
 * </p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public enum BookingStatus {

    /** The booking has been submitted and is awaiting staff/admin approval. */
    PENDING,

    /** The booking has been approved and the resource is reserved for the user. */
    APPROVED,

    /** The booking was reviewed and rejected by staff or admin. */
    REJECTED,

    /** The booking was cancelled by the user before the scheduled time. */
    CANCELLED,

    /** The booking period has passed and the booking is considered fulfilled. */
    COMPLETED
}

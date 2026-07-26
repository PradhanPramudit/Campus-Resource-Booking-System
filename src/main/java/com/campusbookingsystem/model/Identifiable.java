package com.campusbookingsystem.model;

/**
 * Marker interface that guarantees every domain entity exposes a unique
 * string identifier.
 *
 * <p>Implemented by {@code User}, {@code CampusResource}, {@code Booking},
 * and {@code ActivityLog}.  {@link com.campusbookingsystem.repository.BaseRepository}
 * uses this contract to support generic {@code findById}, {@code exists},
 * {@code deleteById}, and {@code count} operations without depending on
 * concrete entity types.</p>
 *
 * @author  IIMS Development Team
 * @version 4.0-SNAPSHOT (Phase 4B)
 */
public interface Identifiable {

    /**
     * Returns the entity's unique identifier.
     *
     * @return the unique ID string (e.g. {@code "USR001"}, {@code "BK001"})
     */
    String getId();
}

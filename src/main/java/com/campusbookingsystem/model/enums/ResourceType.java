package com.campusbookingsystem.model.enums;

/**
 * Classifies the type of a campus resource in the IIMS UniVerse system.
 *
 * <p>Each concrete subclass of {@code CampusResource} maps to exactly one
 * {@code ResourceType} constant:
 * <ul>
 *   <li>{@link #STUDY_ROOM}  → {@code StudyRoom}</li>
 *   <li>{@link #LABORATORY}  → {@code Laboratory}</li>
 *   <li>{@link #EQUIPMENT}   → {@code Equipment}</li>
 *   <li>{@link #EVENT_SPACE} → {@code EventSpace}</li>
 * </ul>
 * </p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public enum ResourceType {

    /** A quiet study room available for individual or group work. */
    STUDY_ROOM,

    /** A computer or science laboratory. */
    LABORATORY,

    /** A portable or fixed piece of campus equipment (e.g. projector, camera). */
    EQUIPMENT,

    /** A large venue suitable for events, seminars, or presentations. */
    EVENT_SPACE
}

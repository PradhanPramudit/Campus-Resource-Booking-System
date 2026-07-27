package com.campusbookingsystem.model.resource;

import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.enums.ResourceType;

/**
 * Represents a study room campus resource.
 *
 * <p>A study room is a bookable space intended for individual or group
 * academic work.  In addition to the base fields inherited from
 * {@link CampusResource}, a study room tracks whether a projector is
 * available in the room.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public class StudyRoom extends CampusResource {

    // -------------------------------------------------------------------------
    // StudyRoom-specific field
    // -------------------------------------------------------------------------

    /**
     * Indicates whether the study room is equipped with a whiteboard.
     * {@code true} if a whiteboard is present; {@code false} otherwise.
     */
    private boolean hasWhiteboard;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor.
     * Sets the inherited resource type to {@link ResourceType#STUDY_ROOM}.
     */
    public StudyRoom() {
        super();
        setResourceType(ResourceType.STUDY_ROOM);
    }

    /**
     * Parameterized constructor that delegates to {@link CampusResource} and
     * enforces the {@link ResourceType#STUDY_ROOM} resource type.
     *
     * @param resourceId   unique system-generated resource ID
     * @param resourceName human-readable room name
     * @param location     building and room/floor description
     * @param capacity     maximum number of occupants
     * @param bookingRules free-text usage/booking policies
     * @param status       current {@link ResourceStatus}
     * @param hasWhiteboard {@code true} if a whiteboard is installed in the room
     */
    public StudyRoom(String resourceId,
                     String resourceName,
                     String location,
                     int capacity,
                     String bookingRules,
                     ResourceStatus status,
                     boolean hasWhiteboard) {
        super(resourceId, resourceName, location, capacity, bookingRules,
              status, ResourceType.STUDY_ROOM);
        this.hasWhiteboard = hasWhiteboard;
    }

    // -------------------------------------------------------------------------
    // Getter / Setter
    // -------------------------------------------------------------------------

    /**
     * Returns {@code true} if the study room has a whiteboard.
     *
     * @return whiteboard availability flag
     */
    public boolean isHasWhiteboard() {
        return hasWhiteboard;
    }

    /**
     * Sets the whiteboard availability flag.
     *
     * @param hasWhiteboard {@code true} if a whiteboard is installed
     */
    public void setHasWhiteboard(boolean hasWhiteboard) {
        this.hasWhiteboard = hasWhiteboard;
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this study room.
     *
     * @return a formatted string including all inherited and own fields
     */
    @Override
    public String toString() {
        return "StudyRoom{" +
                "resourceId='"     + getResourceId()   + '\'' +
                ", resourceName='" + getResourceName() + '\'' +
                ", location='"     + getLocation()     + '\'' +
                ", capacity="      + getCapacity()     +
                ", status="        + getStatus()       +
                ", resourceType="  + getResourceType() +
                ", hasWhiteboard="  + hasWhiteboard      +
                '}';
    }
}

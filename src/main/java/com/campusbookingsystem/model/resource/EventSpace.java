package com.campusbookingsystem.model.resource;

import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.enums.ResourceType;

/**
 * Represents a large event space campus resource.
 *
 * <p>Event spaces are venues suitable for seminars, presentations, award
 * ceremonies, and other large gatherings.  In addition to the base fields
 * inherited from {@link CampusResource}, an event space tracks whether a
 * stage is available for use.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public class EventSpace extends CampusResource {

    // -------------------------------------------------------------------------
    // EventSpace-specific field
    // -------------------------------------------------------------------------

    /**
     * Indicates whether a raised stage is available in the event space.
     * {@code true} if a stage is present; {@code false} otherwise.
     */
    private boolean stageAvailable;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor.
     * Sets the inherited resource type to {@link ResourceType#EVENT_SPACE}.
     */
    public EventSpace() {
        super();
        setResourceType(ResourceType.EVENT_SPACE);
    }

    /**
     * Parameterized constructor that delegates to {@link CampusResource} and
     * enforces the {@link ResourceType#EVENT_SPACE} resource type.
     *
     * @param resourceId    unique system-generated resource ID
     * @param resourceName  human-readable venue name
     * @param location      building and floor description
     * @param capacity      maximum number of attendees
     * @param bookingRules  free-text usage/booking policies
     * @param status        current {@link ResourceStatus}
     * @param stageAvailable {@code true} if a stage is available in the venue
     */
    public EventSpace(String resourceId,
                      String resourceName,
                      String location,
                      int capacity,
                      String bookingRules,
                      ResourceStatus status,
                      boolean stageAvailable) {
        super(resourceId, resourceName, location, capacity, bookingRules,
              status, ResourceType.EVENT_SPACE);
        this.stageAvailable = stageAvailable;
    }

    // -------------------------------------------------------------------------
    // Getter / Setter
    // -------------------------------------------------------------------------

    /**
     * Returns {@code true} if a stage is available in this event space.
     *
     * @return stage availability flag
     */
    public boolean isStageAvailable() {
        return stageAvailable;
    }

    /**
     * Sets the stage availability flag.
     *
     * @param stageAvailable {@code true} if a stage is present
     */
    public void setStageAvailable(boolean stageAvailable) {
        this.stageAvailable = stageAvailable;
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this event space.
     *
     * @return a formatted string including all inherited and own fields
     */
    @Override
    public String toString() {
        return "EventSpace{" +
                "resourceId='"      + getResourceId()   + '\'' +
                ", resourceName='"  + getResourceName() + '\'' +
                ", location='"      + getLocation()     + '\'' +
                ", capacity="       + getCapacity()     +
                ", status="         + getStatus()       +
                ", resourceType="   + getResourceType() +
                ", stageAvailable=" + stageAvailable    +
                '}';
    }
}

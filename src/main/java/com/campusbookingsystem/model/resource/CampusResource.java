package com.campusbookingsystem.model.resource;

import com.campusbookingsystem.model.Identifiable;
import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.enums.ResourceType;

/**
 * Abstract base class representing any bookable campus resource in the
 * IIMS UniVerse system.
 *
 * <p>Concrete subclasses ({@link StudyRoom}, {@link Laboratory},
 * {@link Equipment}, {@link EventSpace}) inherit all fields and methods
 * defined here and add their own type-specific attributes.</p>
 *
 * <p>{@link #isAvailable()} and {@link #displayDetails()} are declared as
 * placeholder methods; full implementations will be provided in Phase 3.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public abstract class CampusResource implements Identifiable {

    // -------------------------------------------------------------------------
    // Fields
    // -------------------------------------------------------------------------

    /** Unique system-generated identifier, e.g. {@code "RES-0001"}. */
    private String resourceId;

    /** Human-readable display name for the resource. */
    private String resourceName;

    /** Building and room/floor description. */
    private String location;

    /** Maximum number of people or items the resource accommodates. */
    private int capacity;

    /**
     * Free-text booking rules or usage policies (e.g. "Max 2-hour slots;
     * must be booked 24 hours in advance").
     */
    private String bookingRules;

    /** Current availability status of the resource. */
    private ResourceStatus status;

    /** Classifies which kind of resource this is. */
    private ResourceType resourceType;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor required by serialisation and
     * JavaFX property-binding frameworks.
     */
    public CampusResource() {
    }

    // -------------------------------------------------------------------------
    // Identifiable
    // -------------------------------------------------------------------------

    /**
     * Returns this resource's unique ID (delegates to {@link #getResourceId()}).
     *
     * @return the resource ID string, e.g. {@code "RES001"}
     */
    @Override
    public String getId() {
        return resourceId;
    }

    /**
     * Parameterized constructor that initialises all core fields.
     *
     * @param resourceId   unique system-generated resource ID
     * @param resourceName human-readable name
     * @param location     building and room/floor description
     * @param capacity     maximum capacity
     * @param bookingRules free-text usage/booking policies
     * @param status       current {@link ResourceStatus}
     * @param resourceType classification {@link ResourceType}
     */
    public CampusResource(String resourceId,
                          String resourceName,
                          String location,
                          int capacity,
                          String bookingRules,
                          ResourceStatus status,
                          ResourceType resourceType) {
        this.resourceId   = resourceId;
        this.resourceName = resourceName;
        this.location     = location;
        this.capacity     = capacity;
        this.bookingRules = bookingRules;
        this.status       = status;
        this.resourceType = resourceType;
    }

    // -------------------------------------------------------------------------
    // Placeholder methods (Phase 3 – implemented in ResourceService)
    // -------------------------------------------------------------------------

    /**
     * Checks whether this resource is currently available for booking.
     *
     * <p>Will be implemented in Phase 3 via {@code ResourceService}.</p>
     *
     * @return {@code true} if the resource status is {@link ResourceStatus#AVAILABLE}
     * @throws UnsupportedOperationException always – not yet implemented
     */
    public boolean isAvailable() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Prints or returns a formatted summary of this resource's details.
     *
     * <p>Will be implemented in Phase 3.</p>
     *
     * @throws UnsupportedOperationException always – not yet implemented
     */
    public void displayDetails() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    /**
     * Returns the unique resource ID.
     *
     * @return the resource ID string, e.g. {@code "RES-0001"}
     */
    public String getResourceId() {
        return resourceId;
    }

    /**
     * Returns the human-readable resource name.
     *
     * @return the resource name
     */
    public String getResourceName() {
        return resourceName;
    }

    /**
     * Returns the building and room/floor location description.
     *
     * @return the location string
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns the maximum capacity of the resource.
     *
     * @return the capacity value
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns the booking rules / usage policies for this resource.
     *
     * @return the booking rules string
     */
    public String getBookingRules() {
        return bookingRules;
    }

    /**
     * Returns the current {@link ResourceStatus} of this resource.
     *
     * @return the status
     */
    public ResourceStatus getStatus() {
        return status;
    }

    /**
     * Returns the {@link ResourceType} classification of this resource.
     *
     * @return the resource type
     */
    public ResourceType getResourceType() {
        return resourceType;
    }

    // -------------------------------------------------------------------------
    // Setters
    // -------------------------------------------------------------------------

    /**
     * Sets the unique resource ID.
     *
     * @param resourceId the new resource ID
     */
    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    /**
     * Sets the human-readable resource name.
     *
     * @param resourceName the new resource name
     */
    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    /**
     * Sets the location description.
     *
     * @param location the new location string
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Sets the maximum capacity.
     *
     * @param capacity the new capacity value
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Sets the booking rules / usage policies.
     *
     * @param bookingRules the new booking rules string
     */
    public void setBookingRules(String bookingRules) {
        this.bookingRules = bookingRules;
    }

    /**
     * Sets the current {@link ResourceStatus}.
     *
     * @param status the new status
     */
    public void setStatus(ResourceStatus status) {
        this.status = status;
    }

    /**
     * Sets the {@link ResourceType} classification.
     *
     * @param resourceType the new resource type
     */
    public void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this resource.
     *
     * @return a formatted string containing the resource's core fields
     */
    @Override
    public String toString() {
        return "CampusResource{" +
                "resourceId='"   + resourceId   + '\'' +
                ", resourceName='" + resourceName + '\'' +
                ", location='"   + location     + '\'' +
                ", capacity="    + capacity     +
                ", status="      + status       +
                ", resourceType=" + resourceType +
                '}';
    }
}

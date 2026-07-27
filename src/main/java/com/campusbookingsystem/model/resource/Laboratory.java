package com.campusbookingsystem.model.resource;

import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.enums.ResourceType;

/**
 * Represents a laboratory campus resource.
 *
 * <p>A laboratory is a specialist room equipped with computers or scientific
 * apparatus.  In addition to the base fields inherited from
 * {@link CampusResource}, a laboratory tracks the number of workstations
 * or computers available.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public class Laboratory extends CampusResource {

    // -------------------------------------------------------------------------
    // Laboratory-specific field
    // -------------------------------------------------------------------------

    /**
     * The number of computer workstations (or scientific workstations)
     * available in the laboratory.
     */
    private int numberOfComputers;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor.
     * Sets the inherited resource type to {@link ResourceType#LABORATORY}.
     */
    public Laboratory() {
        super();
        setResourceType(ResourceType.LABORATORY);
    }

    /**
     * Parameterized constructor that delegates to {@link CampusResource} and
     * enforces the {@link ResourceType#LABORATORY} resource type.
     *
     * @param resourceId    unique system-generated resource ID
     * @param resourceName  human-readable laboratory name
     * @param location      building and room/floor description
     * @param capacity      maximum number of occupants
     * @param bookingRules  free-text usage/booking policies
     * @param status        current {@link ResourceStatus}
     * @param numberOfComputers number of computer workstations in the lab
     */
    public Laboratory(String resourceId,
                      String resourceName,
                      String location,
                      int capacity,
                      String bookingRules,
                      ResourceStatus status,
                      int numberOfComputers) {
        super(resourceId, resourceName, location, capacity, bookingRules,
              status, ResourceType.LABORATORY);
        this.numberOfComputers = numberOfComputers;
    }

    // -------------------------------------------------------------------------
    // Getter / Setter
    // -------------------------------------------------------------------------

    /**
     * Returns the number of computer workstations in the laboratory.
     *
     * @return the computer count
     */
    public int getNumberOfComputers() {
        return numberOfComputers;
    }

    /**
     * Sets the number of computer workstations in the laboratory.
     *
     * @param numberOfComputers the new computer count
     */
    public void setNumberOfComputers(int numberOfComputers) {
        this.numberOfComputers = numberOfComputers;
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this laboratory.
     *
     * @return a formatted string including all inherited and own fields
     */
    @Override
    public String toString() {
        return "Laboratory{" +
                "resourceId='"     + getResourceId()   + '\'' +
                ", resourceName='" + getResourceName() + '\'' +
                ", location='"     + getLocation()     + '\'' +
                ", capacity="      + getCapacity()     +
                ", status="        + getStatus()       +
                ", resourceType="  + getResourceType() +
                ", numberOfComputers=" + numberOfComputers     +
                '}';
    }
}

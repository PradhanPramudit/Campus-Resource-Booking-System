package com.campusbookingsystem.model.resource;

import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.enums.ResourceType;

/**
 * Represents a portable or fixed piece of campus equipment.
 *
 * <p>Equipment items (e.g. projectors, cameras, tripods, microphones) can be
 * booked independently of a room.  In addition to the base fields inherited
 * from {@link CampusResource}, an equipment item carries a category label
 * describing the class of equipment.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public class Equipment extends CampusResource {

    // -------------------------------------------------------------------------
    // Equipment-specific field
    // -------------------------------------------------------------------------

    /**
     * A short label classifying the type of equipment, e.g.
     * {@code "Audio/Visual"}, {@code "Camera"}, {@code "Projector"}.
     */
    private String equipmentCategory;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor.
     * Sets the inherited resource type to {@link ResourceType#EQUIPMENT}.
     */
    public Equipment() {
        super();
        setResourceType(ResourceType.EQUIPMENT);
    }

    /**
     * Parameterized constructor that delegates to {@link CampusResource} and
     * enforces the {@link ResourceType#EQUIPMENT} resource type.
     *
     * @param resourceId        unique system-generated resource ID
     * @param resourceName      human-readable equipment name
     * @param location          current storage or home location
     * @param capacity          quantity available (1 for single items)
     * @param bookingRules      free-text usage/booking policies
     * @param status            current {@link ResourceStatus}
     * @param equipmentCategory short category label
     */
    public Equipment(String resourceId,
                     String resourceName,
                     String location,
                     int capacity,
                     String bookingRules,
                     ResourceStatus status,
                     String equipmentCategory) {
        super(resourceId, resourceName, location, capacity, bookingRules,
              status, ResourceType.EQUIPMENT);
        this.equipmentCategory = equipmentCategory;
    }

    // -------------------------------------------------------------------------
    // Getter / Setter
    // -------------------------------------------------------------------------

    /**
     * Returns the equipment category label.
     *
     * @return the category string, e.g. {@code "Camera"}
     */
    public String getEquipmentCategory() {
        return equipmentCategory;
    }

    /**
     * Sets the equipment category label.
     *
     * @param equipmentCategory the new category string
     */
    public void setEquipmentCategory(String equipmentCategory) {
        this.equipmentCategory = equipmentCategory;
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this equipment item.
     *
     * @return a formatted string including all inherited and own fields
     */
    @Override
    public String toString() {
        return "Equipment{" +
                "resourceId='"         + getResourceId()    + '\'' +
                ", resourceName='"     + getResourceName()  + '\'' +
                ", location='"         + getLocation()      + '\'' +
                ", capacity="          + getCapacity()      +
                ", status="            + getStatus()        +
                ", resourceType="      + getResourceType()  +
                ", equipmentCategory='" + equipmentCategory + '\'' +
                '}';
    }
}

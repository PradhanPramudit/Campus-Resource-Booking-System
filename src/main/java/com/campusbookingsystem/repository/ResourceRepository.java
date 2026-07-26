package com.campusbookingsystem.repository;

import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.enums.ResourceType;
import com.campusbookingsystem.model.resource.CampusResource;
import com.campusbookingsystem.model.resource.Equipment;
import com.campusbookingsystem.model.resource.EventSpace;
import com.campusbookingsystem.model.resource.Laboratory;
import com.campusbookingsystem.model.resource.StudyRoom;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.IDGenerator;

import java.util.List;

/**
 * Repository for persisting and retrieving {@link CampusResource} entities.
 *
 * <p>Supports all four concrete resource types by storing the
 * {@link ResourceType} as a discriminator column and a single
 * {@code extraField} column whose meaning varies by type:
 * <ul>
 *   <li>{@link StudyRoom}  – {@code extraField} = {@code hasProjector} (boolean string)</li>
 *   <li>{@link Laboratory} – {@code extraField} = {@code computerCount} (int string)</li>
 *   <li>{@link Equipment}  – {@code extraField} = {@code equipmentCategory} (string)</li>
 *   <li>{@link EventSpace} – {@code extraField} = {@code stageAvailable} (boolean string)</li>
 * </ul>
 * </p>
 *
 * <p>CSV format ({@value Constants#RESOURCES_FILE}):
 * {@code resourceId,resourceName,resourceType,location,capacity,status,bookingRules,extraField}</p>
 *
 * @author  IIMS Development Team
 * @version 4.0-SNAPSHOT (Phase 4B)
 */
public class ResourceRepository extends BaseRepository<CampusResource> {

    // -------------------------------------------------------------------------
    // Column indices
    // -------------------------------------------------------------------------

    private static final int COL_RESOURCE_ID   = 0;
    private static final int COL_RESOURCE_NAME = 1;
    private static final int COL_RESOURCE_TYPE = 2;
    private static final int COL_LOCATION      = 3;
    private static final int COL_CAPACITY      = 4;
    private static final int COL_STATUS        = 5;
    private static final int COL_BOOKING_RULES = 6;
    private static final int COL_EXTRA_FIELD   = 7;

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /**
     * Creates a {@code ResourceRepository} backed by {@link Constants#RESOURCES_FILE}.
     */
    public ResourceRepository() {
        super(Constants.RESOURCES_FILE);
    }

    // -------------------------------------------------------------------------
    // Mapping
    // -------------------------------------------------------------------------

    /**
     * Maps a CSV row to the appropriate {@link CampusResource} subclass based
     * on the {@code resourceType} discriminator column.
     *
     * @param row the CSV row fields
     * @return the mapped concrete {@link CampusResource}
     * @throws IllegalArgumentException if the resource type is unrecognised
     */
    @Override
    protected CampusResource mapToEntity(String[] row) {
        String       resourceId   = row[COL_RESOURCE_ID];
        String       resourceName = row[COL_RESOURCE_NAME];
        ResourceType type         = ResourceType.valueOf(row[COL_RESOURCE_TYPE].trim().toUpperCase());
        String       location     = row[COL_LOCATION];
        int          capacity     = parseIntSafe(row[COL_CAPACITY]);
        ResourceStatus status     = ResourceStatus.valueOf(row[COL_STATUS].trim().toUpperCase());
        String       bookingRules = row[COL_BOOKING_RULES];
        String       extraField   = row.length > COL_EXTRA_FIELD ? row[COL_EXTRA_FIELD] : "";

        return switch (type) {
            case STUDY_ROOM  -> new StudyRoom(resourceId, resourceName, location, capacity,
                                              bookingRules, status,
                                              Boolean.parseBoolean(extraField));
            case LABORATORY  -> new Laboratory(resourceId, resourceName, location, capacity,
                                               bookingRules, status,
                                               parseIntSafe(extraField));
            case EQUIPMENT   -> new Equipment(resourceId, resourceName, location, capacity,
                                              bookingRules, status, extraField);
            case EVENT_SPACE -> new EventSpace(resourceId, resourceName, location, capacity,
                                              bookingRules, status,
                                              Boolean.parseBoolean(extraField));
        };
    }

    /**
     * Converts a {@link CampusResource} (any subclass) to a CSV row.
     * The subclass-specific field is written to the {@code extraField} column.
     *
     * @param entity the resource to serialise; must not be {@code null}
     * @return a string array matching {@link #getHeader()} column order
     */
    @Override
    protected String[] mapToRow(CampusResource entity) {
        String extraField = resolveExtraField(entity);
        return new String[]{
            entity.getResourceId(),
            entity.getResourceName()  != null ? entity.getResourceName()         : "",
            entity.getResourceType()  != null ? entity.getResourceType().name()  : "",
            entity.getLocation()      != null ? entity.getLocation()              : "",
            String.valueOf(entity.getCapacity()),
            entity.getStatus()        != null ? entity.getStatus().name()         : "",
            entity.getBookingRules()  != null ? entity.getBookingRules()          : "",
            extraField
        };
    }

    /**
     * Returns the CSV header for the resources data file.
     *
     * @return an 8-element header array
     */
    @Override
    protected String[] getHeader() {
        return new String[]{
            "resourceId", "resourceName", "resourceType",
            "location", "capacity", "status", "bookingRules", "extraField"
        };
    }

    // -------------------------------------------------------------------------
    // ID synchronisation
    // -------------------------------------------------------------------------

    /**
     * Seeds the {@link IDGenerator} resource counter with the highest
     * numeric suffix found among loaded resource IDs.
     *
     * @param entities the resources loaded from the CSV file
     */
    @Override
    protected void syncIdCounter(List<CampusResource> entities) {
        int max = entities.stream()
                .mapToInt(r -> extractNumericSuffix(r.getResourceId(), "RES"))
                .max()
                .orElse(0);
        IDGenerator.seedResourceCounter(max);
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Returns the subclass-specific field value for the {@code extraField} column.
     *
     * @param entity the resource; must not be {@code null}
     * @return the string representation of the subclass-specific field
     */
    private static String resolveExtraField(CampusResource entity) {
        if (entity instanceof StudyRoom sr) {
            return String.valueOf(sr.isHasProjector());
        } else if (entity instanceof Laboratory lab) {
            return String.valueOf(lab.getComputerCount());
        } else if (entity instanceof Equipment eq) {
            return eq.getEquipmentCategory() != null ? eq.getEquipmentCategory() : "";
        } else if (entity instanceof EventSpace es) {
            return String.valueOf(es.isStageAvailable());
        }
        return "";
    }

    /**
     * Safely parses an integer from a string, returning {@code 0} on failure.
     *
     * @param value the string to parse
     * @return the parsed integer, or {@code 0} if parsing fails
     */
    private static int parseIntSafe(String value) {
        if (value == null || value.isBlank()) {
            return 0;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }

    /**
     * Parses the numeric suffix from a prefixed ID string.
     *
     * @param id     the full ID string (e.g. {@code "RES007"})
     * @param prefix the prefix to strip (e.g. {@code "RES"})
     * @return the numeric value, or {@code 0} if parsing fails
     */
    private static int extractNumericSuffix(String id, String prefix) {
        if (id != null && id.startsWith(prefix)) {
            try {
                return Integer.parseInt(id.substring(prefix.length()));
            } catch (NumberFormatException ignored) { }
        }
        return 0;
    }
}

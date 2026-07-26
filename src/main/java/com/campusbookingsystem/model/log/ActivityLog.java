package com.campusbookingsystem.model.log;

import com.campusbookingsystem.model.Identifiable;
import java.time.LocalDateTime;

/**
 * Represents a single entry in the system's activity audit log.
 *
 * <p>Every significant user action (login, logout, booking creation, resource
 * update, etc.) is recorded as an {@code ActivityLog} entry for traceability
 * and administrative review.  Log entries are written by the service layer
 * (Phase 3); this class is a plain data object only.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public class ActivityLog implements Identifiable {

    // -------------------------------------------------------------------------
    // Fields
    // -------------------------------------------------------------------------

    /** Unique system-generated identifier for this log entry, e.g. {@code "LOG-0001"}. */
    private String logId;

    /** The ID of the user who performed the logged action. */
    private String userId;

    /**
     * A short description of the action that was performed,
     * e.g. {@code "USER_LOGIN"}, {@code "BOOKING_CREATED"}.
     */
    private String activity;

    /** The exact date and time at which the action occurred. */
    private LocalDateTime timestamp;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor required by serialisation and JavaFX
     * property-binding frameworks.
     */
    public ActivityLog() {
    }

    // -------------------------------------------------------------------------
    // Identifiable
    // -------------------------------------------------------------------------

    /**
     * Returns this log entry's unique ID (delegates to {@link #getLogId()}).
     *
     * @return the log ID string, e.g. {@code "LOG001"}
     */
    @Override
    public String getId() {
        return logId;
    }

    /**
     * Parameterized constructor that initialises all log fields.
     *
     * @param logId     unique system-generated log entry ID
     * @param userId    the ID of the user who performed the action
     * @param activity  short description of the action
     * @param timestamp the exact date-time the action occurred
     */
    public ActivityLog(String logId,
                       String userId,
                       String activity,
                       LocalDateTime timestamp) {
        this.logId     = logId;
        this.userId    = userId;
        this.activity  = activity;
        this.timestamp = timestamp;
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    /**
     * Returns the unique log entry ID.
     *
     * @return the log ID string, e.g. {@code "LOG-0001"}
     */
    public String getLogId() {
        return logId;
    }

    /**
     * Returns the ID of the user associated with this log entry.
     *
     * @return the user ID string
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Returns the activity description for this log entry.
     *
     * @return the activity string, e.g. {@code "USER_LOGIN"}
     */
    public String getActivity() {
        return activity;
    }

    /**
     * Returns the timestamp of when the action occurred.
     *
     * @return the {@link LocalDateTime} timestamp
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // -------------------------------------------------------------------------
    // Setters
    // -------------------------------------------------------------------------

    /**
     * Sets the unique log entry ID.
     *
     * @param logId the new log entry ID
     */
    public void setLogId(String logId) {
        this.logId = logId;
    }

    /**
     * Sets the ID of the user associated with this log entry.
     *
     * @param userId the new user ID
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }

    /**
     * Sets the activity description.
     *
     * @param activity the new activity description string
     */
    public void setActivity(String activity) {
        this.activity = activity;
    }

    /**
     * Sets the timestamp of when the action occurred.
     *
     * @param timestamp the new {@link LocalDateTime} timestamp
     */
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this activity log entry.
     *
     * @return a formatted string containing all log fields
     */
    @Override
    public String toString() {
        return "ActivityLog{" +
                "logId='"      + logId     + '\'' +
                ", userId='"   + userId    + '\'' +
                ", activity='" + activity  + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}

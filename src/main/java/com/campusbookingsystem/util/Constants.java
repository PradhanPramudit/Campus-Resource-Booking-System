package com.campusbookingsystem.util;

/**
 * Central repository of application-wide constant values.
 *
 * <p>Constants are grouped into nested, non-instantiable inner classes by
 * category so that usage sites are self-documenting
 * (e.g. {@code Constants.Files.USERS_FILE}).</p>
 *
 * @author  IIMS Development Team
 * @version 3.0-SNAPSHOT (Phase 3)
 */
public final class Constants {

    private Constants() {
        throw new UnsupportedOperationException("Constants is a utility class and cannot be instantiated.");
    }

    // =========================================================================
    // Application metadata
    // =========================================================================

    /** Human-readable application name shown in window titles. */
    public static final String APP_NAME    = "IIMS UniVerse";

    /** Current application version string. */
    public static final String APP_VERSION = "3.0-SNAPSHOT";

    // =========================================================================
    // Date / Time format patterns
    // =========================================================================

    /** Date format pattern used throughout the application: {@code dd/MM/yyyy}. */
    public static final String DATE_PATTERN      = "dd/MM/yyyy";

    /** Time format pattern used throughout the application: {@code HH:mm}. */
    public static final String TIME_PATTERN      = "HH:mm";

    /** Date-time format pattern: {@code dd/MM/yyyy HH:mm}. */
    public static final String DATE_TIME_PATTERN = "dd/MM/yyyy HH:mm";

    // =========================================================================
    // CSV data-file paths (relative to src/main/resources/data/)
    // =========================================================================

    /** Relative path to the users CSV data file. */
    public static final String USERS_FILE        = "data/users.csv";

    /** Relative path to the resources CSV data file. */
    public static final String RESOURCES_FILE    = "data/resources.csv";

    /** Relative path to the bookings CSV data file. */
    public static final String BOOKINGS_FILE     = "data/bookings.csv";

    /** Relative path to the activity-log CSV data file. */
    public static final String ACTIVITY_LOG_FILE = "data/activity_logs.csv";

    // =========================================================================
    // CSV column separators & encoding
    // =========================================================================

    /** The character used to separate fields in CSV files. */
    public static final String CSV_DELIMITER = ",";

    /** The character encoding used when reading and writing CSV files. */
    public static final String FILE_ENCODING = "UTF-8";

    // =========================================================================
    // FXML scene paths (relative to the classpath root)
    // =========================================================================

    /** Nested class grouping FXML file path constants. */
    public static final class Scenes {
        private Scenes() {}

        public static final String LOGIN              = "fxml/Login.fxml";
        public static final String STUDENT_DASHBOARD  = "fxml/student_dashboard.fxml";
        public static final String STAFF_DASHBOARD    = "fxml/staff_dashboard.fxml";
        public static final String ADMIN_DASHBOARD    = "fxml/admin_dashboard.fxml";
        public static final String BOOKING            = "fxml/booking.fxml";
        public static final String RESOURCE           = "fxml/resource.fxml";
        public static final String USER_MANAGEMENT    = "fxml/user_management.fxml";
    }

    // =========================================================================
    // User roles  (mirrors Role enum – kept here for FXML/CSV convenience)
    // =========================================================================

    /** Nested class grouping user-role string constants. */
    public static final class Roles {
        private Roles() {}

        public static final String STUDENT = "STUDENT";
        public static final String STAFF   = "STAFF";
        public static final String ADMIN   = "ADMIN";
    }

    // =========================================================================
    // Booking status values (mirrors BookingStatus enum)
    // =========================================================================

    /** Nested class grouping booking-status string constants. */
    public static final class BookingStatus {
        private BookingStatus() {}

        public static final String PENDING   = "PENDING";
        public static final String APPROVED  = "APPROVED";
        public static final String REJECTED  = "REJECTED";
        public static final String CANCELLED = "CANCELLED";
        public static final String COMPLETED = "COMPLETED";
    }

    // =========================================================================
    // Resource status values (mirrors ResourceStatus enum)
    // =========================================================================

    /** Nested class grouping resource-status string constants. */
    public static final class ResourceStatus {
        private ResourceStatus() {}

        public static final String AVAILABLE   = "AVAILABLE";
        public static final String RESERVED    = "RESERVED";
        public static final String BOOKED      = "BOOKED";
        public static final String MAINTENANCE = "MAINTENANCE";
    }

    // =========================================================================
    // UI defaults
    // =========================================================================

    /** Nested class grouping UI dimension constants. */
    public static final class UI {
        private UI() {}

        public static final double DEFAULT_WIDTH  = 1280.0;
        public static final double DEFAULT_HEIGHT = 720.0;
        public static final double MIN_WIDTH      = 800.0;
        public static final double MIN_HEIGHT     = 600.0;
    }
}

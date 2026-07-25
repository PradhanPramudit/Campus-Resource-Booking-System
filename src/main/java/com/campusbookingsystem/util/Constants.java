package com.campusbookingsystem.util;

/**
 * Central repository of application-wide constant values.
 *
 * <p>Constants are organised into nested, non-instantiable inner classes by
 * category so that usage sites are self-documenting
 * (e.g. {@code Constants.Roles.STUDENT}).</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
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
    public static final String APP_VERSION = "1.0-SNAPSHOT";

    // =========================================================================
    // File paths (relative to the resources root)
    // =========================================================================

    /** Groups CSV data-file path constants. */
    public static final class DataFiles {
        private DataFiles() {}

        public static final String USERS         = "data/users.csv";
        public static final String RESOURCES     = "data/resources.csv";
        public static final String BOOKINGS      = "data/bookings.csv";
        public static final String ACTIVITY_LOGS = "data/activity_logs.csv";
    }

    // =========================================================================
    // FXML scene paths (relative to /com/campusbookingsystem/)
    // =========================================================================

    /** Groups FXML file path constants. */
    public static final class Scenes {
        private Scenes() {}

        public static final String LOGIN             = "fxml/Login.fxml";
        public static final String STUDENT_DASHBOARD = "fxml/student_dashboard.fxml";
        public static final String STAFF_DASHBOARD   = "fxml/staff_dashboard.fxml";
        public static final String ADMIN_DASHBOARD   = "fxml/admin_dashboard.fxml";
        public static final String BOOKING           = "fxml/booking.fxml";
        public static final String RESOURCE          = "fxml/resource.fxml";
        public static final String USER_MANAGEMENT   = "fxml/user_management.fxml";
    }

    // =========================================================================
    // User roles
    // =========================================================================

    /** Groups user-role string constants. */
    public static final class Roles {
        private Roles() {}

        public static final String STUDENT = "STUDENT";
        public static final String STAFF   = "STAFF";
        public static final String ADMIN   = "ADMIN";
    }

    // =========================================================================
    // Booking status values
    // =========================================================================

    /** Groups booking-status string constants. */
    public static final class BookingStatus {
        private BookingStatus() {}

        public static final String PENDING   = "PENDING";
        public static final String CONFIRMED = "CONFIRMED";
        public static final String CANCELLED = "CANCELLED";
        public static final String COMPLETED = "COMPLETED";
    }

    // =========================================================================
    // UI defaults
    // =========================================================================

    /** Groups UI dimension constants. */
    public static final class UI {
        private UI() {}

        public static final double DEFAULT_WIDTH  = 1280.0;
        public static final double DEFAULT_HEIGHT = 720.0;
        public static final double MIN_WIDTH      = 800.0;
        public static final double MIN_HEIGHT     = 600.0;
    }
}

package com.campusbookingsystem.service;

import com.campusbookingsystem.exception.FileStorageException;
import com.campusbookingsystem.model.enums.Role;
import com.campusbookingsystem.model.user.Admin;
import com.campusbookingsystem.model.user.Staff;
import com.campusbookingsystem.model.user.Student;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.repository.UserRepository;
import com.campusbookingsystem.util.IDGenerator;
import com.campusbookingsystem.util.PasswordEncoder;

import java.util.List;

/**
 * Responsible for seeding the application's data store with default users
 * when the CSV files are empty or missing.
 *
 * <p>Called once from {@code CampusBookingApplication.start()} before the
 * login screen is shown.</p>
 *
 * <p>Default accounts created (SHA-256 encoded passwords):
 * <ul>
 *   <li>Admin  – username {@code admin},   password {@code admin123}</li>
 *   <li>Student – username {@code student}, password {@code student123}</li>
 *   <li>Staff  – username {@code staff},   password {@code staff123}</li>
 * </ul>
 * </p>
 *
 * @author  IIMS Development Team
 * @version 5.0-SNAPSHOT (Phase 5)
 */
public class DataInitializerService {

    private final UserRepository userRepository;

    /** Default admin credentials. */
    private static final String DEFAULT_ADMIN_USERNAME   = "admin";
    private static final String DEFAULT_ADMIN_PASSWORD   = "admin123";

    /** Default student credentials. */
    private static final String DEFAULT_STUDENT_USERNAME = "student";
    private static final String DEFAULT_STUDENT_PASSWORD = "student123";

    /** Default staff credentials. */
    private static final String DEFAULT_STAFF_USERNAME   = "staff";
    private static final String DEFAULT_STAFF_PASSWORD   = "staff123";

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    public DataInitializerService() {
        this.userRepository = new UserRepository();
    }

    // -------------------------------------------------------------------------
    // Public API
    // -------------------------------------------------------------------------

    /**
     * Seeds the default admin, student, and staff accounts into the users CSV
     * file if no users currently exist.
     *
     * <p>Existing records are never modified or duplicated.</p>
     *
     * @throws FileStorageException if the users file cannot be read or written
     */
    public void seedDefaultUsers() throws FileStorageException {
        List<User> existing = userRepository.findAll();

        if (!existing.isEmpty()) {
            return; // users already exist – skip seeding
        }

        User admin = new Admin(
                IDGenerator.generateUserId(),
                DEFAULT_ADMIN_USERNAME,
                PasswordEncoder.encode(DEFAULT_ADMIN_PASSWORD),
                "System Administrator",
                "admin@iims.edu"
        );

        User student = new Student(
                IDGenerator.generateUserId(),
                DEFAULT_STUDENT_USERNAME,
                PasswordEncoder.encode(DEFAULT_STUDENT_PASSWORD),
                "John Smith",
                "john.smith@iims.edu"
        );

        User staff = new Staff(
                IDGenerator.generateUserId(),
                DEFAULT_STAFF_USERNAME,
                PasswordEncoder.encode(DEFAULT_STAFF_PASSWORD),
                "Dr. Sarah Johnson",
                "sarah.johnson@iims.edu"
        );

        userRepository.saveAll(List.of(admin, student, staff));
    }
}

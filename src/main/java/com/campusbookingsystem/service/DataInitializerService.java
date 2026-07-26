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

    /**
     * Seeds realistic sample resources into the resources CSV file if no resources exist.
     * Contains 4 Study Rooms, 3 Laboratories, 5 Equipment, and 2 Event Spaces.
     *
     * @throws FileStorageException if the resources file cannot be read or written
     */
    public void seedDefaultResources() throws FileStorageException {
        com.campusbookingsystem.repository.ResourceRepository resourceRepository = new com.campusbookingsystem.repository.ResourceRepository();
        List<com.campusbookingsystem.model.resource.CampusResource> existing = resourceRepository.findAll();

        if (!existing.isEmpty()) {
            return; // resources already exist – skip seeding
        }

        List<com.campusbookingsystem.model.resource.CampusResource> samples = List.of(
            // 4 Study Rooms
            new com.campusbookingsystem.model.resource.StudyRoom(IDGenerator.generateResourceId(), "Library Study Room A", "Main Library 2nd Floor", 4, "No food or drink", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, true),
            new com.campusbookingsystem.model.resource.StudyRoom(IDGenerator.generateResourceId(), "Library Study Room B", "Main Library 2nd Floor", 6, "No food or drink", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, true),
            new com.campusbookingsystem.model.resource.StudyRoom(IDGenerator.generateResourceId(), "Quiet Zone Room 1", "Student Union", 2, "Absolute silence required", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, false),
            new com.campusbookingsystem.model.resource.StudyRoom(IDGenerator.generateResourceId(), "Group Collab Room", "Engineering Building", 8, "Bookings max 2 hours", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, true),
            
            // 3 Laboratories
            new com.campusbookingsystem.model.resource.Laboratory(IDGenerator.generateResourceId(), "Computer Lab 1", "IT Building Floor 1", 30, "No food, save work to network drive", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, 30),
            new com.campusbookingsystem.model.resource.Laboratory(IDGenerator.generateResourceId(), "Networking Lab", "IT Building Floor 2", 20, "Authorized personnel only", com.campusbookingsystem.model.enums.ResourceStatus.MAINTENANCE, 20),
            new com.campusbookingsystem.model.resource.Laboratory(IDGenerator.generateResourceId(), "Physics Lab", "Science Block", 25, "Safety goggles required", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, 0),
            
            // 5 Equipment
            new com.campusbookingsystem.model.resource.Equipment(IDGenerator.generateResourceId(), "Projector #1", "AV Room", 1, "Return by 5 PM", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, "Projector"),
            new com.campusbookingsystem.model.resource.Equipment(IDGenerator.generateResourceId(), "Projector #2", "AV Room", 1, "Return by 5 PM", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, "Projector"),
            new com.campusbookingsystem.model.resource.Equipment(IDGenerator.generateResourceId(), "DSLR Camera", "Media Center", 1, "Lens cap must be on when returning", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, "Camera"),
            new com.campusbookingsystem.model.resource.Equipment(IDGenerator.generateResourceId(), "Tripod", "Media Center", 1, "Fold completely", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, "Camera Accessory"),
            new com.campusbookingsystem.model.resource.Equipment(IDGenerator.generateResourceId(), "Wireless Microphone Kit", "AV Room", 1, "Recharge batteries after use", com.campusbookingsystem.model.enums.ResourceStatus.MAINTENANCE, "Audio"),
            
            // 2 Event Spaces
            new com.campusbookingsystem.model.resource.EventSpace(IDGenerator.generateResourceId(), "Main Auditorium", "Campus Center", 200, "Event approval required 2 weeks prior", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, true),
            new com.campusbookingsystem.model.resource.EventSpace(IDGenerator.generateResourceId(), "Seminar Hall A", "Business School", 80, "No outside catering", com.campusbookingsystem.model.enums.ResourceStatus.AVAILABLE, false)
        );

        resourceRepository.saveAll(samples);
    }
}

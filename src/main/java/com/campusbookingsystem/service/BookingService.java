package com.campusbookingsystem.service;

import com.campusbookingsystem.exception.DuplicateBookingException;
import com.campusbookingsystem.exception.FileStorageException;
import com.campusbookingsystem.exception.InvalidBookingDurationException;
import com.campusbookingsystem.exception.ResourceUnavailableException;
import com.campusbookingsystem.exception.UnauthorizedAccessException;
import com.campusbookingsystem.model.booking.Booking;
import com.campusbookingsystem.model.enums.BookingStatus;
import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.log.ActivityLog;
import com.campusbookingsystem.model.resource.CampusResource;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.repository.ActivityLogRepository;
import com.campusbookingsystem.repository.BookingRepository;
import com.campusbookingsystem.repository.ResourceRepository;
import com.campusbookingsystem.util.IDGenerator;
import com.campusbookingsystem.util.SessionManager;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service responsible for managing resource bookings.
 *
 * <p>Enforces business rules regarding overlap, availability, and permissions.
 * Also logs relevant activities to the {@link ActivityLogRepository}.</p>
 *
 * @author  IIMS Development Team
 * @version 6.0-SNAPSHOT (Phase 6)
 */
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ResourceRepository resourceRepository;
    private final ActivityLogRepository activityLogRepository;
    private final com.campusbookingsystem.repository.UserRepository userRepository;

    public BookingService() {
        this.bookingRepository = new BookingRepository();
        this.resourceRepository = new ResourceRepository();
        this.activityLogRepository = new ActivityLogRepository();
        this.userRepository = new com.campusbookingsystem.repository.UserRepository();
    }

    /**
     * Creates a new booking if all validation rules pass.
     *
     * @param user     the user making the booking
     * @param resource the requested resource
     * @param date     the date of the booking
     * @param start    the start time
     * @param end      the end time
     * @param notes    optional notes
     * @throws FileStorageException if the data files cannot be read/written
     * @throws Exception if validation fails (throws specific domain exceptions)
     */
    public void createBooking(User user, CampusResource resource, LocalDate date, LocalTime start, LocalTime end, String notes)
            throws Exception {
        
        validateBooking(user, resource, date, start, end);

        String bookingId = IDGenerator.generateBookingId();
        Booking newBooking = new Booking(bookingId, user, resource, date, start, end, BookingStatus.PENDING, notes);

        bookingRepository.append(newBooking);

        logActivity(user, "Created booking " + bookingId + " for resource " + resource.getResourceId());
    }

    /**
     * Cancels an existing pending booking that belongs to the given user.
     *
     * @param bookingId the ID of the booking to cancel
     * @param user      the user requesting cancellation
     * @throws FileStorageException if the data files cannot be read/written
     * @throws IllegalArgumentException if the booking is not found or cannot be cancelled
     */
    public void cancelBooking(String bookingId, User user) throws FileStorageException {
        if (user == null) {
            throw new IllegalArgumentException("User must be logged in to cancel a booking.");
        }

        List<Booking> allBookings = bookingRepository.findAll();
        Booking target = null;

        for (Booking b : allBookings) {
            if (b.getBookingId().equals(bookingId)) {
                target = b;
                break;
            }
        }

        if (target == null) {
            throw new IllegalArgumentException("Booking not found.");
        }

        if (!target.getUser().getUserId().equals(user.getUserId())) {
            throw new IllegalArgumentException("You can only cancel your own bookings.");
        }

        if (target.getStatus() != BookingStatus.PENDING) {
            throw new IllegalArgumentException("Only PENDING bookings can be cancelled.");
        }

        // Update status and save
        target.setStatus(BookingStatus.CANCELLED);
        bookingRepository.saveAll(allBookings);

        logActivity(user, "Cancelled booking " + bookingId);
    }

    /**
     * Cancels any booking, overriding user restrictions (for Admin).
     *
     * @param bookingId the ID of the booking to cancel
     * @param staffUser the admin/staff user requesting cancellation
     * @throws FileStorageException if the data files cannot be read/written
     * @throws IllegalArgumentException if the booking is not found or cannot be cancelled
     */
    public void adminCancelBooking(String bookingId, User staffUser) throws FileStorageException {
        if (staffUser == null) {
            throw new IllegalArgumentException("Staff user must be logged in.");
        }
        List<Booking> allBookings = bookingRepository.findAll();
        Booking target = null;
        for (Booking b : allBookings) {
            if (b.getBookingId().equals(bookingId)) {
                target = b;
                break;
            }
        }
        if (target == null) {
            throw new IllegalArgumentException("Booking not found.");
        }
        if (target.getStatus() != BookingStatus.PENDING && target.getStatus() != BookingStatus.APPROVED) {
            throw new IllegalArgumentException("Can only cancel PENDING or APPROVED bookings.");
        }
        target.setStatus(BookingStatus.CANCELLED);
        bookingRepository.saveAll(allBookings);
        
        // If it was APPROVED, free up the resource
        if (target.getStatus() == BookingStatus.APPROVED) {
            updateResourceStatus(target.getResource().getResourceId(), ResourceStatus.AVAILABLE);
        }

        logActivity(staffUser, "Admin cancelled booking " + bookingId);
    }

    /**
     * Retrieves all bookings belonging to a specific student, and reconnects
     * the full {@link CampusResource} object so the UI can display its details.
     *
     * @param userId the ID of the student
     * @return a list of the student's bookings
     * @throws FileStorageException if the data files cannot be read
     */
    public List<Booking> getBookingsForStudent(String userId) throws FileStorageException {
        List<Booking> allBookings = bookingRepository.findAll();
        List<CampusResource> allResources = resourceRepository.findAll();

        return allBookings.stream()
                .filter(b -> b.getUser().getUserId().equals(userId))
                .map(b -> reconnectResource(b, allResources))
                .collect(Collectors.toList());
    }

    /**
     * Retrieves the entire booking history (for admin/staff use).
     *
     * @return a list of all bookings
     * @throws FileStorageException if the data file cannot be read
     */
    public List<Booking> getBookingHistory() throws FileStorageException {
        List<Booking> allBookings = bookingRepository.findAll();
        List<CampusResource> allResources = resourceRepository.findAll();
        List<User> allUsers = userRepository.findAll();

        return allBookings.stream()
                .map(b -> reconnectResource(b, allResources))
                .map(b -> reconnectUser(b, allUsers))
                .collect(Collectors.toList());
    }

    /**
     * Approves a pending booking.
     *
     * @param bookingId the ID of the booking to approve
     * @param staffUser the staff/admin user approving it
     * @throws FileStorageException if the data files cannot be read/written
     * @throws IllegalArgumentException if the booking cannot be approved
     */
    public void approveBooking(String bookingId, User staffUser) throws FileStorageException {
        if (staffUser == null) {
            throw new IllegalArgumentException("Staff user must be logged in.");
        }
        
        List<Booking> allBookings = bookingRepository.findAll();
        Booking target = null;
        for (Booking b : allBookings) {
            if (b.getBookingId().equals(bookingId)) {
                target = b;
                break;
            }
        }
        
        if (target == null) {
            throw new IllegalArgumentException("Booking not found.");
        }
        
        if (target.getStatus() != BookingStatus.PENDING) {
            throw new IllegalArgumentException("Only PENDING bookings can be approved.");
        }
        
        target.setStatus(BookingStatus.APPROVED);
        bookingRepository.saveAll(allBookings);
        
        // Update resource status to BOOKED
        updateResourceStatus(target.getResource().getResourceId(), ResourceStatus.BOOKED);
        
        logActivity(staffUser, "Approved booking " + bookingId);
    }

    /**
     * Rejects a pending booking.
     *
     * @param bookingId the ID of the booking to reject
     * @param staffUser the staff/admin user rejecting it
     * @throws FileStorageException if the data files cannot be read/written
     * @throws IllegalArgumentException if the booking cannot be rejected
     */
    public void rejectBooking(String bookingId, User staffUser) throws FileStorageException {
        if (staffUser == null) {
            throw new IllegalArgumentException("Staff user must be logged in.");
        }
        
        List<Booking> allBookings = bookingRepository.findAll();
        Booking target = null;
        for (Booking b : allBookings) {
            if (b.getBookingId().equals(bookingId)) {
                target = b;
                break;
            }
        }
        
        if (target == null) {
            throw new IllegalArgumentException("Booking not found.");
        }
        
        if (target.getStatus() != BookingStatus.PENDING) {
            throw new IllegalArgumentException("Only PENDING bookings can be rejected.");
        }
        
        target.setStatus(BookingStatus.REJECTED);
        bookingRepository.saveAll(allBookings);
        
        // Update resource status to AVAILABLE
        updateResourceStatus(target.getResource().getResourceId(), ResourceStatus.AVAILABLE);
        
        logActivity(staffUser, "Rejected booking " + bookingId);
    }

    private void updateResourceStatus(String resourceId, ResourceStatus newStatus) throws FileStorageException {
        List<CampusResource> allResources = resourceRepository.findAll();
        for (CampusResource resource : allResources) {
            if (resource.getResourceId().equals(resourceId)) {
                resource.setStatus(newStatus);
                break;
            }
        }
        resourceRepository.saveAll(allResources);
    }

    /**
     * Validates a requested booking against all business rules.
     */
    public void validateBooking(User user, CampusResource resource, LocalDate date, LocalTime start, LocalTime end)
            throws Exception {
        
        if (user == null) {
            throw new UnauthorizedAccessException("You must be logged in to make a booking.");
        }
        if (resource == null) {
            throw new ResourceUnavailableException("Invalid resource selection.");
        }
        if (date == null || start == null || end == null) {
            throw new IllegalArgumentException("Date, start time, and end time are required.");
        }

        // 1. Date cannot be in the past
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Booking date cannot be in the past.");
        }
        // If booking for today, start time cannot be in the past
        if (date.equals(LocalDate.now()) && start.isBefore(LocalTime.now())) {
            throw new IllegalArgumentException("Booking start time cannot be in the past.");
        }

        // 2. End time must be after start time & duration positive
        if (!end.isAfter(start)) {
            throw new InvalidBookingDurationException("End time must be after start time.");
        }

        // 3. Resource must be available overall
        Optional<CampusResource> freshResource = resourceRepository.findById(resource.getResourceId());
        if (freshResource.isEmpty()) {
            throw new ResourceUnavailableException("The requested resource no longer exists.");
        }
        if (freshResource.get().getStatus() != ResourceStatus.AVAILABLE) {
            throw new ResourceUnavailableException("This resource is currently not available for booking.");
        }

        // 4. No overlapping bookings (check existing non-cancelled bookings for this resource on this date)
        List<Booking> existingBookings = bookingRepository.findAll().stream()
                .filter(b -> b.getResource().getResourceId().equals(resource.getResourceId()))
                .filter(b -> b.getBookingDate().equals(date))
                .filter(b -> b.getStatus() != BookingStatus.CANCELLED && b.getStatus() != BookingStatus.REJECTED)
                .collect(Collectors.toList());

        for (Booking existing : existingBookings) {
            // Overlap logic: (StartA < EndB) and (EndA > StartB)
            if (start.isBefore(existing.getEndTime()) && end.isAfter(existing.getStartTime())) {
                throw new DuplicateBookingException("The resource is already booked during this time period.");
            }
        }
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private void logActivity(User user, String details) {
        try {
            ActivityLog log = new ActivityLog(
                    IDGenerator.generateLogId(),
                    user.getUserId(),
                    details,
                    LocalDateTime.now()
            );
            activityLogRepository.append(log);
        } catch (FileStorageException e) {
            System.err.println("[WARN] Failed to write activity log: " + e.getMessage());
        }
    }

    private Booking reconnectResource(Booking booking, List<CampusResource> allResources) {
        String resId = booking.getResource().getResourceId();
        for (CampusResource cr : allResources) {
            if (cr.getResourceId().equals(resId)) {
                booking.setResource(cr);
                break;
            }
        }
        return booking;
    }

    private Booking reconnectUser(Booking booking, List<User> allUsers) {
        if (booking.getUser() != null) {
            String userId = booking.getUser().getUserId();
            for (User u : allUsers) {
                if (u.getUserId().equals(userId)) {
                    booking.setUser(u);
                    break;
                }
            }
        }
        return booking;
    }

    /**
     * Deletes a booking entirely from the system.
     *
     * @param bookingId the ID of the booking to delete
     * @param staffUser the staff/admin user deleting it
     * @throws FileStorageException if the data file cannot be read/written
     */
    public void deleteBooking(String bookingId, User staffUser) throws FileStorageException {
        if (staffUser == null) {
            throw new IllegalArgumentException("Staff user must be logged in.");
        }
        List<Booking> allBookings = bookingRepository.findAll();
        boolean removed = allBookings.removeIf(b -> b.getBookingId().equals(bookingId));
        if (removed) {
            bookingRepository.saveAll(allBookings);
            logActivity(staffUser, "Deleted booking " + bookingId);
        } else {
            throw new IllegalArgumentException("Booking not found.");
        }
    }
}

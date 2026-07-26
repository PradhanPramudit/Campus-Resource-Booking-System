package com.campusbookingsystem.model.booking;

import com.campusbookingsystem.model.Identifiable;
import com.campusbookingsystem.model.enums.BookingStatus;
import com.campusbookingsystem.model.resource.CampusResource;
import com.campusbookingsystem.model.user.User;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Represents a booking made by a {@link User} for a specific
 * {@link CampusResource} on a given date and time range.
 *
 * <p>This is a plain data object (POJO).  All validation and booking logic
 * (conflict detection, status transitions, etc.) will be handled by the
 * service layer in Phase 3.</p>
 *
 * @author  IIMS Development Team
 * @version 2.0-SNAPSHOT (Phase 2)
 */
public class Booking implements Identifiable {

    // -------------------------------------------------------------------------
    // Fields
    // -------------------------------------------------------------------------

    /** Unique system-generated identifier, e.g. {@code "BKG-0001"}. */
    private String bookingId;

    /** The user who made this booking. */
    private User user;

    /** The campus resource being booked. */
    private CampusResource resource;

    /** The calendar date on which the booking takes place. */
    private LocalDate bookingDate;

    /** The time at which the booking begins (24-hour clock). */
    private LocalTime startTime;

    /** The time at which the booking ends (24-hour clock). */
    private LocalTime endTime;

    /** The current lifecycle state of this booking. */
    private BookingStatus status;

    /** Optional free-text notes or booking purpose supplied by the user. */
    private String notes;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /**
     * Default no-argument constructor required by serialisation and JavaFX
     * property-binding frameworks.
     */
    public Booking() {
    }

    // -------------------------------------------------------------------------
    // Identifiable
    // -------------------------------------------------------------------------

    /**
     * Returns this booking's unique ID (delegates to {@link #getBookingId()}).
     *
     * @return the booking ID string, e.g. {@code "BK001"}
     */
    @Override
    public String getId() {
        return bookingId;
    }

    /**
     * Parameterized constructor that initialises all booking fields.
     *
     * @param bookingId   unique system-generated booking ID
     * @param user        the {@link User} making the booking
     * @param resource    the {@link CampusResource} being booked
     * @param bookingDate the date of the booking
     * @param startTime   the start time of the booking slot
     * @param endTime     the end time of the booking slot
     * @param status      the initial {@link BookingStatus}
     * @param notes       optional notes or purpose (may be {@code null})
     */
    public Booking(String bookingId,
                   User user,
                   CampusResource resource,
                   LocalDate bookingDate,
                   LocalTime startTime,
                   LocalTime endTime,
                   BookingStatus status,
                   String notes) {
        this.bookingId   = bookingId;
        this.user        = user;
        this.resource    = resource;
        this.bookingDate = bookingDate;
        this.startTime   = startTime;
        this.endTime     = endTime;
        this.status      = status;
        this.notes       = notes;
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    /**
     * Returns the unique booking ID.
     *
     * @return the booking ID string, e.g. {@code "BKG-0001"}
     */
    public String getBookingId() {
        return bookingId;
    }

    /**
     * Returns the user who made this booking.
     *
     * @return the {@link User}
     */
    public User getUser() {
        return user;
    }

    /**
     * Returns the campus resource that has been booked.
     *
     * @return the {@link CampusResource}
     */
    public CampusResource getResource() {
        return resource;
    }

    /**
     * Returns the date of the booking.
     *
     * @return the {@link LocalDate}
     */
    public LocalDate getBookingDate() {
        return bookingDate;
    }

    /**
     * Returns the start time of the booking slot.
     *
     * @return the start {@link LocalTime}
     */
    public LocalTime getStartTime() {
        return startTime;
    }

    /**
     * Returns the end time of the booking slot.
     *
     * @return the end {@link LocalTime}
     */
    public LocalTime getEndTime() {
        return endTime;
    }

    /**
     * Returns the current lifecycle status of the booking.
     *
     * @return the {@link BookingStatus}
     */
    public BookingStatus getStatus() {
        return status;
    }

    /**
     * Returns any optional notes or purpose text for this booking.
     *
     * @return the notes string, or {@code null} if none provided
     */
    public String getNotes() {
        return notes;
    }

    // -------------------------------------------------------------------------
    // Setters
    // -------------------------------------------------------------------------

    /**
     * Sets the unique booking ID.
     *
     * @param bookingId the new booking ID
     */
    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    /**
     * Sets the user who made this booking.
     *
     * @param user the {@link User}
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Sets the campus resource being booked.
     *
     * @param resource the {@link CampusResource}
     */
    public void setResource(CampusResource resource) {
        this.resource = resource;
    }

    /**
     * Sets the date of the booking.
     *
     * @param bookingDate the new {@link LocalDate}
     */
    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    /**
     * Sets the start time of the booking slot.
     *
     * @param startTime the new start {@link LocalTime}
     */
    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    /**
     * Sets the end time of the booking slot.
     *
     * @param endTime the new end {@link LocalTime}
     */
    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    /**
     * Sets the lifecycle status of the booking.
     *
     * @param status the new {@link BookingStatus}
     */
    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    /**
     * Sets the optional notes or purpose text for this booking.
     *
     * @param notes the new notes string (may be {@code null})
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    // -------------------------------------------------------------------------
    // Object overrides
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this booking.
     *
     * @return a formatted string containing the booking's core fields
     */
    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='"   + bookingId   + '\'' +
                ", user="       + (user     != null ? user.getUserId()         : "null") +
                ", resource="   + (resource != null ? resource.getResourceId() : "null") +
                ", bookingDate=" + bookingDate +
                ", startTime="  + startTime  +
                ", endTime="    + endTime    +
                ", status="     + status     +
                ", notes='"     + notes      + '\'' +
                '}';
    }
}

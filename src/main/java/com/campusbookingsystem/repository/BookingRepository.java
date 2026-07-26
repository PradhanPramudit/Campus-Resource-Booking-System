package com.campusbookingsystem.repository;

import com.campusbookingsystem.model.booking.Booking;
import com.campusbookingsystem.model.enums.BookingStatus;
import com.campusbookingsystem.model.resource.StudyRoom;
import com.campusbookingsystem.model.user.Student;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.DateTimeUtil;
import com.campusbookingsystem.util.IDGenerator;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Repository for persisting and retrieving {@link Booking} entities.
 *
 * <p>Bookings are stored and loaded with their user and resource
 * <em>IDs only</em>.  The service layer is responsible for reconnecting
 * full {@link com.campusbookingsystem.model.user.User} and
 * {@link com.campusbookingsystem.model.resource.CampusResource} objects.</p>
 *
 * <p>CSV format ({@value Constants#BOOKINGS_FILE}):
 * {@code bookingId,userId,resourceId,date,startTime,endTime,status,notes}</p>
 *
 * @author  IIMS Development Team
 * @version 4.0-SNAPSHOT (Phase 4B)
 */
public class BookingRepository extends BaseRepository<Booking> {

    // -------------------------------------------------------------------------
    // Column indices
    // -------------------------------------------------------------------------

    private static final int COL_BOOKING_ID  = 0;
    private static final int COL_USER_ID     = 1;
    private static final int COL_RESOURCE_ID = 2;
    private static final int COL_DATE        = 3;
    private static final int COL_START_TIME  = 4;
    private static final int COL_END_TIME    = 5;
    private static final int COL_STATUS      = 6;
    private static final int COL_NOTES       = 7;

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /**
     * Creates a {@code BookingRepository} backed by {@link Constants#BOOKINGS_FILE}.
     */
    public BookingRepository() {
        super(Constants.BOOKINGS_FILE);
    }

    // -------------------------------------------------------------------------
    // Mapping
    // -------------------------------------------------------------------------

    /**
     * Maps a CSV row to a {@link Booking} with stub user and resource objects
     * that carry only the stored IDs.
     *
     * <p>The service layer must reconnect the full objects when needed.
     * Only {@code bookingId}, date/time fields, {@code status}, and
     * {@code notes} are fully populated here.</p>
     *
     * @param row the CSV row fields
     * @return a partially populated {@link Booking}
     */
    @Override
    protected Booking mapToEntity(String[] row) {
        String bookingId  = row[COL_BOOKING_ID];
        String userId     = row[COL_USER_ID];
        String resourceId = row[COL_RESOURCE_ID];

        LocalDate      date   = DateTimeUtil.parseDate(row[COL_DATE]);
        LocalTime      start  = DateTimeUtil.parseTime(row[COL_START_TIME]);
        LocalTime      end    = DateTimeUtil.parseTime(row[COL_END_TIME]);
        BookingStatus  status = BookingStatus.valueOf(row[COL_STATUS].trim().toUpperCase());
        String         notes  = row.length > COL_NOTES ? row[COL_NOTES] : "";

        // Stub objects — IDs only; service layer reconnects full references
        Student   stubUser     = new Student();
        stubUser.setUserId(userId);

        StudyRoom stubResource = new StudyRoom();
        stubResource.setResourceId(resourceId);

        return new Booking(bookingId, stubUser, stubResource, date, start, end, status, notes);
    }

    /**
     * Converts a {@link Booking} to a CSV row, storing user and resource IDs.
     *
     * @param entity the booking to serialise; must not be {@code null}
     * @return a string array matching {@link #getHeader()} column order
     */
    @Override
    protected String[] mapToRow(Booking entity) {
        String userId     = entity.getUser()     != null ? entity.getUser().getUserId()           : "";
        String resourceId = entity.getResource() != null ? entity.getResource().getResourceId()   : "";

        return new String[]{
            entity.getBookingId(),
            userId,
            resourceId,
            entity.getBookingDate() != null ? DateTimeUtil.formatDate(entity.getBookingDate())  : "",
            entity.getStartTime()   != null ? DateTimeUtil.formatTime(entity.getStartTime())    : "",
            entity.getEndTime()     != null ? DateTimeUtil.formatTime(entity.getEndTime())      : "",
            entity.getStatus()      != null ? entity.getStatus().name()                         : "",
            entity.getNotes()       != null ? entity.getNotes()                                 : ""
        };
    }

    /**
     * Returns the CSV header for the bookings data file.
     *
     * @return an 8-element header array
     */
    @Override
    protected String[] getHeader() {
        return new String[]{
            "bookingId", "userId", "resourceId",
            "date", "startTime", "endTime", "status", "notes"
        };
    }

    // -------------------------------------------------------------------------
    // ID synchronisation
    // -------------------------------------------------------------------------

    /**
     * Seeds the {@link IDGenerator} booking counter with the highest numeric
     * suffix found among the loaded booking IDs.
     *
     * @param entities the bookings loaded from the CSV file
     */
    @Override
    protected void syncIdCounter(List<Booking> entities) {
        int max = entities.stream()
                .mapToInt(b -> extractNumericSuffix(b.getBookingId(), "BK"))
                .max()
                .orElse(0);
        IDGenerator.seedBookingCounter(max);
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private static int extractNumericSuffix(String id, String prefix) {
        if (id != null && id.startsWith(prefix)) {
            try {
                return Integer.parseInt(id.substring(prefix.length()));
            } catch (NumberFormatException ignored) { }
        }
        return 0;
    }
}

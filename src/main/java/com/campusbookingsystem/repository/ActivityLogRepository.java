package com.campusbookingsystem.repository;

import com.campusbookingsystem.model.log.ActivityLog;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.DateTimeUtil;
import com.campusbookingsystem.util.IDGenerator;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for persisting and retrieving {@link ActivityLog} entries.
 *
 * <p>CSV format ({@value Constants#ACTIVITY_LOG_FILE}):
 * {@code logId,userId,activity,timestamp}</p>
 *
 * @author  IIMS Development Team
 * @version 4.0-SNAPSHOT (Phase 4B)
 */
public class ActivityLogRepository extends BaseRepository<ActivityLog> {

    // -------------------------------------------------------------------------
    // Column indices
    // -------------------------------------------------------------------------

    private static final int COL_LOG_ID    = 0;
    private static final int COL_USER_ID   = 1;
    private static final int COL_ACTIVITY  = 2;
    private static final int COL_TIMESTAMP = 3;

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /**
     * Creates an {@code ActivityLogRepository} backed by
     * {@link Constants#ACTIVITY_LOG_FILE}.
     */
    public ActivityLogRepository() {
        super(Constants.ACTIVITY_LOG_FILE);
    }

    // -------------------------------------------------------------------------
    // Mapping
    // -------------------------------------------------------------------------

    /**
     * Maps a CSV row to an {@link ActivityLog} entry.
     *
     * <p>Expected column order:
     * {@code logId, userId, activity, timestamp}</p>
     *
     * @param row the CSV row fields
     * @return the mapped {@link ActivityLog}
     */
    @Override
    protected ActivityLog mapToEntity(String[] row) {
        String        logId     = row[COL_LOG_ID];
        String        userId    = row[COL_USER_ID];
        String        activity  = row[COL_ACTIVITY];
        LocalDateTime timestamp = DateTimeUtil.parseDateTime(row[COL_TIMESTAMP]);

        return new ActivityLog(logId, userId, activity, timestamp);
    }

    /**
     * Converts an {@link ActivityLog} entry to a CSV row.
     *
     * @param entity the log entry to serialise; must not be {@code null}
     * @return a string array matching {@link #getHeader()} column order
     */
    @Override
    protected String[] mapToRow(ActivityLog entity) {
        return new String[]{
            entity.getLogId()    != null ? entity.getLogId()   : "",
            entity.getUserId()   != null ? entity.getUserId()  : "",
            entity.getActivity() != null ? entity.getActivity(): "",
            entity.getTimestamp() != null
                    ? DateTimeUtil.formatDateTime(entity.getTimestamp())
                    : ""
        };
    }

    /**
     * Returns the CSV header for the activity-log data file.
     *
     * @return a 4-element header array
     */
    @Override
    protected String[] getHeader() {
        return new String[]{"logId", "userId", "activity", "timestamp"};
    }

    // -------------------------------------------------------------------------
    // ID synchronisation
    // -------------------------------------------------------------------------

    /**
     * Seeds the {@link IDGenerator} log counter with the highest numeric
     * suffix found among loaded log IDs.
     *
     * @param entities the log entries loaded from the CSV file
     */
    @Override
    protected void syncIdCounter(List<ActivityLog> entities) {
        int max = entities.stream()
                .mapToInt(l -> extractNumericSuffix(l.getLogId(), "LOG"))
                .max()
                .orElse(0);
        IDGenerator.seedLogCounter(max);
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

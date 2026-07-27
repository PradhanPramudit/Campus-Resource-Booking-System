package com.campusbookingsystem.service;

import com.campusbookingsystem.exception.FileStorageException;
import com.campusbookingsystem.model.log.ActivityLog;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.repository.ActivityLogRepository;
import com.campusbookingsystem.util.IDGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service responsible for managing activity logs.
 */
public class ActivityLogService {

    private final ActivityLogRepository activityLogRepository;

    public ActivityLogService() {
        this.activityLogRepository = new ActivityLogRepository();
    }

    public List<ActivityLog> getAllLogs() throws FileStorageException {
        return activityLogRepository.findAll();
    }

    public void logActivity(User user, String action) {
        if (user == null) {
            return;
        }
        try {
            ActivityLog log = new ActivityLog(
                    IDGenerator.generateLogId(),
                    user.getUserId(),
                    action,
                    LocalDateTime.now()
            );
            activityLogRepository.append(log);
        } catch (FileStorageException e) {
            System.err.println("[WARN] Failed to write activity log: " + e.getMessage());
        }
    }
}

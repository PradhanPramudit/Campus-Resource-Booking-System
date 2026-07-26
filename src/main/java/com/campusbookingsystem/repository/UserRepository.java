package com.campusbookingsystem.repository;

import com.campusbookingsystem.model.enums.Role;
import com.campusbookingsystem.model.user.Admin;
import com.campusbookingsystem.model.user.Staff;
import com.campusbookingsystem.model.user.Student;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.IDGenerator;

import java.util.List;

/**
 * Repository for persisting and retrieving {@link User} entities.
 *
 * <p>CSV format ({@value Constants#USERS_FILE}):
 * {@code userId,username,password,fullName,email,role}</p>
 *
 * <p>The concrete {@link User} subclass ({@link Student}, {@link Staff},
 * {@link Admin}) is determined by the {@code role} column when mapping from CSV.</p>
 *
 * @author  IIMS Development Team
 * @version 4.0-SNAPSHOT (Phase 4B)
 */
public class UserRepository extends BaseRepository<User> {

    // -------------------------------------------------------------------------
    // Column indices
    // -------------------------------------------------------------------------

    private static final int COL_USER_ID  = 0;
    private static final int COL_USERNAME = 1;
    private static final int COL_PASSWORD = 2;
    private static final int COL_FULLNAME = 3;
    private static final int COL_EMAIL    = 4;
    private static final int COL_ROLE     = 5;

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /**
     * Creates a {@code UserRepository} backed by {@link Constants#USERS_FILE}.
     */
    public UserRepository() {
        super(Constants.USERS_FILE);
    }

    // -------------------------------------------------------------------------
    // Additional queries
    // -------------------------------------------------------------------------

    /**
     * Finds a user by their unique username.
     *
     * @param username the username to search for; case-sensitive
     * @return an {@link java.util.Optional} containing the matching user,
     *         or {@link java.util.Optional#empty()} if not found
     * @throws com.campusbookingsystem.exception.FileStorageException if the data file cannot be read
     */
    public java.util.Optional<User> findByUsername(String username)
            throws com.campusbookingsystem.exception.FileStorageException {
        if (username == null) {
            return java.util.Optional.empty();
        }
        return findAll().stream()
                .filter(u -> username.equals(u.getUsername()))
                .findFirst();
    }


    /**
     * Maps a CSV row to the appropriate {@link User} subclass based on the
     * {@code role} column.
     *
     * <p>Expected column order:
     * {@code userId, username, password, fullName, email, role}</p>
     *
     * @param row the CSV row fields
     * @return a {@link Student}, {@link Staff}, or {@link Admin} instance
     * @throws IllegalArgumentException if the role value is unrecognised
     */
    @Override
    protected User mapToEntity(String[] row) {
        String userId   = row[COL_USER_ID];
        String username = row[COL_USERNAME];
        String password = row[COL_PASSWORD];
        String fullName = row[COL_FULLNAME];
        String email    = row[COL_EMAIL];
        Role   role     = Role.valueOf(row[COL_ROLE].trim().toUpperCase());

        return switch (role) {
            case STUDENT -> new Student(userId, username, password, fullName, email);
            case STAFF   -> new Staff  (userId, username, password, fullName, email);
            case ADMIN   -> new Admin  (userId, username, password, fullName, email);
        };
    }

    /**
     * Converts a {@link User} to a CSV row.
     *
     * @param entity the user to serialise; must not be {@code null}
     * @return a string array matching {@link #getHeader()} column order
     */
    @Override
    protected String[] mapToRow(User entity) {
        return new String[]{
            entity.getUserId(),
            entity.getUsername(),
            entity.getEncodedPassword() != null ? entity.getEncodedPassword() : "",
            entity.getFullName()        != null ? entity.getFullName()        : "",
            entity.getEmail()           != null ? entity.getEmail()           : "",
            entity.getRole()            != null ? entity.getRole().name()     : ""
        };
    }

    /**
     * Returns the CSV header row for the users data file.
     *
     * @return {@code ["userId","username","password","fullName","email","role"]}
     */
    @Override
    protected String[] getHeader() {
        return new String[]{"userId", "username", "password", "fullName", "email", "role"};
    }

    // -------------------------------------------------------------------------
    // ID synchronisation
    // -------------------------------------------------------------------------

    /**
     * Seeds the {@link IDGenerator} user counter with the highest numeric
     * suffix found among the loaded user IDs so that the next generated ID
     * is always unique.
     *
     * @param entities the users loaded from the CSV file
     */
    @Override
    protected void syncIdCounter(List<User> entities) {
        int max = entities.stream()
                .mapToInt(u -> extractNumericSuffix(u.getUserId(), "USR"))
                .max()
                .orElse(0);
        IDGenerator.seedUserCounter(max);
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Parses the numeric suffix from a prefixed ID string.
     * For example, {@code "USR042"} with prefix {@code "USR"} returns {@code 42}.
     *
     * @param id     the full ID string (may be {@code null})
     * @param prefix the expected prefix (e.g. {@code "USR"})
     * @return the numeric value, or {@code 0} if parsing fails
     */
    private static int extractNumericSuffix(String id, String prefix) {
        if (id != null && id.startsWith(prefix)) {
            try {
                return Integer.parseInt(id.substring(prefix.length()));
            } catch (NumberFormatException ignored) { }
        }
        return 0;
    }
}

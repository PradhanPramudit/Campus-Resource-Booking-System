package com.campusbookingsystem.repository;

import com.campusbookingsystem.exception.FileStorageException;
import com.campusbookingsystem.model.Identifiable;
import com.campusbookingsystem.util.CSVUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Generic abstract base class for all CSV-backed repository classes in the
 * IIMS UniVerse system.
 *
 * <p>The type parameter {@code T} is bounded to {@link Identifiable} so that
 * the generic CRUD helpers ({@link #findById}, {@link #exists},
 * {@link #deleteById}, {@link #count}) can operate on the entity's ID
 * without knowing the concrete type.</p>
 *
 * <p>Concrete subclasses must implement:
 * <ul>
 *   <li>{@link #mapToEntity(String[])} – CSV row → domain object</li>
 *   <li>{@link #mapToRow(Identifiable)}   – domain object → CSV row</li>
 *   <li>{@link #getHeader()}             – column header row</li>
 *   <li>{@link #syncIdCounter(List)}     – seed IDGenerator after load</li>
 * </ul>
 * </p>
 *
 * @param <T> the domain entity type, must implement {@link Identifiable}
 *
 * @author  IIMS Development Team
 * @version 4.0-SNAPSHOT (Phase 4B)
 */
public abstract class BaseRepository<T extends Identifiable> {

    // -------------------------------------------------------------------------
    // State
    // -------------------------------------------------------------------------

    /**
     * Classpath-relative or absolute path to the CSV data file managed by
     * this repository.
     */
    protected final String filePath;

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /**
     * Initialises the repository with the path to the CSV data file.
     *
     * @param filePath absolute or relative path to the CSV data file;
     *                 must not be {@code null}
     */
    protected BaseRepository(String filePath) {
        if (filePath == null) {
            throw new IllegalArgumentException("filePath must not be null");
        }
        this.filePath = filePath;
    }

    // -------------------------------------------------------------------------
    // Abstract mapping / template methods
    // -------------------------------------------------------------------------

    /** Converts a CSV row into a domain entity. */
    protected abstract T mapToEntity(String[] row);

    /** Converts a domain entity into a CSV row. */
    protected abstract String[] mapToRow(T entity);

    /** Returns the CSV column header row. */
    protected abstract String[] getHeader();

    /**
     * Called by {@link #findAll()} after all entities have been loaded.
     * Concrete repos override this to seed the appropriate
     * {@link com.campusbookingsystem.util.IDGenerator} counter so that
     * the next generated ID is always higher than any existing one.
     *
     * <p>Default implementation is a no-op.</p>
     *
     * @param entities the entities that were loaded from the CSV file
     */
    protected void syncIdCounter(List<T> entities) {
        // no-op by default; concrete repos override to seed IDGenerator
    }

    // -------------------------------------------------------------------------
    // Core CRUD operations
    // -------------------------------------------------------------------------

    /**
     * Reads all entities from the CSV data file.
     *
     * <p>Row 0 is treated as the header and skipped.  After mapping,
     * {@link #syncIdCounter(List)} is called so that the IDGenerator always
     * starts above the highest existing ID.</p>
     *
     * @return a mutable list of all mapped entities; empty if the file does
     *         not exist or contains only a header
     * @throws FileStorageException if the file exists but cannot be read
     */
    public List<T> findAll() throws FileStorageException {
        List<String[]> rows = CSVUtil.readCSV(filePath);
        List<T> entities = new ArrayList<>();

        for (int i = 1; i < rows.size(); i++) {          // skip header at 0
            String[] row = rows.get(i);
            if (row != null && row.length > 1) {
                entities.add(mapToEntity(row));
            }
        }

        syncIdCounter(entities);                          // seed IDGenerator
        return entities;
    }

    /**
     * Overwrites the CSV data file with the given list of entities.
     *
     * <p>The header row (from {@link #getHeader()}) is always written as the
     * first line.  Parent directories are created automatically.</p>
     *
     * @param entities the list of entities to persist; must not be {@code null}
     * @throws FileStorageException if the file cannot be written
     */
    public void saveAll(List<T> entities) throws FileStorageException {
        if (entities == null) {
            throw new IllegalArgumentException("entities must not be null");
        }
        List<String[]> rows = new ArrayList<>();
        rows.add(getHeader());
        for (T entity : entities) {
            rows.add(mapToRow(entity));
        }
        CSVUtil.writeCSV(filePath, rows);
    }

    /**
     * Appends a single entity as a new CSV row without rewriting the file.
     *
     * @param entity the entity to append; must not be {@code null}
     * @throws FileStorageException if the row cannot be written
     */
    public void append(T entity) throws FileStorageException {
        if (entity == null) {
            throw new IllegalArgumentException("entity must not be null");
        }
        CSVUtil.appendCSV(filePath, mapToRow(entity));
    }

    // -------------------------------------------------------------------------
    // Generic CRUD helpers (use Identifiable.getId())
    // -------------------------------------------------------------------------

    /**
     * Finds a single entity by its unique ID.
     *
     * @param id the ID to search for; must not be {@code null}
     * @return an {@link Optional} containing the entity if found,
     *         or {@link Optional#empty()} otherwise
     * @throws FileStorageException if the data file cannot be read
     */
    public Optional<T> findById(String id) throws FileStorageException {
        if (id == null) {
            return Optional.empty();
        }
        return findAll().stream()
                .filter(e -> id.equals(e.getId()))
                .findFirst();
    }

    /**
     * Returns {@code true} if an entity with the given ID exists.
     *
     * @param id the ID to check
     * @return {@code true} if found; {@code false} otherwise
     * @throws FileStorageException if the data file cannot be read
     */
    public boolean exists(String id) throws FileStorageException {
        return findById(id).isPresent();
    }

    /**
     * Deletes the entity with the given ID by rewriting the CSV file
     * without that row.
     *
     * @param id the ID of the entity to remove
     * @return {@code true} if an entity was removed; {@code false} if not found
     * @throws FileStorageException if the file cannot be read or rewritten
     */
    public boolean deleteById(String id) throws FileStorageException {
        List<T> all = findAll();
        int sizeBefore = all.size();
        all.removeIf(e -> id != null && id.equals(e.getId()));
        boolean deleted = all.size() < sizeBefore;
        if (deleted) {
            saveAll(all);
        }
        return deleted;
    }

    /**
     * Returns the total number of entity records in the CSV data file
     * (excluding the header row).
     *
     * @return the count of entity records
     * @throws FileStorageException if the data file cannot be read
     */
    public long count() throws FileStorageException {
        return findAll().size();
    }
}

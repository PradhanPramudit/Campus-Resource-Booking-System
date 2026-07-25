package com.campusbookingsystem.exception;

/**
 * Thrown when a file read or write operation fails.
 *
 * <p>Used by the CSV-based persistence layer ({@code CSVUtil}, {@code FileUtil})
 * to surface I/O failures in a domain-meaningful way.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class FileStorageException extends Exception {

    /** Constructs a {@code FileStorageException} with no detail message. */
    public FileStorageException() {
        super();
    }

    /**
     * Constructs a {@code FileStorageException} with the specified detail message.
     *
     * @param message a human-readable description of the file storage failure
     */
    public FileStorageException(String message) {
        super(message);
    }
}

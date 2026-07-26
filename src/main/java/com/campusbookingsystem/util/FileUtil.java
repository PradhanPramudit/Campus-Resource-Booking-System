package com.campusbookingsystem.util;

import com.campusbookingsystem.exception.FileStorageException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Collections;
import java.util.List;

/**
 * General-purpose file I/O utility class.
 *
 * <p>All operations use {@link java.nio.file.Files} with UTF-8 encoding.
 * Write operations automatically create parent directories when they are
 * missing.  Failures are surfaced as {@link FileStorageException} so that
 * callers can handle persistence errors in a domain-meaningful way.</p>
 *
 * <p>This class is not instantiable; all methods are static.</p>
 *
 * @author  IIMS Development Team
 * @version 4.0-SNAPSHOT (Phase 4A)
 */
public final class FileUtil {

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private FileUtil() {
        throw new UnsupportedOperationException("FileUtil is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Read
    // -------------------------------------------------------------------------

    /**
     * Reads all text lines from the specified file.
     *
     * <p>If the file does not exist this method returns an empty list rather
     * than throwing, allowing callers to treat a missing data file the same
     * as an empty one.</p>
     *
     * @param filePath the path of the file to read; must not be {@code null}
     * @return a mutable list of lines (never {@code null}); empty if the file
     *         does not exist or is itself empty
     * @throws FileStorageException if the file exists but cannot be read
     * @throws IllegalArgumentException if {@code filePath} is {@code null}
     */
    public static List<String> readAllLines(Path filePath) throws FileStorageException {
        if (filePath == null) {
            throw new IllegalArgumentException("filePath must not be null");
        }
        if (!Files.exists(filePath)) {
            return Collections.emptyList();
        }
        try {
            return Files.readAllLines(filePath, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new FileStorageException(
                    "Failed to read file '" + filePath + "': " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Write (overwrite)
    // -------------------------------------------------------------------------

    /**
     * Writes the given list of lines to the specified file, replacing any
     * existing content.  Parent directories are created automatically if
     * they do not already exist.
     *
     * @param filePath the path of the file to write; must not be {@code null}
     * @param lines    the lines to write; each element becomes one line in the file
     * @throws FileStorageException     if the file cannot be written
     * @throws IllegalArgumentException if {@code filePath} or {@code lines} is {@code null}
     */
    public static void writeAllLines(Path filePath, List<String> lines) throws FileStorageException {
        if (filePath == null) {
            throw new IllegalArgumentException("filePath must not be null");
        }
        if (lines == null) {
            throw new IllegalArgumentException("lines must not be null");
        }
        try {
            createParentDirectories(filePath);
            Files.write(filePath, lines, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE);
        } catch (IOException e) {
            throw new FileStorageException(
                    "Failed to write file '" + filePath + "': " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Append
    // -------------------------------------------------------------------------

    /**
     * Appends a single line of text (followed by the system line separator)
     * to the specified file.  The file is created if it does not yet exist;
     * parent directories are created automatically.
     *
     * @param filePath the path of the target file; must not be {@code null}
     * @param line     the text line to append
     * @throws FileStorageException     if the file cannot be written to
     * @throws IllegalArgumentException if {@code filePath} is {@code null}
     */
    public static void appendLine(Path filePath, String line) throws FileStorageException {
        if (filePath == null) {
            throw new IllegalArgumentException("filePath must not be null");
        }
        try {
            createParentDirectories(filePath);
            String content = (line != null ? line : "") + System.lineSeparator();
            Files.writeString(filePath, content, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND,
                    StandardOpenOption.WRITE);
        } catch (IOException e) {
            throw new FileStorageException(
                    "Failed to append to file '" + filePath + "': " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Existence check
    // -------------------------------------------------------------------------

    /**
     * Returns {@code true} if a regular file exists at the given path.
     *
     * @param filePath the path to check; must not be {@code null}
     * @return {@code true} if the file exists; {@code false} otherwise
     * @throws IllegalArgumentException if {@code filePath} is {@code null}
     */
    public static boolean fileExists(Path filePath) {
        if (filePath == null) {
            throw new IllegalArgumentException("filePath must not be null");
        }
        return Files.exists(filePath);
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Creates all missing ancestor directories of the given file path.
     *
     * @param filePath the file whose parent directories should be created
     * @throws FileStorageException if the directories cannot be created
     */
    private static void createParentDirectories(Path filePath) throws FileStorageException {
        Path parent = filePath.getParent();
        if (parent != null && !Files.exists(parent)) {
            try {
                Files.createDirectories(parent);
            } catch (IOException e) {
                throw new FileStorageException(
                        "Failed to create parent directories for '" + filePath + "': " + e.getMessage());
            }
        }
    }
}

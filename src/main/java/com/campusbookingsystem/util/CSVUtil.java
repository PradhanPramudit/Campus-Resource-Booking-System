package com.campusbookingsystem.util;

import com.campusbookingsystem.exception.FileStorageException;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for reading from and writing to CSV (comma-separated values) data files.
 *
 * <p>This implementation uses simple comma-splitting and does not support quoted
 * fields containing commas or newlines.  All file I/O is delegated to
 * {@link FileUtil}.  No external libraries are required.</p>
 *
 * <p>File paths passed to these methods may be absolute or relative.
 * Relative paths are resolved against the JVM's current working directory,
 * which in IntelliJ is the project root.</p>
 *
 * <p>This class is not instantiable; all methods are static.</p>
 *
 * @author  IIMS Development Team
 * @version 4.0-SNAPSHOT (Phase 4A)
 */
public final class CSVUtil {

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private CSVUtil() {
        throw new UnsupportedOperationException("CSVUtil is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Read
    // -------------------------------------------------------------------------

    /**
     * Reads all rows from the specified CSV file.
     *
     * <p>Each non-blank line is split on {@link Constants#CSV_DELIMITER}.
     * The returned list includes the header row at index 0 (if present).
     * If the file does not exist, an empty list is returned.</p>
     *
     * @param filePath the absolute or relative path to the CSV file
     * @return a mutable list of string arrays, one per non-blank CSV row
     *         (including the header); empty if the file does not exist
     * @throws FileStorageException if the file exists but cannot be read
     */
    public static List<String[]> readCSV(String filePath) throws FileStorageException {
        Path path = resolvePath(filePath);
        List<String> lines = FileUtil.readAllLines(path);

        List<String[]> rows = new ArrayList<>();
        for (String line : lines) {
            if (!line.isBlank()) {
                rows.add(line.split(Constants.CSV_DELIMITER, -1));
            }
        }
        return rows;
    }

    // -------------------------------------------------------------------------
    // Write (overwrite)
    // -------------------------------------------------------------------------

    /**
     * Overwrites the specified CSV file with the provided rows.
     *
     * <p>Each string array in {@code rows} is joined with
     * {@link Constants#CSV_DELIMITER} to produce one CSV line.
     * The file is created if it does not yet exist; parent directories are
     * created automatically.</p>
     *
     * @param filePath the absolute or relative path to the CSV file
     * @param rows     the rows to write; the first row should be the header
     * @throws FileStorageException if the file cannot be written
     */
    public static void writeCSV(String filePath, List<String[]> rows) throws FileStorageException {
        Path path = resolvePath(filePath);
        List<String> lines = new ArrayList<>();
        for (String[] row : rows) {
            lines.add(joinRow(row));
        }
        FileUtil.writeAllLines(path, lines);
    }

    // -------------------------------------------------------------------------
    // Append
    // -------------------------------------------------------------------------

    /**
     * Appends a single row to the specified CSV file without reading or
     * rewriting existing content.
     *
     * <p>The row fields are joined with {@link Constants#CSV_DELIMITER} and
     * written as one line.  The file is created if it does not yet exist;
     * parent directories are created automatically.</p>
     *
     * @param filePath the absolute or relative path to the CSV file
     * @param row      the field values that form the CSV row to append
     * @throws FileStorageException if the row cannot be appended
     */
    public static void appendCSV(String filePath, String[] row) throws FileStorageException {
        Path path = resolvePath(filePath);
        FileUtil.appendLine(path, joinRow(row));
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Resolves a string file path into a {@link Path} object.
     * Relative paths are resolved against the JVM's current working directory.
     *
     * @param filePath the path string to resolve
     * @return the corresponding {@link Path}
     */
    private static Path resolvePath(String filePath) {
        return Paths.get(filePath);
    }

    /**
     * Joins a row's field values into a single CSV line using
     * {@link Constants#CSV_DELIMITER}.  {@code null} field values are
     * written as empty strings.
     *
     * @param row the array of field values
     * @return the comma-joined CSV line
     */
    private static String joinRow(String[] row) {
        if (row == null || row.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < row.length; i++) {
            if (i > 0) {
                sb.append(Constants.CSV_DELIMITER);
            }
            sb.append(row[i] != null ? row[i] : "");
        }
        return sb.toString();
    }
}

package com.campusbookingsystem.util;

import java.util.List;

/**
 * Utility class for reading from and writing to CSV data files.
 *
 * <p>In Phase 2 this class will provide methods to parse CSV rows into domain
 * objects and serialise domain objects back to CSV format for persistence
 * in the {@code data/} resource directory.</p>
 *
 * <p>This class is not instantiable; all methods will be static.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public final class CSVUtil {

    private CSVUtil() {
        throw new UnsupportedOperationException("CSVUtil is a utility class and cannot be instantiated.");
    }

    /**
     * Reads all rows from the specified CSV file.
     *
     * @param filePath absolute or classpath-relative path to the CSV file
     * @return a list of string arrays, each representing one CSV row
     */
    public static List<String[]> readAll(String filePath) {
        // Phase 2 – implement BufferedReader-based CSV parsing
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Appends a single row to the specified CSV file.
     *
     * @param filePath absolute path to the CSV file
     * @param row      array of field values to write as a comma-separated line
     */
    public static void appendRow(String filePath, String[] row) {
        // Phase 2 – implement FileWriter-based CSV row appending
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Overwrites the entire CSV file with the provided list of rows.
     *
     * @param filePath absolute path to the CSV file
     * @param rows     list of string arrays to write; the first array should be the header
     */
    public static void writeAll(String filePath, List<String[]> rows) {
        // Phase 2 – implement full file rewrite
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }
}

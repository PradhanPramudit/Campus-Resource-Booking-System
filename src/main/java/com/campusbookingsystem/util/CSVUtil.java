package com.campusbookingsystem.util;

import java.util.List;

/**
 * Utility class for reading from and writing to CSV data files.
 *
 * <p>Provides method signatures for the CSV operations required by the
 * repository layer.  Implementations will be added in Phase 4.</p>
 *
 * <p>This class is not instantiable; all methods are static.</p>
 *
 * @author  IIMS Development Team
 * @version 3.0-SNAPSHOT (Phase 3)
 */
public final class CSVUtil {

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private CSVUtil() {
        throw new UnsupportedOperationException("CSVUtil is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Method signatures (Phase 4 implementation pending)
    // -------------------------------------------------------------------------

    /**
     * Reads all rows from the specified CSV file.
     *
     * <p>The first row is assumed to be a header row and is included in the
     * returned list.  Will be implemented in Phase 4.</p>
     *
     * @param filePath the classpath-relative or absolute path to the CSV file
     * @return a list of string arrays; each array represents one CSV row,
     *         split on {@link Constants#CSV_DELIMITER}
     * @throws UnsupportedOperationException until Phase 4 implementation is complete
     */
    public static List<String[]> readCSV(String filePath) {
        throw new UnsupportedOperationException("Not implemented yet – Phase 4");
    }

    /**
     * Overwrites the specified CSV file with the given list of rows.
     *
     * <p>Will be implemented in Phase 4.</p>
     *
     * @param filePath the classpath-relative or absolute path to the CSV file
     * @param rows     the rows to write; each string array is joined with
     *                 {@link Constants#CSV_DELIMITER} to form one line
     * @throws UnsupportedOperationException until Phase 4 implementation is complete
     */
    public static void writeCSV(String filePath, List<String[]> rows) {
        throw new UnsupportedOperationException("Not implemented yet – Phase 4");
    }

    /**
     * Appends a single row to the specified CSV file without reading the
     * existing content.
     *
     * <p>Will be implemented in Phase 4.</p>
     *
     * @param filePath the classpath-relative or absolute path to the CSV file
     * @param row      the field values to join and append as a single CSV line
     * @throws UnsupportedOperationException until Phase 4 implementation is complete
     */
    public static void appendCSV(String filePath, String[] row) {
        throw new UnsupportedOperationException("Not implemented yet – Phase 4");
    }
}

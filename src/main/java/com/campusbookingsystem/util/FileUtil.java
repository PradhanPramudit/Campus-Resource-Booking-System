package com.campusbookingsystem.util;

import java.nio.file.Path;
import java.util.List;

/**
 * General-purpose file I/O utility class.
 *
 * <p>Provides method signatures for the file operations required by the CSV
 * persistence layer.  Implementations will be added in Phase 4 when
 * repository classes are built.</p>
 *
 * <p>This class is not instantiable; all methods are static.</p>
 *
 * @author  IIMS Development Team
 * @version 3.0-SNAPSHOT (Phase 3)
 */
public final class FileUtil {

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private FileUtil() {
        throw new UnsupportedOperationException("FileUtil is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Method signatures (Phase 4 implementation pending)
    // -------------------------------------------------------------------------

    /**
     * Reads all text lines from the specified file path.
     *
     * <p>Will be implemented in Phase 4 using {@code Files.readAllLines()}.</p>
     *
     * @param filePath the absolute path to the file to read
     * @return a list of strings, one per line
     * @throws UnsupportedOperationException until Phase 4 implementation is complete
     */
    public static List<String> readAllLines(Path filePath) {
        throw new UnsupportedOperationException("Not implemented yet – Phase 4");
    }

    /**
     * Writes the given list of lines to the specified file path, overwriting
     * any existing content.
     *
     * <p>Will be implemented in Phase 4 using {@code Files.write()}.</p>
     *
     * @param filePath the absolute path to the file to write
     * @param lines    the lines to write; each element becomes one line
     * @throws UnsupportedOperationException until Phase 4 implementation is complete
     */
    public static void writeAllLines(Path filePath, List<String> lines) {
        throw new UnsupportedOperationException("Not implemented yet – Phase 4");
    }

    /**
     * Appends a single line of text to the specified file.
     *
     * <p>Will be implemented in Phase 4.</p>
     *
     * @param filePath the absolute path to the target file
     * @param line     the line to append
     * @throws UnsupportedOperationException until Phase 4 implementation is complete
     */
    public static void appendLine(Path filePath, String line) {
        throw new UnsupportedOperationException("Not implemented yet – Phase 4");
    }

    /**
     * Returns {@code true} if a file exists at the given path.
     *
     * <p>Will be implemented in Phase 4 using {@code Files.exists()}.</p>
     *
     * @param filePath the path to check
     * @return {@code true} if the file exists; {@code false} otherwise
     * @throws UnsupportedOperationException until Phase 4 implementation is complete
     */
    public static boolean fileExists(Path filePath) {
        throw new UnsupportedOperationException("Not implemented yet – Phase 4");
    }
}

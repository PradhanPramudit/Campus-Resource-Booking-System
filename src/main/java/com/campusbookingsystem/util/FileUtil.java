package com.campusbookingsystem.util;

import java.nio.file.Path;

/**
 * General-purpose file I/O utility class.
 *
 * <p>In Phase 2 this class will handle common file operations such as
 * checking file existence, creating directories, copying files, and
 * resolving resource paths within the application's data directory.</p>
 *
 * <p>This class is not instantiable; all methods will be static.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public final class FileUtil {

    private FileUtil() {
        throw new UnsupportedOperationException("FileUtil is a utility class and cannot be instantiated.");
    }

    /**
     * Returns {@code true} if the file or directory at the given path exists.
     *
     * @param path the path to check
     * @return {@code true} if the path exists; {@code false} otherwise
     */
    public static boolean exists(Path path) {
        // Phase 2 – delegate to Files.exists(path)
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Creates the directory (and any missing parent directories) at the given path.
     *
     * @param path the directory path to create
     */
    public static void createDirectories(Path path) {
        // Phase 2 – delegate to Files.createDirectories(path)
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Reads the entire contents of a text file into a single {@code String}.
     *
     * @param path the path to the text file
     * @return the file contents as a {@code String}
     */
    public static String readFileAsString(Path path) {
        // Phase 2 – implement using Files.readString(path, StandardCharsets.UTF_8)
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Resolves a data-directory path relative to the application's working directory.
     *
     * @param relativePath a path fragment relative to the {@code data/} directory
     * @return the resolved absolute {@link Path}
     */
    public static Path resolveDataPath(String relativePath) {
        // Phase 2 – resolve against Constants.DataFiles paths
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }
}

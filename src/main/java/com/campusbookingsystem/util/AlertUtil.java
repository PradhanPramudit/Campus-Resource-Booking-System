package com.campusbookingsystem.util;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * Utility class for displaying standardised JavaFX {@link Alert} dialogs.
 *
 * <p>In Phase 2 this class will ensure that all alert dialogs share a
 * consistent look-and-feel (styled with {@code main.css}) and are always
 * shown as modal children of the primary stage.</p>
 *
 * <p>This class is not instantiable; all methods will be static.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public final class AlertUtil {

    private AlertUtil() {
        throw new UnsupportedOperationException("AlertUtil is a utility class and cannot be instantiated.");
    }

    /**
     * Displays a modal information alert.
     *
     * @param title   the dialog window title
     * @param message the body text to display
     */
    public static void showInfo(String title, String message) {
        // Phase 2 – create and style an AlertType.INFORMATION dialog
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Displays a modal warning alert.
     *
     * @param title   the dialog window title
     * @param message the body text to display
     */
    public static void showWarning(String title, String message) {
        // Phase 2 – create and style an AlertType.WARNING dialog
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Displays a modal error alert.
     *
     * @param title   the dialog window title
     * @param message the body text to display
     */
    public static void showError(String title, String message) {
        // Phase 2 – create and style an AlertType.ERROR dialog
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }

    /**
     * Displays a modal confirmation alert and returns the user's choice.
     *
     * @param title   the dialog window title
     * @param message the body text to display
     * @return {@code true} if the user clicked OK/Yes; {@code false} if they cancelled
     */
    public static boolean showConfirmation(String title, String message) {
        // Phase 2 – create AlertType.CONFIRMATION, capture ButtonType result
        throw new UnsupportedOperationException("Not yet implemented – Phase 2");
    }
}

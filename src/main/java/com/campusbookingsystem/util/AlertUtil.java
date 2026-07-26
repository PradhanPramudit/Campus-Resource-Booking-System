package com.campusbookingsystem.util;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

import java.util.Optional;

/**
 * Utility class for displaying standardised JavaFX {@link Alert} dialogs.
 *
 * <p>All dialogs produced by this class share a consistent title prefix
 * and are modal (they block until the user dismisses them).  The global
 * application stylesheet ({@code main.css}) is applied automatically by
 * the JavaFX scene graph so no additional styling is needed here.</p>
 *
 * <p>This class is not instantiable; all methods are static.</p>
 *
 * @author  IIMS Development Team
 * @version 3.0-SNAPSHOT (Phase 3)
 */
public final class AlertUtil {

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private AlertUtil() {
        throw new UnsupportedOperationException("AlertUtil is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Public alert methods
    // -------------------------------------------------------------------------

    /**
     * Displays a modal information alert and waits for the user to dismiss it.
     *
     * @param title   the dialog window title
     * @param message the informational message to display in the content area
     */
    public static void showInformation(String title, String message) {
        Alert alert = buildAlert(AlertType.INFORMATION, title, message);
        alert.showAndWait();
    }

    /**
     * Displays a modal warning alert and waits for the user to dismiss it.
     *
     * @param title   the dialog window title
     * @param message the warning message to display in the content area
     */
    public static void showWarning(String title, String message) {
        Alert alert = buildAlert(AlertType.WARNING, title, message);
        alert.showAndWait();
    }

    /**
     * Displays a modal error alert and waits for the user to dismiss it.
     *
     * @param title   the dialog window title
     * @param message the error message to display in the content area
     */
    public static void showError(String title, String message) {
        Alert alert = buildAlert(AlertType.ERROR, title, message);
        alert.showAndWait();
    }

    /**
     * Displays a modal confirmation alert (OK / Cancel) and returns the
     * user's choice.
     *
     * @param title   the dialog window title
     * @param message the confirmation question to display in the content area
     * @return {@code true} if the user clicked <em>OK</em>;
     *         {@code false} if the user clicked <em>Cancel</em> or closed the dialog
     */
    public static boolean showConfirmation(String title, String message) {
        Alert alert = buildAlert(AlertType.CONFIRMATION, title, message);
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Builds a configured {@link Alert} instance with a consistent header text
     * derived from the alert type.
     *
     * @param type    the {@link AlertType} (INFORMATION, WARNING, ERROR, CONFIRMATION)
     * @param title   the window title
     * @param message the content body text
     * @return a fully configured, ready-to-show {@link Alert}
     */
    private static Alert buildAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(Constants.APP_NAME + " – " + title);
        alert.setHeaderText(resolveHeader(type));
        alert.setContentText(message);
        return alert;
    }

    /**
     * Returns a short, contextual header string for the given {@link AlertType}.
     *
     * @param type the alert type
     * @return the header text to display
     */
    private static String resolveHeader(AlertType type) {
        return switch (type) {
            case INFORMATION  -> "Information";
            case WARNING      -> "Warning";
            case ERROR        -> "Error";
            case CONFIRMATION -> "Please Confirm";
            default           -> "";
        };
    }
}

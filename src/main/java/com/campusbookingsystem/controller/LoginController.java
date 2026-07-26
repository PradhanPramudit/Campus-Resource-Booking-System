package com.campusbookingsystem.controller;

import com.campusbookingsystem.exception.FileStorageException;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.service.AuthenticationService;
import com.campusbookingsystem.util.AlertUtil;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.Optional;

/**
 * Controller for {@code Login.fxml}.
 *
 * <p>Responsibilities:
 * <ul>
 *   <li>Validate username and password are non-blank before delegating.</li>
 *   <li>Delegate authentication to {@link AuthenticationService}.</li>
 *   <li>Route the authenticated user to the correct dashboard via
 *       {@link SceneManager}.</li>
 *   <li>Display friendly error messages via the inline status label.</li>
 * </ul>
 * This controller contains no authentication or business logic.</p>
 *
 * @author  IIMS Development Team
 * @version 5.0-SNAPSHOT (Phase 5)
 */
public class LoginController {

    // -------------------------------------------------------------------------
    // FXML bindings
    // -------------------------------------------------------------------------

    @FXML private TextField     usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label         statusLabel;
    @FXML private Button        loginButton;

    // -------------------------------------------------------------------------
    // Dependencies
    // -------------------------------------------------------------------------

    private final AuthenticationService authService = new AuthenticationService();

    // -------------------------------------------------------------------------
    // Lifecycle
    // -------------------------------------------------------------------------

    /**
     * Called by the JavaFX runtime after FXML injection.
     * Clears the status label and focuses the username field.
     */
    @FXML
    public void initialize() {
        statusLabel.setText("");
        statusLabel.setVisible(false);
    }

    // -------------------------------------------------------------------------
    // Event handlers
    // -------------------------------------------------------------------------

    /**
     * Handles the Login button action (also triggered by pressing Enter
     * when {@code defaultButton="true"} is set in FXML).
     *
     * <p>Validates inputs → delegates to {@link AuthenticationService} →
     * navigates to the correct dashboard on success.</p>
     */
    @FXML
    private void handleLogin() {
        String username = usernameField.getText() == null ? "" : usernameField.getText().trim();
        String password = passwordField.getText() == null ? "" : passwordField.getText();

        // Input validation
        if (username.isEmpty()) {
            showStatus("Username is required.");
            usernameField.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            showStatus("Password is required.");
            passwordField.requestFocus();
            return;
        }

        loginButton.setDisable(true);
        clearStatus();

        try {
            Optional<User> result = authService.authenticate(username, password);

            if (result.isEmpty()) {
                showStatus("Invalid username or password. Please try again.");
                passwordField.clear();
                passwordField.requestFocus();
                return;
            }

            navigateToDashboard(result.get());

        } catch (FileStorageException e) {
            showStatus("Unable to read user data. Please contact your administrator.");
            System.err.println("[ERROR] Login – FileStorageException: " + e.getMessage());
        } catch (IOException e) {
            AlertUtil.showError("Navigation Error",
                    "Could not open the dashboard. Please restart the application.");
            System.err.println("[ERROR] Login – IOException: " + e.getMessage());
        } catch (Exception e) {
            AlertUtil.showError("Unexpected Error",
                    "An unexpected error occurred. Please try again.");
            System.err.println("[ERROR] Login – Unexpected: " + e.getMessage());
        } finally {
            loginButton.setDisable(false);
        }
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Routes the authenticated user to their role-specific dashboard.
     *
     * @param user the authenticated user
     * @throws IOException if the FXML scene cannot be loaded
     */
    private void navigateToDashboard(User user) throws IOException {
        String fxmlPath = switch (user.getRole()) {
            case STUDENT -> Constants.Scenes.STUDENT_DASHBOARD;
            case STAFF   -> Constants.Scenes.STAFF_DASHBOARD;
            case ADMIN   -> Constants.Scenes.ADMIN_DASHBOARD;
        };

        String title = Constants.APP_NAME + " – " + user.getRole().name().charAt(0)
                + user.getRole().name().substring(1).toLowerCase() + " Dashboard";

        SceneManager.switchScene(fxmlPath, title);
    }

    /** Displays a message in the inline status label. */
    private void showStatus(String message) {
        statusLabel.setText(message);
        statusLabel.setVisible(true);
    }

    /** Clears the inline status label. */
    private void clearStatus() {
        statusLabel.setText("");
        statusLabel.setVisible(false);
    }
}

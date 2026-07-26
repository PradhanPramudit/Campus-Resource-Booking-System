package com.campusbookingsystem.controller;

import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.service.AuthenticationService;
import com.campusbookingsystem.util.AlertUtil;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.SceneManager;
import com.campusbookingsystem.util.SessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.IOException;

/**
 * Controller for {@code student_dashboard.fxml}.
 *
 * <p>Displays the logged-in student's name and role, and handles logout.</p>
 *
 * @author  IIMS Development Team
 * @version 5.0-SNAPSHOT (Phase 5)
 */
public class StudentDashboardController {

    // -------------------------------------------------------------------------
    // FXML bindings
    // -------------------------------------------------------------------------

    @FXML private Label welcomeLabel;
    @FXML private Label roleLabel;
    @FXML private Label userEmailLabel;

    // -------------------------------------------------------------------------
    // Dependencies
    // -------------------------------------------------------------------------

    private final AuthenticationService authService = new AuthenticationService();

    // -------------------------------------------------------------------------
    // Lifecycle
    // -------------------------------------------------------------------------

    /**
     * Populates the dashboard with the current user's details from the session.
     * Called automatically by the JavaFX runtime after FXML injection.
     */
    @FXML
    public void initialize() {
        User currentUser = SessionManager.getCurrentUser();
        if (currentUser != null) {
            welcomeLabel.setText("Welcome, " + currentUser.getFullName());
            roleLabel.setText("Role: " + currentUser.getRole().name());
            userEmailLabel.setText(currentUser.getEmail() != null ? currentUser.getEmail() : "");
        } else {
            welcomeLabel.setText("Welcome, Student");
            roleLabel.setText("Role: STUDENT");
            userEmailLabel.setText("");
        }
    }

    // -------------------------------------------------------------------------
    // Event handlers
    // -------------------------------------------------------------------------

    /**
     * Logs the current user out of the session and returns to the Login screen.
     */
    @FXML
    private void handleLogout() {
        boolean confirmed = AlertUtil.showConfirmation(
                "Logout", "Are you sure you want to log out?");
        if (!confirmed) {
            return;
        }
        authService.logout();
        try {
            SceneManager.switchScene(Constants.Scenes.LOGIN,
                    Constants.APP_NAME + " – Login");
        } catch (IOException e) {
            AlertUtil.showError("Navigation Error",
                    "Could not return to the Login screen. Please restart the application.");
        }
    }
}

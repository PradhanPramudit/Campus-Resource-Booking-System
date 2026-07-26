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
 * Controller for {@code admin_dashboard.fxml}.
 *
 * <p>Displays the logged-in administrator's name and role, and handles logout.</p>
 *
 * @author  IIMS Development Team
 * @version 5.0-SNAPSHOT (Phase 5)
 */
public class AdminDashboardController {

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
     */
    @FXML
    public void initialize() {
        User currentUser = SessionManager.getCurrentUser();
        if (currentUser != null) {
            welcomeLabel.setText("Welcome, " + currentUser.getFullName());
            roleLabel.setText("Role: " + currentUser.getRole().name());
            userEmailLabel.setText(currentUser.getEmail() != null ? currentUser.getEmail() : "");
        } else {
            welcomeLabel.setText("Welcome, Administrator");
            roleLabel.setText("Role: ADMIN");
            userEmailLabel.setText("");
        }
    }

    // -------------------------------------------------------------------------
    // Event handlers
    // -------------------------------------------------------------------------

    /**
     * Logs the current user out and returns to the Login screen.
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

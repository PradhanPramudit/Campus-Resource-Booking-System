package com.campusbookingsystem.controller;

import com.campusbookingsystem.model.enums.BookingStatus;
import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.service.AuthenticationService;
import com.campusbookingsystem.service.BookingService;
import com.campusbookingsystem.service.ResourceService;
import com.campusbookingsystem.service.UserService;
import com.campusbookingsystem.util.AlertUtil;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.SceneManager;
import com.campusbookingsystem.util.SessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Controller for {@code admin_dashboard.fxml}.
 */
public class AdminDashboardController {

    // Views
    @FXML private VBox dashboardView;
    @FXML private HBox userManagementView;
    @FXML private HBox resourceManagementView;
    @FXML private VBox bookingManagementView;
    @FXML private VBox activityLogsView;

    // Injected Controllers for the included views
    @FXML private UserManagementController userManagementViewController;
    @FXML private ResourceController resourceManagementViewController;
    @FXML private BookingController bookingManagementViewController;
    @FXML private ActivityLogsController activityLogsViewController;

    // Dashboard Labels
    @FXML private Label welcomeLabel;
    @FXML private Label roleLabel;
    @FXML private Label userEmailLabel;
    
    @FXML private Label totalUsersLabel;
    @FXML private Label totalResourcesLabel;
    @FXML private Label activeBookingsLabel;
    @FXML private Label pendingApprovalsLabel;

    private final AuthenticationService authService = new AuthenticationService();
    private final UserService userService = new UserService();
    private final ResourceService resourceService = new ResourceService();
    private final BookingService bookingService = new BookingService();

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
        
        showDashboardView();
    }
    
    private void hideAllViews() {
        dashboardView.setVisible(false);
        userManagementView.setVisible(false);
        resourceManagementView.setVisible(false);
        bookingManagementView.setVisible(false);
        activityLogsView.setVisible(false);
    }

    @FXML
    private void showDashboardView() {
        hideAllViews();
        dashboardView.setVisible(true);
        refreshDashboardStats();
    }

    @FXML
    private void showUserManagementView() {
        hideAllViews();
        if (userManagementViewController != null) {
            userManagementViewController.loadUsers();
        }
        userManagementView.setVisible(true);
    }

    @FXML
    private void showResourceManagementView() {
        hideAllViews();
        if (resourceManagementViewController != null) {
            resourceManagementViewController.loadResources();
        }
        resourceManagementView.setVisible(true);
    }

    @FXML
    private void showBookingManagementView() {
        hideAllViews();
        if (bookingManagementViewController != null) {
            bookingManagementViewController.loadBookings();
        }
        bookingManagementView.setVisible(true);
    }

    @FXML
    private void showActivityLogsView() {
        hideAllViews();
        if (activityLogsViewController != null) {
            activityLogsViewController.loadLogs();
        }
        activityLogsView.setVisible(true);
    }

    private void refreshDashboardStats() {
        try {
            long totalUsers = userService.getAllUsers().size();
            long totalResources = resourceService.getAllResources().size();
            long activeBookings = bookingService.getBookingHistory().stream()
                    .filter(b -> b.getStatus() == BookingStatus.APPROVED)
                    .count();
            long pendingBookings = bookingService.getBookingHistory().stream()
                    .filter(b -> b.getStatus() == BookingStatus.PENDING)
                    .count();
                    
            totalUsersLabel.setText(String.valueOf(totalUsers));
            totalResourcesLabel.setText(String.valueOf(totalResources));
            activeBookingsLabel.setText(String.valueOf(activeBookings));
            pendingApprovalsLabel.setText(String.valueOf(pendingBookings));
        } catch (Exception e) {
            System.err.println("Error refreshing dashboard stats: " + e.getMessage());
        }
    }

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

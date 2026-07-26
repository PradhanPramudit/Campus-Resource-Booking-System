package com.campusbookingsystem.controller;

import com.campusbookingsystem.model.booking.Booking;
import com.campusbookingsystem.model.enums.BookingStatus;
import com.campusbookingsystem.model.resource.CampusResource;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.service.AuthenticationService;
import com.campusbookingsystem.service.BookingService;
import com.campusbookingsystem.util.AlertUtil;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.SceneManager;
import com.campusbookingsystem.util.SessionManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for {@code staff_dashboard.fxml}.
 *
 * <p>Displays the logged-in staff member's name and role, and handles logout.
 * Also manages the approval, rejection and viewing of bookings via the 
 * simplified Staff workflow.</p>
 *
 * @author  IIMS Development Team
 * @version 7.0-SNAPSHOT (Phase 7)
 */
public class StaffDashboardController {

    // -------------------------------------------------------------------------
    // Top & Sidebar
    // -------------------------------------------------------------------------
    @FXML private Label welcomeLabel;
    @FXML private Label roleLabel;
    @FXML private Label userEmailLabel;

    // -------------------------------------------------------------------------
    // Center Views (StackPane children)
    // -------------------------------------------------------------------------
    @FXML private VBox bookingsView;
    @FXML private VBox profileView;

    // -------------------------------------------------------------------------
    // Bookings View Elements
    // -------------------------------------------------------------------------
    @FXML private TextField searchField;
    @FXML private ComboBox<BookingStatus> statusFilterComboBox;
    @FXML private TableView<Booking> bookingsTable;
    @FXML private TableColumn<Booking, String> colBookingId;
    @FXML private TableColumn<Booking, String> colUser;
    @FXML private TableColumn<Booking, String> colResource;
    @FXML private TableColumn<Booking, java.time.LocalDate> colDate;
    @FXML private TableColumn<Booking, java.time.LocalTime> colStart;
    @FXML private TableColumn<Booking, java.time.LocalTime> colEnd;
    @FXML private TableColumn<Booking, BookingStatus> colStatus;
    @FXML private TableColumn<Booking, String> colNotes;

    // -------------------------------------------------------------------------
    // Profile View Elements
    // -------------------------------------------------------------------------
    @FXML private Label profileNameLabel;
    @FXML private Label profileUsernameLabel;
    @FXML private Label profileEmailLabel;
    @FXML private Label profileRoleLabel;

    // -------------------------------------------------------------------------
    // Dependencies
    // -------------------------------------------------------------------------
    private final AuthenticationService authService = new AuthenticationService();
    private final BookingService bookingService = new BookingService();
    
    private final ObservableList<Booking> allBookings = FXCollections.observableArrayList();

    // -------------------------------------------------------------------------
    // Lifecycle
    // -------------------------------------------------------------------------

    @FXML
    public void initialize() {
        // Setup User Info
        User currentUser = SessionManager.getCurrentUser();
        if (currentUser != null) {
            welcomeLabel.setText("Welcome, " + currentUser.getFullName());
            roleLabel.setText("Role: " + currentUser.getRole().name());
            userEmailLabel.setText(currentUser.getEmail() != null ? currentUser.getEmail() : "");

            // Populate Profile Data
            profileNameLabel.setText(currentUser.getFullName());
            profileUsernameLabel.setText(currentUser.getUsername());
            profileEmailLabel.setText(currentUser.getEmail() != null ? currentUser.getEmail() : "N/A");
            profileRoleLabel.setText(currentUser.getRole().name());
        }

        // Initialize table columns
        colBookingId.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        colUser.setCellValueFactory(cellData -> {
            User u = cellData.getValue().getUser();
            return new SimpleStringProperty(u != null ? u.getFullName() : "");
        });
        colResource.setCellValueFactory(cellData -> {
            CampusResource r = cellData.getValue().getResource();
            return new SimpleStringProperty(r != null ? r.getResourceName() : "");
        });
        colDate.setCellValueFactory(new PropertyValueFactory<>("bookingDate"));
        colStart.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        colEnd.setCellValueFactory(new PropertyValueFactory<>("endTime"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colNotes.setCellValueFactory(new PropertyValueFactory<>("notes"));

        // Setup filter dropdown
        statusFilterComboBox.getItems().setAll(BookingStatus.values());
        
        // Add Listeners
        statusFilterComboBox.valueProperty().addListener((obs, oldVal, newVal) -> filterBookings());
        searchField.textProperty().addListener((obs, oldVal, newVal) -> filterBookings());

        // Load data and set default view
        loadBookings();
        showBookingsView();
    }

    // -------------------------------------------------------------------------
    // View Switching
    // -------------------------------------------------------------------------

    @FXML
    private void showBookingsView() {
        bookingsView.setVisible(true);
        profileView.setVisible(false);
    }

    @FXML
    private void showProfileView() {
        bookingsView.setVisible(false);
        profileView.setVisible(true);
    }

    // -------------------------------------------------------------------------
    // Bookings Data & Filters
    // -------------------------------------------------------------------------

    private void loadBookings() {
        try {
            allBookings.setAll(bookingService.getBookingHistory());
            filterBookings();
        } catch (Exception e) {
            AlertUtil.showError("Data Error", "Failed to load bookings: " + e.getMessage());
        }
    }

    private void filterBookings() {
        String searchText = searchField.getText() == null ? "" : searchField.getText().toLowerCase();
        BookingStatus status = statusFilterComboBox.getValue();

        List<Booking> filtered = allBookings.stream().filter(b -> {
            boolean matchesStatus = (status == null || b.getStatus() == status);
            boolean matchesSearch = true;
            if (!searchText.isEmpty()) {
                String id = b.getBookingId() != null ? b.getBookingId().toLowerCase() : "";
                String userName = b.getUser() != null && b.getUser().getFullName() != null ? b.getUser().getFullName().toLowerCase() : "";
                String resName = b.getResource() != null && b.getResource().getResourceName() != null ? b.getResource().getResourceName().toLowerCase() : "";
                
                matchesSearch = id.contains(searchText) || userName.contains(searchText) || resName.contains(searchText);
            }
            return matchesStatus && matchesSearch;
        }).collect(Collectors.toList());

        bookingsTable.setItems(FXCollections.observableArrayList(filtered));
    }

    @FXML
    private void handleShowPending() {
        statusFilterComboBox.setValue(BookingStatus.PENDING);
    }

    @FXML
    private void handleShowAll() {
        statusFilterComboBox.setValue(null);
        searchField.clear();
    }

    // -------------------------------------------------------------------------
    // Actions
    // -------------------------------------------------------------------------

    @FXML
    private void handleApprove() {
        Booking selected = bookingsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertUtil.showWarning("Selection Error", "Please select a booking to approve.");
            return;
        }
<<<<<<< HEAD
        
        boolean confirmed = AlertUtil.showConfirmation("Confirm Approval",
                "Are you sure you want to approve booking " + selected.getBookingId() + "?");
        if (!confirmed) {
            return;
        }
        
=======

        boolean confirmed = AlertUtil.showConfirmation("Confirm Approval", 
                "Are you sure you want to APPROVE booking " + selected.getBookingId() + "?");
        if (!confirmed) return;

>>>>>>> fd1f779 ( Student Module Completed !)
        try {
            bookingService.approveBooking(selected.getBookingId(), SessionManager.getCurrentUser());
            AlertUtil.showInformation("Success", "Booking " + selected.getBookingId() + " has been APPROVED.");
            loadBookings();
        } catch (Exception e) {
            AlertUtil.showError("Approval Failed", e.getMessage());
        }
    }

    @FXML
    private void handleReject() {
        Booking selected = bookingsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertUtil.showWarning("Selection Error", "Please select a booking to reject.");
            return;
        }
<<<<<<< HEAD
        
        boolean confirmed = AlertUtil.showConfirmation("Confirm Rejection",
                "Are you sure you want to reject booking " + selected.getBookingId() + "?");
        if (!confirmed) {
            return;
        }
        
=======

        boolean confirmed = AlertUtil.showConfirmation("Confirm Rejection", 
                "Are you sure you want to REJECT booking " + selected.getBookingId() + "?");
        if (!confirmed) return;

>>>>>>> fd1f779 ( Student Module Completed !)
        try {
            bookingService.rejectBooking(selected.getBookingId(), SessionManager.getCurrentUser());
            AlertUtil.showInformation("Success", "Booking " + selected.getBookingId() + " has been REJECTED.");
            loadBookings();
        } catch (Exception e) {
            AlertUtil.showError("Rejection Failed", e.getMessage());
        }
    }

    @FXML
    private void handleLogout() {
        boolean confirmed = AlertUtil.showConfirmation("Logout", "Are you sure you want to log out?");
        if (!confirmed) return;

        authService.logout();
        try {
            SceneManager.switchScene(Constants.Scenes.LOGIN, Constants.APP_NAME + " – Login");
        } catch (IOException e) {
            AlertUtil.showError("Navigation Error", "Could not return to the Login screen.");
        }
    }
}

package com.campusbookingsystem.controller;

import com.campusbookingsystem.exception.FileStorageException;
import com.campusbookingsystem.model.booking.Booking;
import com.campusbookingsystem.model.enums.ResourceType;
import com.campusbookingsystem.model.resource.CampusResource;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.service.AuthenticationService;
import com.campusbookingsystem.service.BookingService;
import com.campusbookingsystem.service.ResourceService;
import com.campusbookingsystem.util.AlertUtil;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.SceneManager;
import com.campusbookingsystem.util.SessionManager;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Controller for {@code student_dashboard.fxml}.
 *
 * <p>Handles UI interactions for the Student Module:
 * browsing/searching resources, booking resources, and managing bookings.</p>
 *
 * @author  IIMS Development Team
 * @version 6.0-SNAPSHOT (Phase 6)
 */
public class StudentDashboardController {

    // -------------------------------------------------------------------------
    // Top & Sidebar
    // -------------------------------------------------------------------------
    @FXML private Label welcomeLabel;
    @FXML private Label roleLabel;
    @FXML private Label userEmailLabel;

    // -------------------------------------------------------------------------
    // Center Views (StackPane children)
    // -------------------------------------------------------------------------
    @FXML private VBox browseResourcesView;
    @FXML private VBox myBookingsView;

    // -------------------------------------------------------------------------
    // Browse Resources Elements
    // -------------------------------------------------------------------------
    @FXML private TextField searchField;
    @FXML private ComboBox<String> filterComboBox;
    @FXML private TableView<CampusResource> resourcesTable;
    @FXML private TableColumn<CampusResource, String> resIdCol;
    @FXML private TableColumn<CampusResource, String> resNameCol;
    @FXML private TableColumn<CampusResource, String> resTypeCol;
    @FXML private TableColumn<CampusResource, String> resLocationCol;
    @FXML private TableColumn<CampusResource, String> resCapacityCol;
    @FXML private TableColumn<CampusResource, String> resStatusCol;

    // -------------------------------------------------------------------------
    // Booking Form Elements
    // -------------------------------------------------------------------------
    @FXML private DatePicker bookingDatePicker;
    @FXML private ComboBox<String> startTimeCombo;
    @FXML private ComboBox<String> endTimeCombo;
    @FXML private TextField notesField;

    // -------------------------------------------------------------------------
    // My Bookings Elements
    // -------------------------------------------------------------------------
    @FXML private TableView<Booking> bookingsTable;
    @FXML private TableColumn<Booking, String> bkIdCol;
    @FXML private TableColumn<Booking, String> bkResourceCol;
    @FXML private TableColumn<Booking, String> bkDateCol;
    @FXML private TableColumn<Booking, String> bkStartCol;
    @FXML private TableColumn<Booking, String> bkEndCol;
    @FXML private TableColumn<Booking, String> bkStatusCol;
    @FXML private TableColumn<Booking, String> bkNotesCol;

    // -------------------------------------------------------------------------
    // Dependencies
    // -------------------------------------------------------------------------
    private final AuthenticationService authService = new AuthenticationService();
    private final ResourceService resourceService = new ResourceService();
    private final BookingService bookingService = new BookingService();

    private final ObservableList<CampusResource> resourceMasterList = FXCollections.observableArrayList();
    private final ObservableList<Booking> bookingMasterList = FXCollections.observableArrayList();

    // -------------------------------------------------------------------------
    // Lifecycle
    // -------------------------------------------------------------------------

    @FXML
    public void initialize() {
        // Setup User Info
        User currentUser = SessionManager.getCurrentUser();
        if (currentUser != null) {
            welcomeLabel.setText("Welcome, " + currentUser.getFullName());
            if (roleLabel != null) roleLabel.setText("Role: " + currentUser.getRole().name());
            if (userEmailLabel != null) userEmailLabel.setText(currentUser.getEmail() != null ? currentUser.getEmail() : "");
        }

        // Initialize Tables
        initResourceTable();
        initBookingTable();
        initTimeCombos();

        // Add Listeners
        searchField.textProperty().addListener((obs, oldText, newText) -> applyResourceFilters());
        filterComboBox.valueProperty().addListener((obs, oldVal, newVal) -> applyResourceFilters());
        filterComboBox.getSelectionModel().selectFirst(); // "All"

        // Load Data
        loadResources();
        loadBookings();

        // Default View
        showBrowseResourcesView();
    }

    private void initResourceTable() {
        resIdCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getResourceId()));
        resNameCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getResourceName()));
        resTypeCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getResourceType().name()));
        resLocationCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getLocation()));
        resCapacityCol.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getCapacity())));
        resStatusCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getStatus().name()));
        
        resourcesTable.setItems(resourceMasterList);
    }

    private void initBookingTable() {
        bkIdCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getBookingId()));
        bkResourceCol.setCellValueFactory(cell -> {
            CampusResource res = cell.getValue().getResource();
            return new SimpleStringProperty(res != null ? res.getResourceName() : "Unknown");
        });
        bkDateCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getBookingDate().toString()));
        bkStartCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getStartTime().toString()));
        bkEndCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEndTime().toString()));
        bkStatusCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getStatus().name()));
        bkNotesCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNotes()));

        bookingsTable.setItems(bookingMasterList);
    }

    private void initTimeCombos() {
        // Populate 30-minute intervals
        ObservableList<String> times = FXCollections.observableArrayList();
        for (int h = 8; h <= 20; h++) {
            times.add(String.format("%02d:00", h));
            times.add(String.format("%02d:30", h));
        }
        startTimeCombo.setItems(times);
        endTimeCombo.setItems(times);
    }

    // -------------------------------------------------------------------------
    // View Switching
    // -------------------------------------------------------------------------

    @FXML
    private void showBrowseResourcesView() {
        browseResourcesView.setVisible(true);
        myBookingsView.setVisible(false);
    }

    @FXML
    private void showMyBookingsView() {
        browseResourcesView.setVisible(false);
        myBookingsView.setVisible(true);
        loadBookings(); // Refresh bookings on view
    }

    // -------------------------------------------------------------------------
    // Quick Filters
    // -------------------------------------------------------------------------

    @FXML private void filterStudyRooms() {
        showBrowseResourcesView();
        filterComboBox.getSelectionModel().select("Study Room");
    }

    @FXML private void filterLaboratories() {
        showBrowseResourcesView();
        filterComboBox.getSelectionModel().select("Laboratory");
    }

    @FXML private void filterEquipment() {
        showBrowseResourcesView();
        filterComboBox.getSelectionModel().select("Equipment");
    }

    @FXML private void filterEventSpaces() {
        showBrowseResourcesView();
        filterComboBox.getSelectionModel().select("Event Space");
    }

    // -------------------------------------------------------------------------
    // Actions & Logic
    // -------------------------------------------------------------------------

    @FXML
    public void loadResources() {
        try {
            List<CampusResource> all = resourceService.getAllResources();
            resourceMasterList.setAll(all);
            applyResourceFilters(); // Re-apply current search/filter
        } catch (FileStorageException e) {
            AlertUtil.showError("Data Error", "Could not load resources.");
        }
    }

    @FXML
    public void loadBookings() {
        User currentUser = SessionManager.getCurrentUser();
        if (currentUser == null) return;

        try {
            List<Booking> myBookings = bookingService.getBookingsForStudent(currentUser.getUserId());
            bookingMasterList.setAll(myBookings);
        } catch (FileStorageException e) {
            AlertUtil.showError("Data Error", "Could not load your bookings.");
        }
    }

    private void applyResourceFilters() {
        String keyword = searchField.getText() == null ? "" : searchField.getText().trim().toLowerCase();
        String selectedFilter = filterComboBox.getValue();

        try {
            List<CampusResource> filtered = resourceService.searchResources(keyword);

            if (selectedFilter != null && !selectedFilter.equals("All")) {
                ResourceType targetType = switch (selectedFilter) {
                    case "Study Room" -> ResourceType.STUDY_ROOM;
                    case "Laboratory" -> ResourceType.LABORATORY;
                    case "Equipment"  -> ResourceType.EQUIPMENT;
                    case "Event Space"-> ResourceType.EVENT_SPACE;
                    default -> null;
                };

                if (targetType != null) {
                    filtered = filtered.stream()
                            .filter(r -> r.getResourceType() == targetType)
                            .toList();
                }
            }

            resourcesTable.getItems().setAll(filtered);
            
        } catch (FileStorageException e) {
            AlertUtil.showError("Data Error", "Error applying filters.");
        }
    }

    @FXML
    private void handleBookResource() {
        CampusResource selected = resourcesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertUtil.showError("Selection Required", "Please select a resource from the table.");
            return;
        }

        LocalDate date = bookingDatePicker.getValue();
        String startStr = startTimeCombo.getValue();
        String endStr = endTimeCombo.getValue();
        String notes = notesField.getText();

        if (date == null || startStr == null || endStr == null) {
            AlertUtil.showError("Incomplete Form", "Please provide a date, start time, and end time.");
            return;
        }

        try {
            LocalTime start = LocalTime.parse(startStr);
            LocalTime end = LocalTime.parse(endStr);

            bookingService.createBooking(SessionManager.getCurrentUser(), selected, date, start, end, notes);

            AlertUtil.showInformation("Booking Successful", "Your booking request has been submitted and is PENDING.");
            
            // Clear form
            bookingDatePicker.setValue(null);
            startTimeCombo.getSelectionModel().clearSelection();
            endTimeCombo.getSelectionModel().clearSelection();
            notesField.clear();

            // Reload data
            loadResources();
            loadBookings();

        } catch (DateTimeParseException e) {
            AlertUtil.showError("Invalid Time", "Please use the HH:mm format for times.");
        } catch (Exception e) {
            AlertUtil.showError("Booking Failed", e.getMessage());
        }
    }

    @FXML
    private void handleCancelBooking() {
        Booking selected = bookingsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertUtil.showError("Selection Required", "Please select a booking to cancel.");
            return;
        }

        boolean confirmed = AlertUtil.showConfirmation("Cancel Booking", 
                "Are you sure you want to cancel booking " + selected.getBookingId() + "?");
        if (!confirmed) return;

        try {
            bookingService.cancelBooking(selected.getBookingId(), SessionManager.getCurrentUser());
            AlertUtil.showInformation("Booking Cancelled", "Your booking has been cancelled.");
            loadBookings(); // Refresh table
        } catch (Exception e) {
            AlertUtil.showError("Cancellation Failed", e.getMessage());
        }
    }

    @FXML
    private void handleLogout() {
        boolean confirmed = AlertUtil.showConfirmation(
                "Logout", "Are you sure you want to log out?");
        if (!confirmed) return;

        authService.logout();
        try {
            SceneManager.switchScene(Constants.Scenes.LOGIN, Constants.APP_NAME + " – Login");
        } catch (IOException e) {
            AlertUtil.showError("Navigation Error", "Could not return to the Login screen.");
        }
    }
}

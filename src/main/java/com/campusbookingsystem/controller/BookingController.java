package com.campusbookingsystem.controller;

import com.campusbookingsystem.model.booking.Booking;
import com.campusbookingsystem.model.enums.BookingStatus;
import com.campusbookingsystem.service.BookingService;
import com.campusbookingsystem.util.AlertUtil;
import com.campusbookingsystem.util.SessionManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ResourceBundle;

/**
 * Controller for the Booking management screen ({@code fxml/booking.fxml}).
 */
public class BookingController implements Initializable {

    @FXML private TextField searchField;
    @FXML private ComboBox<String> filterComboBox;

    @FXML private TableView<Booking> allBookingsTable;
    @FXML private TableColumn<Booking, String> bIdCol;
    @FXML private TableColumn<Booking, String> bUserCol;
    @FXML private TableColumn<Booking, String> bResourceCol;
    @FXML private TableColumn<Booking, LocalDate> bDateCol;
    @FXML private TableColumn<Booking, LocalTime> bStartCol;
    @FXML private TableColumn<Booking, LocalTime> bEndCol;
    @FXML private TableColumn<Booking, String> bStatusCol;

    @FXML private Button approveButton;
    @FXML private Button rejectButton;
    @FXML private Button cancelButton;
    @FXML private Button deleteButton;

    private final BookingService bookingService = new BookingService();

    private ObservableList<Booking> bookingList = FXCollections.observableArrayList();
    private FilteredList<Booking> filteredList;

    private Booking selectedBooking = null;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupTable();
        setupFilters();
        loadBookings();

        filterComboBox.setItems(FXCollections.observableArrayList(
                "ALL",
                BookingStatus.PENDING.name(),
                BookingStatus.APPROVED.name(),
                BookingStatus.REJECTED.name(),
                BookingStatus.CANCELLED.name(),
                BookingStatus.COMPLETED.name()
        ));
        filterComboBox.setValue("ALL");
    }

    private void setupTable() {
        bIdCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        bUserCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getUser().getUsername()));
        bResourceCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getResource().getResourceName()));
        bDateCol.setCellValueFactory(new PropertyValueFactory<>("bookingDate"));
        bStartCol.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        bEndCol.setCellValueFactory(new PropertyValueFactory<>("endTime"));
        bStatusCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStatus().name()));

        allBookingsTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                selectedBooking = newSel;
            }
        });
    }

    private void setupFilters() {
        filteredList = new FilteredList<>(bookingList, p -> true);
        searchField.textProperty().addListener((obs, oldVal, newVal) -> updateFilter());
        filterComboBox.valueProperty().addListener((obs, oldVal, newVal) -> updateFilter());
        allBookingsTable.setItems(filteredList);
    }

    private void updateFilter() {
        String search = searchField.getText() == null ? "" : searchField.getText().toLowerCase();
        String filter = filterComboBox.getValue();

        filteredList.setPredicate(booking -> {
            boolean matchesSearch = booking.getBookingId().toLowerCase().contains(search)
                    || booking.getUser().getUsername().toLowerCase().contains(search)
                    || booking.getResource().getResourceName().toLowerCase().contains(search);

            boolean matchesFilter = "ALL".equals(filter) || booking.getStatus().name().equals(filter);

            return matchesSearch && matchesFilter;
        });
    }

    @FXML
    public void loadBookings() {
        try {
            bookingList.setAll(bookingService.getBookingHistory());
        } catch (Exception e) {
            AlertUtil.showError("Data Error", "Could not load bookings.");
        }
    }

    @FXML
    private void handleApprove() {
        if (selectedBooking == null) {
            AlertUtil.showWarning("Selection Error", "Please select a booking.");
            return;
        }
        try {
            bookingService.approveBooking(selectedBooking.getBookingId(), SessionManager.getCurrentUser());
            AlertUtil.showInformation("Success", "Booking approved.");
            loadBookings();
        } catch (Exception e) {
            AlertUtil.showError("Error", e.getMessage());
        }
    }

    @FXML
    private void handleReject() {
        if (selectedBooking == null) {
            AlertUtil.showWarning("Selection Error", "Please select a booking.");
            return;
        }
        try {
            bookingService.rejectBooking(selectedBooking.getBookingId(), SessionManager.getCurrentUser());
            AlertUtil.showInformation("Success", "Booking rejected.");
            loadBookings();
        } catch (Exception e) {
            AlertUtil.showError("Error", e.getMessage());
        }
    }

    @FXML
    private void handleCancel() {
        if (selectedBooking == null) {
            AlertUtil.showWarning("Selection Error", "Please select a booking.");
            return;
        }
        try {
            if (selectedBooking.getStatus() != BookingStatus.PENDING && selectedBooking.getStatus() != BookingStatus.APPROVED) {
                AlertUtil.showWarning("Error", "Can only cancel PENDING or APPROVED bookings.");
                return;
            }
            bookingService.adminCancelBooking(selectedBooking.getBookingId(), SessionManager.getCurrentUser());
            AlertUtil.showInformation("Success", "Booking cancelled.");
            loadBookings();
        } catch (Exception e) {
            AlertUtil.showError("Error", e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        if (selectedBooking == null) {
            AlertUtil.showWarning("Selection Error", "Please select a booking.");
            return;
        }
        boolean confirm = AlertUtil.showConfirmation("Confirm Deletion", "Are you sure you want to delete this booking?");
        if (confirm) {
            try {
                bookingService.deleteBooking(selectedBooking.getBookingId(), SessionManager.getCurrentUser());
                AlertUtil.showInformation("Success", "Booking deleted.");
                loadBookings();
            } catch (Exception e) {
                AlertUtil.showError("Error", e.getMessage());
            }
        }
    }
}

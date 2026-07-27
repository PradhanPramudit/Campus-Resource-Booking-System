package com.campusbookingsystem.controller;

import com.campusbookingsystem.model.log.ActivityLog;
import com.campusbookingsystem.service.ActivityLogService;
import com.campusbookingsystem.util.AlertUtil;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

/**
 * Controller for the Activity Logs screen ({@code fxml/activity_logs.fxml}).
 */
public class ActivityLogsController implements Initializable {

    @FXML private TextField searchField;
    @FXML private TableView<ActivityLog> logsTable;
    @FXML private TableColumn<ActivityLog, String> logTimeCol;
    @FXML private TableColumn<ActivityLog, String> logUserCol;
    @FXML private TableColumn<ActivityLog, String> logActionCol;

    private final ActivityLogService activityLogService = new ActivityLogService();

    private ObservableList<ActivityLog> logList = FXCollections.observableArrayList();
    private FilteredList<ActivityLog> filteredList;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupTable();
        setupFilters();
        loadLogs();
    }

    private void setupTable() {
        logTimeCol.setCellValueFactory(cellData -> {
            LocalDateTime dt = cellData.getValue().getTimestamp();
            return new SimpleStringProperty(dt != null ? dt.format(FORMATTER) : "");
        });
        logUserCol.setCellValueFactory(new PropertyValueFactory<>("userId"));
        logActionCol.setCellValueFactory(new PropertyValueFactory<>("activity"));

        // Sort descending by default
        logsTable.getSortOrder().add(logTimeCol);
        logTimeCol.setSortType(TableColumn.SortType.DESCENDING);
    }

    private void setupFilters() {
        filteredList = new FilteredList<>(logList, p -> true);
        searchField.textProperty().addListener((obs, oldVal, newVal) -> updateFilter());
        logsTable.setItems(filteredList);
    }

    private void updateFilter() {
        String search = searchField.getText() == null ? "" : searchField.getText().toLowerCase();

        filteredList.setPredicate(log -> {
            if (search.isEmpty()) return true;
            return log.getUserId().toLowerCase().contains(search)
                    || log.getActivity().toLowerCase().contains(search);
        });
    }

    @FXML
    public void loadLogs() {
        try {
            logList.setAll(activityLogService.getAllLogs());
            logsTable.sort();
        } catch (Exception e) {
            AlertUtil.showError("Data Error", "Could not load activity logs.");
        }
    }
}

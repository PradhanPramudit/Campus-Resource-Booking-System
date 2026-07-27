package com.campusbookingsystem.controller;

import com.campusbookingsystem.model.enums.ResourceStatus;
import com.campusbookingsystem.model.enums.ResourceType;
import com.campusbookingsystem.model.resource.CampusResource;
import com.campusbookingsystem.model.resource.Equipment;
import com.campusbookingsystem.model.resource.EventSpace;
import com.campusbookingsystem.model.resource.Laboratory;
import com.campusbookingsystem.model.resource.StudyRoom;
import com.campusbookingsystem.service.ActivityLogService;
import com.campusbookingsystem.service.ResourceService;
import com.campusbookingsystem.util.AlertUtil;
import com.campusbookingsystem.util.IDGenerator;
import com.campusbookingsystem.util.SessionManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller for the Resource management screen ({@code fxml/resource.fxml}).
 */
public class ResourceController implements Initializable {

    @FXML private Label formTitleLabel;
    @FXML private TextField resourceNameField;
    @FXML private ComboBox<String> resourceTypeCombo;
    @FXML private TextField locationField;
    @FXML private TextField capacityField;
    @FXML private ComboBox<String> statusCombo;

    @FXML private TextField searchField;
    @FXML private Button searchButton;

    @FXML private TableView<CampusResource> resourceTable;
    @FXML private TableColumn<CampusResource, String> rIdCol;
    @FXML private TableColumn<CampusResource, String> rNameCol;
    @FXML private TableColumn<CampusResource, String> rTypeCol;
    @FXML private TableColumn<CampusResource, String> rLocationCol;
    @FXML private TableColumn<CampusResource, Integer> rCapCol;
    @FXML private TableColumn<CampusResource, String> rStatusCol;

    @FXML private Button saveResourceButton;
    @FXML private Button clearResourceButton;
    @FXML private Button editResourceButton;
    @FXML private Button deleteResourceButton;

    private final ResourceService resourceService = new ResourceService();
    private final ActivityLogService activityLogService = new ActivityLogService();

    private ObservableList<CampusResource> resourceList = FXCollections.observableArrayList();
    private FilteredList<CampusResource> filteredList;

    private CampusResource selectedResource = null;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupTable();
        setupFilters();
        loadResources();

        resourceTypeCombo.setItems(FXCollections.observableArrayList(
                ResourceType.STUDY_ROOM.name(),
                ResourceType.LABORATORY.name(),
                ResourceType.EQUIPMENT.name(),
                ResourceType.EVENT_SPACE.name()
        ));

        statusCombo.setItems(FXCollections.observableArrayList(
                ResourceStatus.AVAILABLE.name(),
                ResourceStatus.RESERVED.name(),
                ResourceStatus.BOOKED.name(),
                ResourceStatus.MAINTENANCE.name()
        ));
    }

    private void setupTable() {
        rIdCol.setCellValueFactory(new PropertyValueFactory<>("resourceId"));
        rNameCol.setCellValueFactory(new PropertyValueFactory<>("resourceName"));
        rTypeCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getResourceType().name()));
        rLocationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        rCapCol.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        rStatusCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStatus().name()));

        resourceTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                selectedResource = newSel;
            }
        });
    }

    private void setupFilters() {
        filteredList = new FilteredList<>(resourceList, p -> true);
        searchField.textProperty().addListener((obs, oldVal, newVal) -> updateFilter());
        resourceTable.setItems(filteredList);
    }

    private void updateFilter() {
        String search = searchField.getText() == null ? "" : searchField.getText().toLowerCase();

        filteredList.setPredicate(res -> {
            if (search.isEmpty()) return true;
            return res.getResourceName().toLowerCase().contains(search)
                    || res.getResourceId().toLowerCase().contains(search)
                    || res.getLocation().toLowerCase().contains(search);
        });
    }

    public void loadResources() {
        try {
            resourceList.setAll(resourceService.getAllResources());
        } catch (Exception e) {
            AlertUtil.showError("Data Error", "Could not load resources.");
        }
    }

    @FXML
    private void handleSaveResource() {
        String name = resourceNameField.getText();
        String location = locationField.getText();
        String capacityStr = capacityField.getText();
        String typeStr = resourceTypeCombo.getValue();
        String statusStr = statusCombo.getValue();

        if (name == null || name.isBlank() || location == null || location.isBlank()
                || capacityStr == null || capacityStr.isBlank() || typeStr == null || statusStr == null) {
            AlertUtil.showWarning("Validation Error", "Please fill in all required fields.");
            return;
        }

        int capacity;
        try {
            capacity = Integer.parseInt(capacityStr);
            if (capacity <= 0) {
                AlertUtil.showWarning("Validation Error", "Capacity must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            AlertUtil.showWarning("Validation Error", "Capacity must be a valid number.");
            return;
        }

        try {
            ResourceType type = ResourceType.valueOf(typeStr);
            ResourceStatus status = ResourceStatus.valueOf(statusStr);

            if (selectedResource == null) {
                String newId = IDGenerator.generateResourceId();
                CampusResource newRes = createResourceInstance(type, newId, name, location, capacity, status);
                resourceService.addResource(newRes);
                activityLogService.logActivity(SessionManager.getCurrentUser(), "Added resource: " + name);
                AlertUtil.showInformation("Success", "Resource added successfully.");
            } else {
                // Edit existing
                // Cannot change type of an existing resource easily due to subclassing, so we prevent it or recreate
                if (selectedResource.getResourceType() != type) {
                    AlertUtil.showWarning("Validation Error", "Cannot change resource type. Delete and recreate instead.");
                    return;
                }
                
                selectedResource.setResourceName(name);
                selectedResource.setLocation(location);
                selectedResource.setCapacity(capacity);
                selectedResource.setStatus(status);
                
                resourceService.updateResource(selectedResource);
                activityLogService.logActivity(SessionManager.getCurrentUser(), "Edited resource: " + selectedResource.getResourceId());
                AlertUtil.showInformation("Success", "Resource updated successfully.");
            }
            loadResources();
            handleClearForm();
        } catch (Exception e) {
            AlertUtil.showError("Save Error", e.getMessage());
        }
    }

    private CampusResource createResourceInstance(ResourceType type, String id, String name, String loc, int cap, ResourceStatus status) {
        // We use default empty booking rules for new resources
        switch (type) {
            case STUDY_ROOM:
                return new StudyRoom(id, name, loc, cap, "", status, true, false);
            case LABORATORY:
                return new Laboratory(id, name, loc, cap, "", status, "General", true);
            case EQUIPMENT:
                return new Equipment(id, name, loc, cap, "", status, "None", "Good");
            case EVENT_SPACE:
                return new EventSpace(id, name, loc, cap, "", status, true, true);
            default:
                throw new IllegalArgumentException("Unknown type");
        }
    }

    @FXML
    private void handleClearForm() {
        selectedResource = null;
        formTitleLabel.setText("Add Resource");
        resourceNameField.clear();
        locationField.clear();
        capacityField.clear();
        resourceTypeCombo.setValue(null);
        resourceTypeCombo.setDisable(false);
        statusCombo.setValue(null);
    }

    @FXML
    private void handleEditResource() {
        if (selectedResource == null) {
            AlertUtil.showWarning("Selection Error", "Please select a resource to edit.");
            return;
        }
        formTitleLabel.setText("Edit Resource");
        resourceNameField.setText(selectedResource.getResourceName());
        locationField.setText(selectedResource.getLocation());
        capacityField.setText(String.valueOf(selectedResource.getCapacity()));
        resourceTypeCombo.setValue(selectedResource.getResourceType().name());
        resourceTypeCombo.setDisable(true); // Disable changing type
        statusCombo.setValue(selectedResource.getStatus().name());
    }

    @FXML
    private void handleDeleteResource() {
        if (selectedResource == null) {
            AlertUtil.showWarning("Selection Error", "Please select a resource to delete.");
            return;
        }

        boolean confirm = AlertUtil.showConfirmation("Confirm Deletion", "Are you sure you want to delete resource " + selectedResource.getResourceId() + "?");
        if (confirm) {
            try {
                resourceService.deleteResource(selectedResource.getResourceId());
                activityLogService.logActivity(SessionManager.getCurrentUser(), "Deleted resource: " + selectedResource.getResourceId());
                AlertUtil.showInformation("Success", "Resource deleted successfully.");
                loadResources();
                handleClearForm();
            } catch (Exception e) {
                AlertUtil.showError("Delete Error", "Could not delete resource.");
            }
        }
    }
}

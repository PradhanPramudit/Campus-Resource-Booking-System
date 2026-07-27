package com.campusbookingsystem.controller;

import com.campusbookingsystem.model.enums.Role;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.service.ActivityLogService;
import com.campusbookingsystem.service.UserService;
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
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller for the User Management screen ({@code fxml/user_management.fxml}).
 */
public class UserManagementController implements Initializable {

    @FXML private Label userFormTitleLabel;
    @FXML private TextField fullNameField;
    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private ComboBox<String> roleComboBox;

    @FXML private TextField searchField;
    @FXML private ComboBox<String> roleFilterCombo;

    @FXML private TableView<User> userTable;
    @FXML private TableColumn<User, String> uIdCol;
    @FXML private TableColumn<User, String> uNameCol;
    @FXML private TableColumn<User, String> uUsernameCol;
    @FXML private TableColumn<User, String> uEmailCol;
    @FXML private TableColumn<User, String> uRoleCol;

    @FXML private Button saveUserButton;
    @FXML private Button clearUserButton;
    @FXML private Button editUserButton;
    @FXML private Button deleteUserButton;

    private final UserService userService = new UserService();
    private final ActivityLogService activityLogService = new ActivityLogService();

    private ObservableList<User> userList = FXCollections.observableArrayList();
    private FilteredList<User> filteredList;

    private User selectedUser = null;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupTable();
        setupFilters();
        loadUsers();

        roleComboBox.setItems(FXCollections.observableArrayList("STUDENT", "STAFF", "ADMIN"));
    }

    private void setupTable() {
        uIdCol.setCellValueFactory(new PropertyValueFactory<>("userId"));
        uNameCol.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        uUsernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));
        uEmailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        uRoleCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRole().name()));

        userTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                selectedUser = newSel;
            }
        });
    }

    private void setupFilters() {
        roleFilterCombo.setItems(FXCollections.observableArrayList("ALL", "STUDENT", "STAFF", "ADMIN"));
        roleFilterCombo.setValue("ALL");

        filteredList = new FilteredList<>(userList, p -> true);

        searchField.textProperty().addListener((obs, oldVal, newVal) -> updateFilter());
        roleFilterCombo.valueProperty().addListener((obs, oldVal, newVal) -> updateFilter());

        userTable.setItems(filteredList);
    }

    private void updateFilter() {
        String search = searchField.getText() == null ? "" : searchField.getText().toLowerCase();
        String roleFilter = roleFilterCombo.getValue();

        filteredList.setPredicate(user -> {
            boolean matchesSearch = user.getFullName().toLowerCase().contains(search)
                    || user.getUsername().toLowerCase().contains(search)
                    || user.getUserId().toLowerCase().contains(search);

            boolean matchesRole = "ALL".equals(roleFilter) || user.getRole().name().equals(roleFilter);

            return matchesSearch && matchesRole;
        });
    }

    public void loadUsers() {
        try {
            userList.setAll(userService.getAllUsers());
        } catch (Exception e) {
            AlertUtil.showError("Data Error", "Could not load users.");
        }
    }

    @FXML
    private void handleSaveUser() {
        String name = fullNameField.getText();
        String username = usernameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String roleStr = roleComboBox.getValue();

        if (name == null || name.isBlank() || username == null || username.isBlank()
                || email == null || email.isBlank() || roleStr == null) {
            AlertUtil.showWarning("Validation Error", "Please fill in all required fields.");
            return;
        }
        
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            AlertUtil.showWarning("Validation Error", "Invalid email format.");
            return;
        }

        try {
            if (selectedUser == null) {
                // Add new user
                if (password == null || password.length() < 8) {
                    AlertUtil.showWarning("Validation Error", "Password must be at least 8 characters.");
                    return;
                }
                userService.addUser(name, username, email, password, Role.valueOf(roleStr));
                activityLogService.logActivity(SessionManager.getCurrentUser(), "Added user: " + username);
                AlertUtil.showInformation("Success", "User added successfully.");
            } else {
                // Edit existing user
                selectedUser.setFullName(name);
                selectedUser.setEmail(email);
                selectedUser.setRole(Role.valueOf(roleStr));
                // We do not update password or username here for simplicity, or we update if provided
                userService.updateUser(selectedUser);
                activityLogService.logActivity(SessionManager.getCurrentUser(), "Edited user: " + selectedUser.getUsername());
                AlertUtil.showInformation("Success", "User updated successfully.");
            }
            loadUsers();
            handleClearForm();
        } catch (Exception e) {
            AlertUtil.showError("Save Error", e.getMessage());
        }
    }

    @FXML
    private void handleClearForm() {
        selectedUser = null;
        userFormTitleLabel.setText("Add User");
        fullNameField.clear();
        usernameField.clear();
        usernameField.setDisable(false);
        emailField.clear();
        passwordField.clear();
        passwordField.setDisable(false);
        roleComboBox.setValue(null);
    }

    @FXML
    private void handleEditUser() {
        if (selectedUser == null) {
            AlertUtil.showWarning("Selection Error", "Please select a user to edit.");
            return;
        }
        userFormTitleLabel.setText("Edit User");
        fullNameField.setText(selectedUser.getFullName());
        usernameField.setText(selectedUser.getUsername());
        usernameField.setDisable(true); // Cannot change username
        emailField.setText(selectedUser.getEmail());
        passwordField.clear();
        passwordField.setDisable(true); // Do not change password from here
        roleComboBox.setValue(selectedUser.getRole().name());
    }

    @FXML
    private void handleDeleteUser() {
        if (selectedUser == null) {
            AlertUtil.showWarning("Selection Error", "Please select a user to delete.");
            return;
        }
        
        if (selectedUser.getUserId().equals(SessionManager.getCurrentUser().getUserId())) {
            AlertUtil.showWarning("Action Denied", "You cannot delete your own account.");
            return;
        }

        boolean confirm = AlertUtil.showConfirmation("Confirm Deletion", "Are you sure you want to delete user " + selectedUser.getUsername() + "?");
        if (confirm) {
            try {
                userService.deleteUser(selectedUser.getUserId());
                activityLogService.logActivity(SessionManager.getCurrentUser(), "Deleted user: " + selectedUser.getUsername());
                AlertUtil.showInformation("Success", "User deleted successfully.");
                loadUsers();
                handleClearForm();
            } catch (Exception e) {
                AlertUtil.showError("Delete Error", "Could not delete user.");
            }
        }
    }
}

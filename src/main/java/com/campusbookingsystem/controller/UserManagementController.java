package com.campusbookingsystem.controller;

import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller for the User Management screen ({@code fxml/user_management.fxml}).
 *
 * <p>Allows administrators to create, update, deactivate, and delete user
 * accounts. Business logic and role-based access control will be added in a
 * later phase.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class UserManagementController implements Initializable {

    /**
     * Called automatically by the JavaFX runtime after the FXML has been loaded
     * and all {@code @FXML}-annotated fields have been injected.
     *
     * @param location  the URL of the FXML document (may be {@code null})
     * @param resources the resource bundle for the FXML (may be {@code null})
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Phase 2 – populate user table, bind role filters and action buttons
    }
}

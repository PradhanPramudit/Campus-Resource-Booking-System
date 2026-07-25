package com.campusbookingsystem.controller;

import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller for the Admin Dashboard screen ({@code fxml/admin_dashboard.fxml}).
 *
 * <p>Provides system administrators with full oversight of users, resources,
 * and bookings, as well as access to activity logs. Business logic will be
 * added in a later phase.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class AdminDashboardController implements Initializable {

    /**
     * Called automatically by the JavaFX runtime after the FXML has been loaded
     * and all {@code @FXML}-annotated fields have been injected.
     *
     * @param location  the URL of the FXML document (may be {@code null})
     * @param resources the resource bundle for the FXML (may be {@code null})
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Phase 2 – load system statistics, bind user/resource/booking tables
    }
}

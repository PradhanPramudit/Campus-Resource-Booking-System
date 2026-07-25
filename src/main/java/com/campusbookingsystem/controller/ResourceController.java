package com.campusbookingsystem.controller;

import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller for the Resource management screen ({@code fxml/resource.fxml}).
 *
 * <p>Enables authorised users to view, add, edit, and delete campus resources
 * (e.g. study rooms, labs, equipment). Business logic will be added in a
 * later phase.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class ResourceController implements Initializable {

    /**
     * Called automatically by the JavaFX runtime after the FXML has been loaded
     * and all {@code @FXML}-annotated fields have been injected.
     *
     * @param location  the URL of the FXML document (may be {@code null})
     * @param resources the resource bundle for the FXML (may be {@code null})
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Phase 2 – load resource list from CSV, populate TableView
    }
}

package com.campusbookingsystem.main;

import com.campusbookingsystem.service.DataInitializerService;
import com.campusbookingsystem.util.Constants;
import com.campusbookingsystem.util.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Entry point of the IIMS UniVerse – Campus Resource &amp; Study Space Booking System.
 *
 * <p>Startup sequence:
 * <ol>
 *   <li>Initialise {@link SceneManager} with the primary {@link Stage}.</li>
 *   <li>Seed default user accounts via {@link DataInitializerService} if the
 *       data store is empty.</li>
 *   <li>Load and display {@code Login.fxml}.</li>
 * </ol>
 * </p>
 *
 * @author  IIMS Development Team
 * @version 5.0-SNAPSHOT (Phase 5)
 */
public class CampusBookingApplication extends Application {

    /**
     * JavaFX lifecycle method called after the runtime is ready.
     *
     * @param primaryStage the primary window provided by the JavaFX runtime
     * @throws Exception if startup fails (FXML load error, I/O error, etc.)
     */
    @Override
    public void start(Stage primaryStage) throws Exception {

        // 1. Wire the SceneManager to the primary stage
        SceneManager.init(primaryStage);

        // 2. Seed default users and resources if their CSVs are empty
        try {
            DataInitializerService initializer = new DataInitializerService();
            initializer.seedDefaultUsers();
            initializer.seedDefaultResources();
        } catch (Exception e) {
            // Non-fatal: log to stderr and continue; user can still log in if
            // the CSV already has data, or the error will surface on login.
            System.err.println("[WARN] Could not seed default data: " + e.getMessage());
        }

        // 3. Show Login screen
        SceneManager.switchScene(Constants.Scenes.LOGIN, Constants.APP_NAME + " – Login");
        primaryStage.show();
    }

    /**
     * Application entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        launch(args);
    }
}

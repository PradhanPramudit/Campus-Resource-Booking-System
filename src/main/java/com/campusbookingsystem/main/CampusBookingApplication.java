package com.campusbookingsystem.main;

import com.campusbookingsystem.util.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Entry point of the IIMS UniVerse – Campus Resource &amp; Study Space Booking System.
 *
 * <p>This class bootstraps the JavaFX runtime and delegates stage / scene
 * initialisation to {@link SceneManager}.  Business logic and authentication
 * are intentionally absent in Phase 1.</p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public class CampusBookingApplication extends Application {

    /**
     * JavaFX lifecycle method called after the runtime is ready.
     *
     * @param primaryStage the primary window provided by the JavaFX runtime
     * @throws Exception if the initial FXML scene cannot be loaded
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        SceneManager.init(primaryStage);
        SceneManager.switchScene("fxml/Login.fxml", "IIMS UniVerse – Login");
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

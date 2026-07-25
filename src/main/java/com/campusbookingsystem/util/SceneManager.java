package com.campusbookingsystem.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

/**
 * Centralised scene-switching utility for the IIMS UniVerse application.
 *
 * <p>All navigation between screens must go through this class so that the
 * primary {@link Stage} reference is kept in one place and the application
 * stylesheet is applied consistently to every scene.</p>
 *
 * <p>Usage example:
 * <pre>{@code
 *   // In the application start() method:
 *   SceneManager.init(primaryStage);
 *   SceneManager.switchScene("fxml/Login.fxml", "IIMS UniVerse – Login");
 *
 *   // From any controller:
 *   SceneManager.switchScene("fxml/student_dashboard.fxml", "Student Dashboard");
 * }</pre>
 * </p>
 *
 * @author  IIMS Development Team
 * @version 1.0-SNAPSHOT (Phase 1)
 */
public final class SceneManager {

    /** The singleton primary stage managed by this utility. */
    private static Stage primaryStage;

    /** Default width for all scenes, in logical pixels. */
    private static final double DEFAULT_WIDTH  = 1280.0;

    /** Default height for all scenes, in logical pixels. */
    private static final double DEFAULT_HEIGHT = 720.0;

    /** Classpath prefix used when resolving FXML and CSS resources. */
    private static final String RESOURCE_BASE = "/";

    /** Relative path to the global application stylesheet. */
    private static final String CSS_PATH = "css/main.css";

    // -------------------------------------------------------------------------
    // Private constructor – utility class, not instantiable
    // -------------------------------------------------------------------------

    private SceneManager() {
        throw new UnsupportedOperationException("SceneManager is a utility class and cannot be instantiated.");
    }

    // -------------------------------------------------------------------------
    // Public API
    // -------------------------------------------------------------------------

    /**
     * Initialises the manager with the application's primary stage.
     *
     * <p>Must be called once from {@code Application#start(Stage)} before any
     * call to {@link #switchScene(String, String)}.</p>
     *
     * @param stage the primary {@link Stage} provided by the JavaFX runtime
     * @throws NullPointerException if {@code stage} is {@code null}
     */
    public static void init(Stage stage) {
        primaryStage = Objects.requireNonNull(stage, "primaryStage must not be null");
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);
    }

    /**
     * Loads an FXML file and replaces the current scene on the primary stage.
     *
     * <p>The FXML path is resolved relative to the classpath root
     * {@value #RESOURCE_BASE}.  For example, passing {@code "fxml/Login.fxml"}
     * resolves to {@code /com/campusbookingsystem/fxml/Login.fxml}.</p>
     *
     * @param fxmlPath relative path to the FXML resource (e.g. {@code "fxml/Login.fxml"})
     * @param title    window title to display on the primary stage
     * @throws IOException           if the FXML resource cannot be found or parsed
     * @throws IllegalStateException if {@link #init(Stage)} has not been called yet
     */
    public static void switchScene(String fxmlPath, String title) throws IOException {
        ensureInitialised();

        URL fxmlUrl = SceneManager.class.getResource(RESOURCE_BASE + fxmlPath);
        if (fxmlUrl == null) {
            throw new IOException("FXML resource not found on classpath: " + RESOURCE_BASE + fxmlPath);
        }

        FXMLLoader loader = new FXMLLoader(fxmlUrl);
        Parent root = loader.load();

        Scene scene = new Scene(root, DEFAULT_WIDTH, DEFAULT_HEIGHT);
        applyStylesheet(scene);

        primaryStage.setTitle(title);
        primaryStage.setScene(scene);
    }

    /**
     * Loads an FXML file and replaces the current scene with custom dimensions.
     *
     * @param fxmlPath relative path to the FXML resource
     * @param title    window title to display on the primary stage
     * @param width    desired scene width in logical pixels
     * @param height   desired scene height in logical pixels
     * @throws IOException           if the FXML resource cannot be found or parsed
     * @throws IllegalStateException if {@link #init(Stage)} has not been called yet
     */
    public static void switchScene(String fxmlPath, String title, double width, double height)
            throws IOException {
        ensureInitialised();

        URL fxmlUrl = SceneManager.class.getResource(RESOURCE_BASE + fxmlPath);
        if (fxmlUrl == null) {
            throw new IOException("FXML resource not found on classpath: " + RESOURCE_BASE + fxmlPath);
        }

        FXMLLoader loader = new FXMLLoader(fxmlUrl);
        Parent root = loader.load();

        Scene scene = new Scene(root, width, height);
        applyStylesheet(scene);

        primaryStage.setTitle(title);
        primaryStage.setScene(scene);
    }

    /**
     * Returns the primary stage managed by this utility.
     *
     * @return the primary {@link Stage}
     * @throws IllegalStateException if {@link #init(Stage)} has not been called yet
     */
    public static Stage getPrimaryStage() {
        ensureInitialised();
        return primaryStage;
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Applies the global application stylesheet to the given scene.
     * Silently skips if the CSS file cannot be found on the classpath.
     *
     * @param scene the scene to style
     */
    private static void applyStylesheet(Scene scene) {
        URL cssUrl = SceneManager.class.getResource(RESOURCE_BASE + CSS_PATH);
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }
    }

    /**
     * Guards all public methods against use before {@link #init(Stage)} is called.
     *
     * @throws IllegalStateException if the primary stage has not been set
     */
    private static void ensureInitialised() {
        if (primaryStage == null) {
            throw new IllegalStateException(
                    "SceneManager has not been initialised. Call SceneManager.init(stage) first.");
        }
    }
}

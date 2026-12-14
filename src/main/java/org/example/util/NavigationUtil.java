package org.example.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.logging.Level;
import java.util.logging.Logger;

public class NavigationUtil {

    private static final Logger logger = Logger.getLogger(NavigationUtil.class.getName());

    // Utility class නිසා private constructor
    private NavigationUtil() {
        throw new IllegalStateException("Utility class");
    }

    public static void navigateTo(String fxmlPath, String title, Stage currentStage) {
        try {
            FXMLLoader loader = new FXMLLoader(NavigationUtil.class.getResource(fxmlPath));
            Parent root = loader.load();
            currentStage.setTitle("ReTech - " + title);
            currentStage.setScene(new Scene(root, 1280, 720));
            currentStage.centerOnScreen();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Navigation error: {0}", e.getMessage());
        }
    }
}
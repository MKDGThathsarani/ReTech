package org.example.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NavigationUtil {
    public static void navigateTo(String fxmlPath, String title, Stage currentStage) {
        try {
            FXMLLoader loader = new FXMLLoader(NavigationUtil.class.getResource(fxmlPath));
            Parent root = loader.load();
            currentStage.setTitle("ReTech - " + title);
            currentStage.setScene(new Scene(root));
            // currentStage.show(); ← මේක අයින් කරන්න
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
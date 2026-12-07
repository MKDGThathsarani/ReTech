package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Starter extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // 1. Login.fxml එක load කරගන්නවා
        Parent root = FXMLLoader.load(getClass().getResource("/view/Login.fxml"));

        // 2. Window (Stage) එකේ title එක දානවා
        primaryStage.setTitle("ReTech - Login");

        // 3. Scene එක හදලා stage එකට set කරනවා
        primaryStage.setScene(new Scene(root, 500, 600)); // පොඩි size එකක් දුන්නා හරියට පේන්න

        // 4. Window එක පෙන්නනවා
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
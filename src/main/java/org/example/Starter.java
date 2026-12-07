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

        // 3. Scene එක හදලා stage එකට set කරනවා (Size එක 700x600 ලෙස වෙනස් කළා)
        primaryStage.setScene(new Scene(root, 700, 600));

        // 4. Window එකේ size එක වෙනස් කරන්න බැරි වෙන්න (optional) - ඕන නම් මේක තියන්න
        primaryStage.setResizable(false);

        // 5. Window එක පෙන්නනවා
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
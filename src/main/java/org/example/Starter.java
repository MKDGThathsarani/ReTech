package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Starter extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // මෙතනදී අපි Login.fxml එක load කරනවා
        Parent root = FXMLLoader.load(getClass().getResource("/view/Login.fxml"));

        // Scene එකක් හදලා, ඒකේ title එක දාලා, stage එකට set කරනවා
        primaryStage.setTitle("ReTech - Login");
        primaryStage.setScene(new Scene(root));

        // අන්තිමට window එක පෙන්නනවා
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
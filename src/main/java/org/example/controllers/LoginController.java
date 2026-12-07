package org.example.controllers;

import java.util.logging.Logger;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    private static final Logger logger = Logger.getLogger(LoginController.class.getName());

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;

    @FXML
    public void handleLogin() {
        // මේ පේළි දෙක අනිවාර්යයෙන් තියෙන්න ඕනේ (username සහ password variables)
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if ("admin".equals(username) && "admin123".equals(password)) {
            logger.info("Login Successful!");

            try {
                // Login window එක වහන්න
                javafx.stage.Stage stage = (javafx.stage.Stage) txtUsername.getScene().getWindow();
                stage.close();

                // Dashboard එක load කරන්න
                javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/Dashboard.fxml"));
                javafx.scene.Parent root = loader.load();
                javafx.stage.Stage dashboardStage = new javafx.stage.Stage();
                dashboardStage.setTitle("ReTech - Dashboard");
                dashboardStage.setScene(new javafx.scene.Scene(root));
                dashboardStage.show();

            } catch (Exception e) {
                logger.severe("Dashboard load error: " + e.getMessage()); // මේක දාන්න
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Dashboard load වෙන්නේ නෑ: " + e.getMessage());
                alert.showAndWait();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Failed");
            alert.setContentText("Username or password is incorrect!");
            alert.showAndWait();
        }
    }

    @FXML
    public void handleClear() {
        txtUsername.clear();
        txtPassword.clear();
    }
}
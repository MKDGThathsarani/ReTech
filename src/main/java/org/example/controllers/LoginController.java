package org.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LoginController {
    private static final Logger logger = Logger.getLogger(LoginController.class.getName());

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;

    @FXML
    public void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        logger.log(Level.INFO, "Login attempt for user: {0}", username);

        if ("admin".equals(username) && "admin123".equals(password)) {
            logger.info("Login Successful!");
            try {
                javafx.stage.Stage stage = (javafx.stage.Stage) txtUsername.getScene().getWindow();
                javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/Dashboard.fxml"));
                javafx.scene.Parent root = loader.load();
                stage.setTitle("ReTech - Dashboard");
                stage.setScene(new javafx.scene.Scene(root, 1280, 720));
                stage.centerOnScreen();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Dashboard load error: {0}", e.getMessage());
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
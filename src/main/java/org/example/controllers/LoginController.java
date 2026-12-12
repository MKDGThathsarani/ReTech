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
        // 1. Space තිබ්බොත් ඒක අයින් කරන්න trim() පාවිච්චි කරමු
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        // 2. Debug කරන්න - මොකද type වෙන්නේ කියලා Console එකේ පෙන්නන්න
        System.out.println("Typed Username: [" + username + "]");
        System.out.println("Typed Password: [" + password + "]");

        if ("admin".equals(username) && "admin123".equals(password)) {
            logger.info("Login Successful!");

            try {
                javafx.stage.Stage stage = (javafx.stage.Stage) txtUsername.getScene().getWindow();
                stage.close();

                javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/Dashboard.fxml"));
                javafx.scene.Parent root = loader.load();
                javafx.stage.Stage dashboardStage = new javafx.stage.Stage();
                dashboardStage.setTitle("ReTech - Dashboard");
                dashboardStage.setScene(new javafx.scene.Scene(root));
                dashboardStage.show();

            } catch (Exception e) {
                logger.severe("Dashboard load error: " + e.getMessage());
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
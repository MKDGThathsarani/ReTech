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
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if ("admin".equals(username) && "admin123".equals(password)) {
            // සාර්ථක වුණා නම් Dashboard එකට යන්න (අපි පස්සේ හදමු)
            logger.info("Login Successful!");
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
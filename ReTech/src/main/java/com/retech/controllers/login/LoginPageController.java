package com.retech.controllers.login;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginPageController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        String user = usernameField.getText();
        String pass = passwordField.getText();

        // මෙතන තමයි ඔයාගේ hardcode logic එක ලියන්නේ
        System.out.println("Username: " + user);
        System.out.println("Password: " + pass);

        // උදාහරණයක්:
        // if(user.equals("admin") && pass.equals("admin123")) { ... }
    }

    @FXML
    private void handleClear() {
        usernameField.clear();
        passwordField.clear();
    }
}
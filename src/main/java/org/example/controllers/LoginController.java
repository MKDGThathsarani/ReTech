package org.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblError;

    @FXML
    public void handleLogin() {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        // Document එකේ තියෙන Default Login එක (admin / admin123) check කිරීම
        if ("admin".equals(username) && "admin123".equals(password)) {
            lblError.setText("Login Successful! (Dashboard coming next)");
            lblError.setStyle("-fx-text-fill: green;");
            // මෙතනින් පස්සේ අපි Dashboard එකට navigate කරන code එක දාමු
        } else {
            showAlert("Login Failed", "Username or password is incorrect!");
        }
    }

    @FXML
    public void handleClear() {
        txtUsername.clear();
        txtPassword.clear();
        lblError.setText("");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
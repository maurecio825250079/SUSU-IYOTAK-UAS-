package main.java.controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {
    private static String currentUser = "iyotak";
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML private void handleLogin() {
        String user = System.getenv().getOrDefault("SUKIYOTAK_APP_USER", "iyotak");
        String pass = System.getenv().getOrDefault("SUKIYOTAK_APP_PASSWORD", "admin");
        if (!user.equals(usernameField.getText().trim()) || !pass.equals(passwordField.getText())) {
            errorLabel.setText("Username atau password tidak sesuai."); return;
        }
        currentUser = user;
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/main/resources/dashboard.fxml"));
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setTitle("Suk Iyotak | Dashboard Kasir"); stage.setScene(new Scene(root, 1100, 760)); stage.centerOnScreen();
        } catch (IOException e) { errorLabel.setText("Dashboard gagal dibuka: " + e.getMessage()); }
    }

    public static String getCurrentUser() { return currentUser; }
}

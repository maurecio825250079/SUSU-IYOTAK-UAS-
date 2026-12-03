package main.java.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Optional;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.GridPane;

public final class DatabaseConnection {
    private static volatile String sessionPassword;

    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault("SUKIYOTAK_DB_URL", "jdbc:postgresql://localhost:5432/sukiyotak_uas");
        String user = System.getenv().getOrDefault("SUKIYOTAK_DB_USER", "postgres");
        String password = System.getenv("SUKIYOTAK_DB_PASSWORD");
        if (password == null || password.isBlank()) password = sessionPassword;
        if (password == null || password.isBlank()) {
            password = requestPassword(user);
            sessionPassword = password;
        }
        return DriverManager.getConnection(url, user, password);
    }

    private static String requestPassword(String user) throws SQLException {
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password PostgreSQL");

        GridPane content = new GridPane();
        content.setHgap(10);
        content.setVgap(10);
        content.setPadding(new Insets(12, 0, 0, 0));
        content.add(new Label("Masukkan password PostgreSQL untuk akun '" + user + "':"), 0, 0);
        content.add(passwordField, 0, 1);

        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Koneksi PostgreSQL");
        dialog.setHeaderText("Password database dibutuhkan");
        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        dialog.setResultConverter(button -> button == ButtonType.OK ? passwordField.getText() : null);
        Optional<String> result = dialog.showAndWait();
        if (result.isEmpty() || result.get().isBlank()) {
            throw new SQLException("Password PostgreSQL belum dimasukkan.");
        }
        return result.get();
    }
}

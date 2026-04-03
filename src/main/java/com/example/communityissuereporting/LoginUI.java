package com.example.communityissuereporting;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginUI {

    private VBox layout;

    public LoginUI(Stage primaryStage) {

        Label title = new Label("Admin Login");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Button loginBtn = new Button("Login");
        Button backBtn = new Button("Back");

        loginBtn.setOnAction(e -> {

            String username = usernameField.getText();
            String password = passwordField.getText();

            //Polymorphism:
            User user = new Admin();   // Superclass reference

            if (user.authenticate(username, password)) {

                AdminUI adminUI = new AdminUI(primaryStage);
                Scene scene = new Scene(adminUI.getLayout(), 1100, 800);
                primaryStage.setScene(scene);

            } else {
                showAlert("Login Failed", "Invalid username or password.");
            }
        });

        backBtn.setOnAction(e -> {
            MainMenuUI menu = new MainMenuUI(primaryStage);
            Scene scene = new Scene(menu.getLayout(), 400, 300);
            primaryStage.setScene(scene);
        });

        layout = new VBox(15, title, usernameField, passwordField, loginBtn, backBtn);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-alignment: center;");
    }

    public VBox getLayout() {
        return layout;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
package com.example.communityissuereporting;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainMenuUI {

    private VBox layout; // main container for the menu

    public MainMenuUI(Stage primaryStage) {

        // load the logo
        ImageView logoView = null;
        try {
            Image logoImage = new Image(getClass().getResourceAsStream("/logo.png"));
            logoView = new ImageView(logoImage);
            logoView.setFitWidth(115);
            logoView.setPreserveRatio(true);
        } catch (Exception ex) {
            System.out.println(" Logo image not found! Check resources folder.");
        }

        // App title
        Label title = new Label("Community Issue Reporting");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // Button for citizen side
        Button citizenBtn = new Button("Send Report");
        citizenBtn.setOnAction(e -> {
            CitizenUI citizenUI = new CitizenUI(primaryStage);
            Scene scene = new Scene(citizenUI.getLayout(), 650, 500);
            primaryStage.setScene(scene);
        });

        // Button for admin side (opens login first)
        Button adminBtn = new Button("Admin");
        adminBtn.setOnAction(e -> {
            LoginUI loginUI = new LoginUI(primaryStage);
            Scene scene = new Scene(loginUI.getLayout(), 400, 300);
            primaryStage.setScene(scene);
        });

        // Exit button
        Button exitBtn = new Button("Exit");
        exitBtn.setOnAction(e -> primaryStage.close());

        // Put everything in the menu
        if (logoView != null) {
            layout = new VBox(15, logoView, title, citizenBtn, adminBtn, exitBtn);
        } else {
            layout = new VBox(15, title, citizenBtn, adminBtn, exitBtn);
        }
        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");
    }

    public VBox getLayout() {
        return layout;
    }
}
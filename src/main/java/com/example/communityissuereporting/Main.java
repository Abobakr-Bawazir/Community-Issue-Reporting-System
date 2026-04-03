package com.example.communityissuereporting;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public static Stage PRIMARY_STAGE; // global ref to enforce size everywhere

    @Override
    public void start(Stage primaryStage) {
        PRIMARY_STAGE = primaryStage;

        MainMenuUI menu = new MainMenuUI(primaryStage);
        Scene scene = new Scene(menu.getLayout(), 800, 600); // fixed size
        primaryStage.setScene(scene);

        // enforce fixed window size and center
        primaryStage.setWidth(800);
        primaryStage.setHeight(780);
        primaryStage.setResizable(true);
        primaryStage.centerOnScreen();

        primaryStage.show();
    }

    // helper if you want to switch scenes from other classes:
    public static void setScene(javafx.scene.Parent root) {
        Scene scene = new Scene(root, 800, 600);
        PRIMARY_STAGE.setScene(scene);
        PRIMARY_STAGE.setWidth(800);
        PRIMARY_STAGE.setHeight(600);
        PRIMARY_STAGE.setResizable(false);
        PRIMARY_STAGE.centerOnScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

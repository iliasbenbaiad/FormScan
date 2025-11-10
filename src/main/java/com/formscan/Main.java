package com.formscan;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;

import static com.formscan.database.DatabaseInitializer.*;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        initDatabase();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Accueil.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root);
        stage.setTitle("FormScan ESI");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

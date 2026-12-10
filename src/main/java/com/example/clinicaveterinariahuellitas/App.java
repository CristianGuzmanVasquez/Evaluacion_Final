package com.example.clinicaveterinariahuellitas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("view/hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        scene.getStylesheets().add(App.class.getResource("view/styles.css").toExternalForm());
        stage.setTitle("Clínica Veterinaria Huellitas");
        stage.setScene(scene);
        stage.setResizable(true);
        stage.setWidth(800);
        stage.setHeight(650);
        stage.centerOnScreen();
        stage.show();
    }
}

package org.example.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class test extends Application {
    @Override
    public void start(Stage stage) {
        TextField name = new TextField();
        TextField name2 = new TextField();
        Slider slider = new Slider();
        name2.textProperty().bind(name.textProperty());
        VBox vBox = new VBox(10, name, slider);
        VBox vBox1 = new VBox(10, name2);
        VBox vBox2 = new VBox(50, vBox, vBox1);
        Scene scene = new Scene(vBox2, 300, 200);
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}

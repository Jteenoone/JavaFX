package org.example.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MVC extends Application {
    @Override
    public void start(Stage stage) {
        // Tạo Model, View, Controller
        Model model = new Model();
        Label label = new Label("Giá trị: 0");
        Button button1 = new Button("Tăng");
        Button button2 = new Button("Giảm");

        new Controller(model, label, button1, button2);

        VBox root = new VBox(15, label, button1, button2);
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        stage.setScene(new Scene(root, 250, 150));
        stage.setTitle("MVC");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

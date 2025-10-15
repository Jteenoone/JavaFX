package org.example.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Scene_Graph extends Application {
    @Override
    public void start(Stage stage) {
        Label label = new Label("JavaFX!");
        Button button = new Button("Nhấn vô đây");
        Label notice = new Label("Đã Nhấn");
        notice.setVisible(false);
        button.setOnAction(e -> notice.setVisible(true));
        VBox root = new VBox(10, label, button, notice);
        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Scene Graph");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

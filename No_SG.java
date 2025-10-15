package org.example.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class No_SG extends Application {
    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(300, 200);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.BLACK);
        gc.fillText("JavaFX!", 130, 60);

        gc.setFill(Color.LIGHTGRAY);
        gc.fillRect(100, 100, 100, 40);
        gc.setStroke(Color.BLACK);
        gc.strokeRect(100, 100, 100, 40);
        gc.setFill(Color.BLACK);
        gc.fillText("Nhấn vô đây", 110, 125);

        canvas.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
            double x = e.getX();
            double y = e.getY();

            if (x >= 100 && x <= 200 && y >= 100 && y <= 140) {
                gc.setFill(Color.RED);
                gc.fillText("Đã nhấn nút!", 120, 160);
            }
        });

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root, 300, 200);
        stage.setTitle("No Scene Graph");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

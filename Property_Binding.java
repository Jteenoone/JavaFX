package org.example.javafx;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.converter.NumberStringConverter;

public class Property_Binding extends Application {
    @Override
    public void start(Stage stage) {
        Slider brightnessSlider = new Slider(0, 100, 50);
        brightnessSlider.setShowTickLabels(true);
        brightnessSlider.setShowTickMarks(true);
        TextField valueText = new TextField();
        valueText.setAlignment(Pos.CENTER);
        valueText.setMaxWidth(50);
        valueText.textProperty().bindBidirectional(
                brightnessSlider.valueProperty(), new NumberStringConverter()
        );
        Rectangle background = new Rectangle(300, 150);
        background.fillProperty().bind(
                Bindings.createObjectBinding(
                        () -> Color.gray(brightnessSlider.getValue() / 100.0),
                        brightnessSlider.valueProperty()
                )
        );

        VBox controlBox = new VBox(10, brightnessSlider, valueText);
        controlBox.setAlignment(Pos.CENTER);
//        controlBox.setStyle("-fx-alignment: center;");

        StackPane root = new StackPane(background, controlBox);
        Scene scene = new Scene(root, 350, 200);

        stage.setTitle("Ví dụ Property Binding (Độ sáng)");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

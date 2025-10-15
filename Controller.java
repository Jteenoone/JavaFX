package org.example.javafx;

import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class Controller {
    private Model model;
    private Label label;
    private Button button1;
    private  Button button2;

    public Controller(Model model, Label label, Button button1, Button button2) {
        this.model = model;
        this.label = label;
        this.button1 = button1;
        this.button2 = button2;

        label.textProperty().bind(model.countProperty().asString("Giá trị: %d"));

        // tăng
        button1.setOnAction(e -> model.inc());
        //giảm
        button2.setOnAction(e ->model.dec());
    }
}

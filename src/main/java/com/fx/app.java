/**
 * Fundamentals of JavaFX
 * Building a simple calculator
 * @author Koketso
 * @version 1.0.1
 */

package com.fx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class app extends Application{

    @Override
    public void start(Stage stage){
        stage.setTitle("My first JavaFX application");

        // keypad keys
        Button one = new Button("1");
        Button two = new Button("2");
        Button three = new Button("3");
        Button four = new Button("4");
        Button five = new Button("5");
        Button six = new Button("6");
        Button seven = new Button("7");
        Button eight = new Button("8");
        Button nine = new Button("9");
        Button zero = new Button("0");
        Button comma = new Button(".");

        // arithmetic operands

        Button equalsButton = new Button("=");
        Button addButton = new Button("+");
        Button subButton = new Button("-");
        Button multButton = new Button("×");
        Button divButton = new Button("÷");

        GridPane layout = new GridPane();

        layout.add(one, 0, 0);
        layout.add(two, 1, 0);
        layout.add(three, 2, 0);

        layout.add(four, 0, 1);
        layout.add(five, 1, 1);
        layout.add(six, 2, 1);

        layout.add(seven, 0, 2);
        layout.add(eight, 1, 2);
        layout.add(nine, 2, 2);

        layout.add(zero, 0, 3);
        layout.add(comma, 1, 3);

        layout.setVgap(5);
        layout.setHgap(5);

        Scene scene = new Scene(layout);

        stage.setScene(scene);
        stage.show();
    }

}

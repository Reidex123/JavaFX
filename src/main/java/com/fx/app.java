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
import javafx.scene.layout.VBox;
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

        VBox layout = new VBox(10);

        layout.getChildren().addAll(
            one,
            two,
            three,
            four,
            five,
            six,
            seven,
            eight,
            nine
        );

        Scene scene = new Scene(layout, 400, 250);

        stage.setScene(scene);
        stage.show();
    }

}

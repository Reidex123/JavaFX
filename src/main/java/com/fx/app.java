/**
 * Fundamentals of JavaFX
 * Building a simple calculator
 * @author Koketso
 * @version 1.1.3
 */

package com.fx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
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
        Button zero = new Button("0");
        Button comma = new Button(".");

        // Text field for the calculator
        TextField textField = new TextField();

        textField.setStyle(
            "-fx-padding: 30px 40px;"
        );

        one.setStyle(
            "-fx-padding: 30px 30px;"
        );
        two.setStyle(
            "-fx-padding: 30px 30px;"
        );
        three.setStyle(
            "-fx-padding: 30px 30px;"
        );
        four.setStyle(
            "-fx-padding: 30px 30px;"
        );
        five.setStyle(
            "-fx-padding: 30px 30px;"
        );
        six.setStyle(
            "-fx-padding: 30px 30px;"
        );
        seven.setStyle(
            "-fx-padding: 30px 30px;"
        );
        eight.setStyle(
            "-fx-padding: 30px 30px;"
        );
        nine.setStyle(
            "-fx-padding: 30px 30px;"
        );
        zero.setStyle(
            "-fx-padding: 30px 30px;"
        );
        comma.setStyle(
            "-fx-padding: 30px 30px;"
        );

        // arithmetic operands

        Button equalsButton = new Button("=");
        Button addButton = new Button("+");
        Button subButton = new Button("-");
        Button multButton = new Button("×");
        Button divButton = new Button("÷");

        equalsButton.setStyle(
            "-fx-padding: 30px 30px;"
        );
        addButton.setStyle(
            "-fx-padding: 30px 30px;"
        );
        subButton.setStyle(
            "-fx-padding: 30px 30px;"
        );
        divButton.setStyle(
            "-fx-padding: 30px 30px;"
        );
        multButton.setStyle(
            "-fx-padding: 30px 30px;"
        );

        GridPane layout = new GridPane();
        GridPane screen = new GridPane();
        
        screen.add(textField, 0, 0);
        screen.setAlignment(Pos.TOP_LEFT);

        layout.add(one, 0, 0);
        layout.add(two, 1, 0);
        layout.add(three, 2, 0);
        layout.add(divButton, 3, 0);

        layout.add(four, 0, 1);
        layout.add(five, 1, 1);
        layout.add(six, 2, 1);
        layout.add(multButton, 3, 1);

        layout.add(seven, 0, 2);
        layout.add(eight, 1, 2);
        layout.add(nine, 2, 2);
        layout.add(subButton, 3, 2);

        layout.add(zero, 0, 3);
        layout.add(comma, 1, 3);
        layout.add(equalsButton, 2, 3);
        layout.add(addButton, 3, 3);

        layout.setVgap(5);
        layout.setHgap(5);
        layout.setPadding(new Insets(2.5, 2.5, 2.5, 2.5));

        layout.setAlignment(Pos.BOTTOM_LEFT);
        // final layout of the application 
        VBox finalLayout = new VBox();

        finalLayout.getChildren().addAll(screen, layout);

        Scene scene = new Scene(finalLayout);

        stage.setScene(scene);
        stage.show();
    }

}
/**
 * JavaFX Application design
 * @author Koketso
 * @version 1.0.0
 */

package com.fx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class app extends Application{

    @Override
    public void start(Stage stage){
        Button button = new Button("Click me!");

        StackPane layout = new StackPane();

        layout.getChildren().add(button);
        Scene scene = new Scene(layout, 400, 500);

        stage.setTitle("Window");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

}

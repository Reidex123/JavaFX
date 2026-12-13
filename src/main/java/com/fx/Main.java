/**
 * Entry point of the application
 * @author Koketso
 * @version 1.0.0
 */

package com.fx;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        
        // Starts a separate new javafx thread on the current main thread
        Application.launch(app.class, args);
    }
}
package pt.com.game;

import javafx.application.Application;
import pt.com.game.view.GraphicView;

/**
 * Entry point for the Graphic User Interface mode.
 * Delegates execution to the JavaFX application thread.
 */
public class AppGUI {
    public static void main(String[] args) {
        System.out.println("Launching Lord of the Rings Battle Game in Graphic Mode...");

        // Launch JavaFX application (GraphicView)
        Application.launch(GraphicView.class, args);
    }
}
package pt.com.game;

import javafx.application.Application;
import pt.com.game.view.GraphicView;

/**
 * Application entry point for the GUI version.
 * Launches the JavaFX GraphicView.
 */
public class AppGUI {
    public static void main(String[] args) {
        System.out.println("Launching Lord of the Rings Battle Game in Graphic Mode...");

        // Launch JavaFX application (GraphicView)
        Application.launch(GraphicView.class, args);
    }
}
package pt.com.game;

import javafx.application.Application;
import pt.com.game.view.GraphicView;

public class AppGUI {
    public static void main(String[] args) {
        System.out.println("Iniciando Interface Gráfica...");

        // O método launch é void, basta chamá-lo assim:
        Application.launch(GraphicView.class, args);
    }
}
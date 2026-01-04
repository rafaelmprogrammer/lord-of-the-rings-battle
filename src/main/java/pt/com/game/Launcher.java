package pt.com.game;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Launcher class.
 * Provides a selector window to choose between Console mode and GUI mode.
 */
public class Launcher extends Application {

    public static void main(String[] args) {
        launch(args); // inicia a janela de seleção
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("LOTR: Mode Selector");

        Label label = new Label("How do you want to play today?");
        label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Botão para abrir GUI mode
        Button btnGui = new Button("Graphic Mode (Window)");
        btnGui.setPrefWidth(250);
        btnGui.setOnAction(e -> {
            System.out.println("Starting Graphic Mode...");
            primaryStage.close();
            try {
                new pt.com.game.view.GraphicView().start(new Stage()); // abre a GUI diretamente
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Botão para abrir Console mode
        Button btnConsole = new Button("Console Mode (Terminal)");
        btnConsole.setPrefWidth(250);
        btnConsole.setOnAction(e -> {
            System.out.println("--- Console Mode Activated ---");
            primaryStage.close();
            App.main(new String[]{}); // chama o entry point consola
        });

        VBox layout = new VBox(15, label, btnGui, btnConsole);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 30; -fx-background-color: #ecf0f1;");

        Scene scene = new Scene(layout, 350, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
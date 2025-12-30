package pt.com.game;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pt.com.game.view.GraphicView;

public class Launcher extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("LOTR: Selector");

        Label label = new Label("Como deseja jogar hoje?");
        label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Botão para abrir a GUI que já construímos
        Button btnGui = new Button("Modo Janela (Interface Gráfica)");
        btnGui.setPrefWidth(250);
        btnGui.setOnAction(e -> {
            new GraphicView().start(new Stage()); // Abre a GraphicView
            primaryStage.close(); // Fecha o seletor
        });

        // Botão para abrir o modo consola
        Button btnConsole = new Button("Modo Consola (Terminal)");
        btnConsole.setPrefWidth(250);
        btnConsole.setOnAction(e -> {
            System.out.println("--- Modo Consola Ativado ---");
            primaryStage.close(); // Fecha a janela para libertar o terminal
            App.main(new String[]{}); // Chama o teu App.java original
        });

        VBox layout = new VBox(15, label, btnGui, btnConsole);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 30; -fx-background-color: #ecf0f1;");

        Scene scene = new Scene(layout, 350, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
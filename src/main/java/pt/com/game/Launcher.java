package pt.com.game;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Alert; 

/**
 * Main entry point of the JAR.
 * Allows the user to select between Terminal (Console) or Graphic (JavaFX) execution.
 */
public class Launcher extends Application {


    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("LOTR: Mode Selector");

        // The layout is now built in a separate method for better readability
        VBox layout = createSelectionLayout(primaryStage);

        Scene scene = new Scene(layout, 350, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Builds the main selection layout for the launcher.
     * @param stage The primary stage to be closed upon selection.
     * @return A configured VBox containing the selection UI.
     */
    private VBox createSelectionLayout(Stage stage) {
        Label label = new Label("How do you want to play today?");
        label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Extracted button creation to separate methods
        Button btnGui = createGuiButton(stage);
        Button btnConsole = createConsoleButton(stage);

        VBox layout = new VBox(15, label, btnGui, btnConsole);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 30; -fx-background-color: #ecf0f1;");
        return layout;
    }

    private Button createGuiButton(Stage stage) {
        Button btnGui = new Button("Graphic Mode (Window)");
        btnGui.setPrefWidth(250);
        btnGui.setOnAction(e -> {
            System.out.println("Starting Graphic Mode...");
            stage.close();
            try {
                new pt.com.game.view.GraphicView().start(new Stage());
            } catch (Exception ex) {
                System.err.println("Critical error launching GraphicView: " + ex.getMessage());
                showErrorAlert(ex.getMessage());
            }
        });
        return btnGui;
    }

    private Button createConsoleButton(Stage stage) {
        Button btnConsole = new Button("Console Mode (Terminal)");
        btnConsole.setPrefWidth(250);
        btnConsole.setOnAction(e -> {
            System.out.println("--- Console Mode Activated ---");
            stage.close();
            App.main(new String[]{});
        });
        return btnConsole;
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Launch Error");
        alert.setHeaderText("Could not start Graphic Mode");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
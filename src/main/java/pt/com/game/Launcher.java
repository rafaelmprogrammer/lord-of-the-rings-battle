package pt.com.game;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import pt.com.game.view.AppIcons;

/**
 * Main entry point of the JAR.
 * Allows the user to select between Terminal (Console) or Graphic (JavaFX) execution.
 */
public class Launcher extends Application {


    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("LOTR: Mode Selector");
        AppIcons.apply(primaryStage);

        // The layout is built in its own method, to keep start() short
        VBox layout = createSelectionLayout(primaryStage);

        // No fixed size: the window grows to fit the title and buttons
        Scene scene = new Scene(layout);
        java.net.URL cssURL = getClass().getResource("/style.css");
        if (cssURL != null) {
            scene.getStylesheets().add(cssURL.toExternalForm());
        }
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    /**
     * Builds the main selection layout for the launcher.
     * @param stage The primary stage to be closed upon selection.
     * @return A configured VBox containing the selection UI.
     */
    private VBox createSelectionLayout(Stage stage) {
        Label label = new Label("How do you want to play today?");
        label.getStyleClass().add("title-label");

        // Each button is built in its own method
        Button btnGui = createGuiButton(stage);
        Button btnConsole = createConsoleButton(stage);

        VBox layout = new VBox(15, label, btnGui, btnConsole);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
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
            showConsoleInfo(stage);
            stage.close();
            // Runs off the JavaFX thread, so the pauses between lines don't freeze the app
            new Thread(() -> App.main(new String[]{}), "console-battle").start();
        });
        return btnConsole;
    }

    /** Console mode has no window of its own, so tell the player where to look. */
    private void showConsoleInfo(Stage owner) {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.initOwner(owner);
        info.setTitle("Console Mode");
        info.setHeaderText("The battle runs in the terminal");
        info.setContentText("Look at the terminal where the game was started "
                + "(in IntelliJ, the Run panel at the bottom).");
        info.showAndWait();
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Launch Error");
        alert.setHeaderText("Could not start Graphic Mode");
        alert.setContentText(message);
        AppIcons.apply(alert); // the launcher window is already closed, so this dialog has no owner
        alert.showAndWait();
    }
}
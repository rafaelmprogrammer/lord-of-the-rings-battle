package pt.com.game.view;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.util.Duration;
import pt.com.game.controller.GameController;
import pt.com.game.exception.InvalidCharacterStatsException;
import pt.com.game.model.CharacterType;

/**
 * JavaFX implementation of the game interface.
 * Features interactive army recruitment, animated combat logs,
 * and visual feedback for damage.
 */
public class GraphicView extends Application {
    // Singleton controller
    private final GameController controller = GameController.getInstance();
    private static final int LINE_DELAY = 600;

    private TextFlow logFlow;
    private ScrollPane scrollPane;
    private VBox heroPanel;
    private VBox beastPanel;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // --- TOP ---
        Label title = new Label("LOTR: Battle for Middle-earth");
        // Remove o setStyle inline e usa a classe do CSS
        title.getStyleClass().add("title-label");
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);

        // --- CENTER: TextFlow with colors ---
        logFlow = new TextFlow();
        logFlow.setPadding(new Insets(10));
        scrollPane = new ScrollPane(logFlow);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(400);

        // Autoscroll: sempre rola para baixo quando adiciona texto
        logFlow.getChildren().addListener((javafx.collections.ListChangeListener<javafx.scene.Node>) (c) -> scrollPane.setVvalue(1.0));

        root.setCenter(scrollPane);

        // --- SIDE PANELS ---
        heroPanel = createArmyPanel("HEROES", new String[]{"Elf", "Human", "Hobbit"});
        beastPanel = createArmyPanel("BEASTS", new String[]{"Orc", "Troll"});
        root.setLeft(heroPanel);
        root.setRight(beastPanel);

        // --- BOTTOM: Button ---
        Button fightBtn = getFightButton();
        root.setBottom(fightBtn);
        BorderPane.setAlignment(fightBtn, Pos.CENTER);
        BorderPane.setMargin(fightBtn, new Insets(20, 0, 0, 0));

        Scene scene = new Scene(root, 1000, 600);
        
        // Safe loading of CSS to avoid NullPointerException
        java.net.URL cssURL = getClass().getResource("/style.css");
        if (cssURL != null) {
            scene.getStylesheets().add(cssURL.toExternalForm());
        } else {
            System.err.println("[WARNING] style.css not found in resources folder.");
        }

        stage.setTitle("Lord of the Rings - Battle Game");
        stage.setScene(scene);
        stage.show();
    }

    private Button getFightButton() {
        Button fightBtn = new Button("START BATTLE");
        fightBtn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        fightBtn.setPrefSize(200, 40);

        fightBtn.setOnAction(e -> {
            if (!controller.canStartBattle()) {
                new Alert(Alert.AlertType.INFORMATION, "Cannot start: both armies need combatants!").show();
            } else {
                appendColoredText("\n--- THE BATTLE HAS BEGUN ---\n", Color.BLACK, true);

                String fullResult = controller.startBattleAndReturnLog();
                String[] lines = fullResult.split("\n");
                Timeline timeline = new Timeline();

                for (int i = 0; i < lines.length; i++) {
                    final String line = lines[i];
                    KeyFrame frame = new KeyFrame(Duration.millis(LINE_DELAY * i), event -> processLineWithStyles(line));
                    timeline.getKeyFrames().add(frame);
                }

                fightBtn.setDisable(true);
                timeline.setOnFinished(event -> fightBtn.setDisable(false));
                timeline.play();
            }
        });
        return fightBtn;
    }

    /**
     * Processes log lines to apply specific styles (colors/bold)
     * based on character types and events.
     */
    private void processLineWithStyles(String line) {
        if (line.trim().isEmpty()) return;

        Color color = Color.BLACK;
        boolean bold = false;

        if (line.contains("Initiative")) {
            color = Color.GOLDENROD;
            bold = true;
        } else if (line.contains("Orc") || line.contains("Troll") || line.contains("Beast")) {
            if (line.contains("strikes")) {
                color = Color.FIREBRICK;
                applyFlash(heroPanel);
            }
        } else if (line.contains("Elf") || line.contains("Human") || line.contains("Hobbit") || line.contains("Hero")) {
            if (line.contains("strikes")) {
                color = Color.DARKGREEN;
                applyFlash(beastPanel);
            }
        } else if (line.contains("VICTORY")) {
            color = line.contains("HEROES") ? Color.DARKGREEN : Color.FIREBRICK;
            bold = true;
        } else if (line.contains("DRAW")) {
            color = Color.GRAY;
            bold = true;
        }

        appendColoredText(line + "\n", color, bold);
    }

    private void applyFlash(VBox panel) {
        FadeTransition ft = new FadeTransition(Duration.millis(200), panel);
        ft.setFromValue(1.0);
        ft.setToValue(0.4);
        ft.setCycleCount(2);
        ft.setAutoReverse(true);
        ft.play();
    }

    private void appendColoredText(String message, Color color, boolean bold) {
        Text text = new Text(message);
        text.setFill(color);
        if (bold) {
            text.setFont(Font.font("System", FontWeight.BOLD, 13));
        }
        logFlow.getChildren().add(text);
    }

    private VBox createArmyPanel(String title, String[] races) {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));
        panel.setPrefWidth(220);
        // Remove o setStyle inline e usa a classe .panel do CSS
        panel.getStyleClass().add("panel");

        Label lblTitle = new Label(title);
        lblTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        TextField nameField = new TextField();
        nameField.setPromptText("Name");

        TextField hpField = new TextField();
        hpField.setPromptText("Life (HP)");

        TextField armorField = new TextField();
        armorField.setPromptText("Armor");

        ComboBox<String> raceCombo = new ComboBox<>();
        raceCombo.getItems().addAll(races);
        raceCombo.getSelectionModel().selectFirst();

        Button addBtn = new Button("Add " + title);
        addBtn.setMaxWidth(Double.MAX_VALUE);

        addBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String race = raceCombo.getValue();

            if (name.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please enter a name!").show();
                return;
            }

            try {
                int hp = Integer.parseInt(hpField.getText());
                int armor = Integer.parseInt(armorField.getText());
                CharacterType type = CharacterType.valueOf(race.toUpperCase());

                if (title.equals("HEROES")) {
                    controller.addHero(name, hp, armor, type);
                } else {
                    controller.addBeast(name, hp, armor, type);
                }

                appendColoredText("New recruit: " + name + " (" + race + ") joined\n", Color.BLUE, false);
                nameField.clear();
                hpField.clear();
                armorField.clear();
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Invalid HP or Armor!").show();
            } catch (InvalidCharacterStatsException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        panel.getChildren().addAll(lblTitle, nameField, hpField, armorField, raceCombo, addBtn);
        return panel;
    }
}
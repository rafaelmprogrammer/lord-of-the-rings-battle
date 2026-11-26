package pt.com.game.view;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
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
 * Features interactive army recruitment, an animated combat log
 * and visual feedback for damage.
 *
 * <p>Accessibility (WCAG 2.2 applied to a desktop app):
 * <ul>
 *   <li>All text colours meet at least 4.5:1 contrast on their background.</li>
 *   <li>Every input has a visible label linked to it, so screen readers announce it.</li>
 *   <li>Keyboard only: Tab / Shift+Tab move focus, Enter adds a recruit, Alt+letter shortcuts on buttons.</li>
 *   <li>The animation can be skipped and the flashing turned off ("Reduce motion").</li>
 *   <li>The final result is written to a label that receives focus, so it is announced.</li>
 *   <li>A Help window (Alt+H or F1) lists every keyboard shortcut.</li>
 * </ul>
 */
public class GraphicView extends Application {

    private static final int LINE_DELAY_MS = 600;
    private static final int FLASH_DURATION_MS = 200;

    // Log colours, checked against the light log background (all >= 4.5:1)
    private static final Color DEFAULT_COLOR = Color.BLACK;
    private static final Color HERO_COLOR = Color.DARKGREEN;            // 7.44:1
    private static final Color BEAST_COLOR = Color.FIREBRICK;           // 6.68:1
    private static final Color DRAW_COLOR = Color.web("#595959");       // 7.0:1
    private static final Color RECRUIT_COLOR = Color.BLUE;              // 8.59:1

    private static final String HEROES = "HEROES";
    private static final String BEASTS = "BEASTS";

    private final GameController controller = GameController.getInstance();

    private TextFlow logFlow;
    private ScrollPane scrollPane;
    private VBox heroPanel;
    private VBox beastPanel;
    private Button fightBtn;
    private Button skipBtn;
    private CheckBox reduceMotion;
    private Button newBattleBtn;
    private Button menuBtn;
    private Label resultLabel;
    private TextField heroNameField;
    private Stage stage;

    private Timeline timeline;
    private String[] battleLines = new String[0];
    private int nextLine;
    private LogLineClassifier classifier = new LogLineClassifier();

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // --- TOP: title ---
        Label title = new Label("LOTR: Battle for Middle-earth");
        title.getStyleClass().add("title-label");
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);

        // --- CENTER: coloured battle log ---
        logFlow = new TextFlow();
        logFlow.setPadding(new Insets(10));
        scrollPane = new ScrollPane(logFlow);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(400);
        scrollPane.setAccessibleText("Battle log");
        // Always scroll to the newest line
        logFlow.getChildren().addListener(
                (javafx.collections.ListChangeListener<javafx.scene.Node>) c -> scrollPane.setVvalue(1.0));
        root.setCenter(scrollPane);

        // --- SIDES: army panels ---
        heroPanel = createArmyPanel(HEROES, new String[]{"Elf", "Human", "Hobbit"});
        beastPanel = createArmyPanel(BEASTS, new String[]{"Orc", "Troll"});
        root.setLeft(heroPanel);
        root.setRight(beastPanel);

        // --- BOTTOM: battle controls and result ---
        root.setBottom(createBottomBar());

        Scene scene = new Scene(root, 1000, 650);
        java.net.URL cssURL = getClass().getResource("/style.css");
        if (cssURL != null) {
            scene.getStylesheets().add(cssURL.toExternalForm());
        } else {
            System.err.println("[WARNING] style.css not found in resources folder.");
        }

        // F1 opens the shortcuts help from anywhere in the window
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.F1), this::showShortcuts);

        stage.setTitle("Lord of the Rings - Battle Game");
        AppIcons.apply(stage);
        stage.setMinWidth(900);
        stage.setMinHeight(550);
        stage.setScene(scene);
        stage.show();
    }

    private VBox createBottomBar() {
        fightBtn = new Button("Start _battle");
        fightBtn.getStyleClass().add("fight-button");
        fightBtn.setPrefSize(200, 40);
        fightBtn.setOnAction(e -> startBattle());

        skipBtn = new Button("_Skip animation");
        skipBtn.setDisable(true);
        skipBtn.setOnAction(e -> skipAnimation());

        reduceMotion = new CheckBox("_Reduce motion");
        reduceMotion.setAccessibleHelp("Shows the battle at once, without animation or flashing");

        newBattleBtn = new Button("_New battle");
        newBattleBtn.setDisable(true);
        newBattleBtn.setOnAction(e -> newBattle());

        menuBtn = new Button("_Main menu");
        menuBtn.setOnAction(e -> backToMenu());

        Button helpBtn = new Button("_Help");
        helpBtn.setOnAction(e -> showShortcuts());

        // Tooltips show each shortcut to mouse users too
        fightBtn.setTooltip(new Tooltip("Alt+B"));
        skipBtn.setTooltip(new Tooltip("Alt+S"));
        reduceMotion.setTooltip(new Tooltip("Alt+R"));
        newBattleBtn.setTooltip(new Tooltip("Alt+N"));
        menuBtn.setTooltip(new Tooltip("Alt+M"));
        helpBtn.setTooltip(new Tooltip("Alt+H or F1"));

        HBox controls = new HBox(15, fightBtn, skipBtn, reduceMotion, newBattleBtn, menuBtn, helpBtn);
        controls.setAlignment(Pos.CENTER);

        resultLabel = new Label();
        resultLabel.getStyleClass().add("result-label");
        // Focusable so the result is read out when focus moves to it
        resultLabel.setFocusTraversable(true);

        VBox bottom = new VBox(10, controls, resultLabel);
        bottom.setAlignment(Pos.CENTER);
        bottom.setPadding(new Insets(20, 0, 0, 0));
        return bottom;
    }

    /** Lists every keyboard shortcut in a dialog. */
    private void showShortcuts() {
        Alert help = new Alert(Alert.AlertType.INFORMATION);
        help.setTitle("Keyboard shortcuts");
        help.setHeaderText("Play without a mouse");
        help.setContentText(String.join("\n",
                "Tab / Shift+Tab  -  next / previous field or button",
                "Enter (in a field)  -  add the recruit",
                "Alt+B  -  start the battle",
                "Alt+S  -  skip the animation",
                "Alt+R  -  reduce motion (no animation or flashing)",
                "Alt+N  -  new battle (clears both armies)",
                "Alt+M  -  back to the main menu",
                "Alt+H or F1  -  this help"));
        help.initOwner(stage); // owned dialogs reuse the window icon and stay on top of it
        help.showAndWait();
    }

    private void startBattle() {
        if (!controller.canStartBattle()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION,
                    "Cannot start: both armies need at least one combatant.");
            alert.initOwner(stage);
            alert.showAndWait();
            return;
        }

        resultLabel.setText("");
        battleLines = controller.startBattleAndReturnLog().split("\n");
        nextLine = 0;
        classifier = new LogLineClassifier();

        if (reduceMotion.isSelected()) {
            showRemainingLines();
            finishBattle();
            return;
        }

        timeline = new Timeline();
        for (int i = 0; i < battleLines.length; i++) {
            timeline.getKeyFrames().add(
                    new KeyFrame(Duration.millis((double) LINE_DELAY_MS * i), event -> showNextLine()));
        }
        timeline.setOnFinished(event -> finishBattle());

        fightBtn.setDisable(true);
        skipBtn.setDisable(false);
        skipBtn.requestFocus();
        timeline.play();
    }

    /** Stops the animation and shows the rest of the log at once. */
    private void skipAnimation() {
        if (timeline != null) {
            timeline.stop();
        }
        showRemainingLines();
        finishBattle();
    }

    private void showNextLine() {
        if (nextLine < battleLines.length) {
            processLineWithStyles(battleLines[nextLine++], true);
        }
    }

    private void showRemainingLines() {
        while (nextLine < battleLines.length) {
            processLineWithStyles(battleLines[nextLine++], false);
        }
    }

    /** Re-enables the controls and announces the result by moving focus to it. */
    private void finishBattle() {
        fightBtn.setDisable(false);
        skipBtn.setDisable(true);
        newBattleBtn.setDisable(false);
        resultLabel.requestFocus();
    }

    /** Empties both armies and the log, ready to recruit again. */
    private void newBattle() {
        controller.resetArmies();
        logFlow.getChildren().clear();
        resultLabel.setText("");
        resultLabel.setAccessibleText(null);
        newBattleBtn.setDisable(true);
        heroNameField.requestFocus();
    }

    /** Stops any running battle, clears the game and returns to the mode selector. */
    private void backToMenu() {
        if (timeline != null) {
            timeline.stop();
        }
        controller.resetArmies();
        stage.close();
        new pt.com.game.Launcher().start(new Stage());
    }

    /**
     * Shows one log line with the colour (and weight) chosen by {@link LogLineClassifier}.
     */
    private void processLineWithStyles(String line, boolean animate) {
        switch (classifier.classify(line)) {
            case SKIP -> { }
            case RESULT -> showResult(line);
            case HEADING -> appendColoredText(line + "\n", DEFAULT_COLOR, true);
            case HEROES_VICTORY -> appendColoredText(line + "\n", HERO_COLOR, true);
            case BEASTS_VICTORY -> appendColoredText(line + "\n", BEAST_COLOR, true);
            case DRAW -> appendColoredText(line + "\n", DRAW_COLOR, true);
            case HERO_STRIKE -> {
                appendColoredText(line + "\n", HERO_COLOR, false);
                flash(beastPanel, animate);
            }
            case BEAST_STRIKE -> {
                appendColoredText(line + "\n", BEAST_COLOR, false);
                flash(heroPanel, animate);
            }
            default -> appendColoredText(line + "\n", DEFAULT_COLOR, false);
        }
    }

    /** Writes the outcome in plain words, not only in colour. */
    private void showResult(String line) {
        String text;
        if (line.contains("HEROES_WIN")) {
            text = "Result: the Heroes won.";
        } else if (line.contains("BEASTS_WIN")) {
            text = "Result: the Beasts won.";
        } else if (line.contains("DRAW")) {
            text = "Result: it's a draw.";
        } else {
            text = line;
        }
        resultLabel.setText(text);
        resultLabel.setAccessibleText(text);
    }

    /** Briefly fades the panel that was hit, unless motion is reduced. */
    private void flash(VBox panel, boolean animate) {
        if (!animate || reduceMotion.isSelected()) {
            return;
        }
        FadeTransition ft = new FadeTransition(Duration.millis(FLASH_DURATION_MS), panel);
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
        VBox panel = new VBox(6);
        panel.setPadding(new Insets(10));
        panel.setPrefWidth(220);
        panel.getStyleClass().add("panel");

        Label lblTitle = new Label(title);
        lblTitle.getStyleClass().add("panel-title");

        TextField nameField = new TextField();
        if (HEROES.equals(title)) {
            heroNameField = nameField;
        }
        TextField hpField = new TextField();
        TextField armourField = new TextField();
        ComboBox<String> raceCombo = new ComboBox<>();
        raceCombo.getItems().addAll(races);
        raceCombo.getSelectionModel().selectFirst();
        raceCombo.setMaxWidth(Double.MAX_VALUE); // same width as the text fields

        // Visible labels linked to their inputs (placeholders disappear while typing)
        Label nameLabel = fieldLabel("Name", nameField);
        Label hpLabel = fieldLabel("Life (HP)", hpField);
        int maxArmour = HEROES.equals(title) ? GameController.MAX_HERO_ARMOUR : GameController.MAX_BEAST_ARMOUR;
        Label armourLabel = fieldLabel("Armour (0-" + maxArmour + ")", armourField);
        Label raceLabel = fieldLabel("Race", raceCombo);

        Button addBtn = new Button("Add to " + title.toLowerCase());
        addBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setOnAction(e -> addRecruit(title, nameField, hpField, armourField, raceCombo));

        // Enter in any field adds the recruit
        nameField.setOnAction(e -> addBtn.fire());
        hpField.setOnAction(e -> addBtn.fire());
        armourField.setOnAction(e -> addBtn.fire());

        panel.getChildren().addAll(lblTitle,
                nameLabel, nameField,
                hpLabel, hpField,
                armourLabel, armourField,
                raceLabel, raceCombo,
                addBtn);
        return panel;
    }

    private static Label fieldLabel(String text, javafx.scene.control.Control field) {
        Label label = new Label(text);
        label.setLabelFor(field);
        field.setAccessibleText(text);
        return label;
    }

    private void addRecruit(String army, TextField nameField, TextField hpField,
                            TextField armourField, ComboBox<String> raceCombo) {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            showFieldError(nameField, "Please enter a name.");
            return;
        }

        Integer hp = parseNumber(hpField, "Life (HP) must be a whole number.");
        if (hp == null) {
            return;
        }
        Integer armour = parseNumber(armourField, "Armour must be a whole number.");
        if (armour == null) {
            return;
        }
        int maxArmour = HEROES.equals(army) ? GameController.MAX_HERO_ARMOUR : GameController.MAX_BEAST_ARMOUR;
        if (armour < 0 || armour > maxArmour) {
            showFieldError(armourField, "Armour must be between 0 and " + maxArmour
                    + ", otherwise the other army can never deal damage.");
            return;
        }

        String race = raceCombo.getValue();
        try {
            CharacterType type = CharacterType.valueOf(race.toUpperCase());
            if (HEROES.equals(army)) {
                controller.addHero(name, hp, armour, type);
            } else {
                controller.addBeast(name, hp, armour, type);
            }
            appendColoredText("New recruit: " + name + " (" + race + ") joined the "
                    + army.toLowerCase() + "\n", RECRUIT_COLOR, false);
            nameField.clear();
            hpField.clear();
            armourField.clear();
            nameField.requestFocus();
        } catch (InvalidCharacterStatsException ex) {
            showFieldError(hpField, ex.getMessage());
        }
    }

    /** Returns the number typed in the field, or null after telling the user what is wrong. */
    private Integer parseNumber(TextField field, String errorMessage) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException ex) {
            showFieldError(field, errorMessage);
            return null;
        }
    }

    /** Explains the error and puts the cursor back in the field to fix. */
    private void showFieldError(TextField field, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING, message);
        alert.setHeaderText("Check the recruit details");
        alert.initOwner(stage);
        alert.showAndWait();
        field.requestFocus();
        field.selectAll();
    }
}

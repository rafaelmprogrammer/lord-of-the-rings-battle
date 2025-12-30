
package pt.com.game.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import pt.com.game.controller.GameController;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class GraphicView extends Application {
    // Instância única do Controller para esta janela
    private final GameController controller = new GameController();
    private static final int LINE_DELAY = 500; // Altera aqui para testar diferentes velocidades

    @Override
    public void start(Stage stage) {
        // 1. Layout Principal
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // --- TOPO: Título ---
        Label title = new Label("LOTR: Battle for Middle-earth");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);

        // --- CENTRO: Log da Batalha ---
        // Definimos como variável final ou de instância para aceder no botão abaixo
        TextArea battleLog = new TextArea();
        battleLog.setPromptText("Aguardando início da batalha...");
        battleLog.setEditable(false);
        battleLog.setPrefWidth(400);
        root.setCenter(battleLog);

        // --- ESQUERDA: Painel de Heróis ---
        VBox heroPanel = createArmyPanel("HEROES", new String[]{"Elf", "Human", "Hobbit"}, battleLog);
        root.setLeft(heroPanel);

        // --- DIREITA: Painel de Bestas ---
        VBox beastPanel = createArmyPanel("BEASTS", new String[]{"Orc", "Troll"}, battleLog);
        root.setRight(beastPanel);

        // --- BAIXO: Botão de Luta ---
        Button fightBtn = getButton(battleLog);

        root.setBottom(fightBtn);
        BorderPane.setAlignment(fightBtn, Pos.CENTER);
        BorderPane.setMargin(fightBtn, new Insets(20, 0, 0, 0));


        // 2. Configuração da Cena
        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("Senhor dos Anéis - Jogo de Batalha");
        stage.setScene(scene);
        stage.show();

        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
    }

    private Button getButton(TextArea battleLog) {
        Button fightBtn = new Button("START BATTLE");
        fightBtn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        fightBtn.setPrefSize(200, 40);

        // AÇÃO DO BOTÃO BATTLE: Chama o novo método do Controller
        fightBtn.setOnAction(e -> {
            if (!controller.canStartBattle()) {
                new Alert(Alert.AlertType.INFORMATION, "Ainda não pode começar: ambos os exércitos precisam de combatentes!").show();
            } else {
                battleLog.appendText("\n--- A BATALHA COMEÇOU ---\n");

                // 1. Obtemos o texto completo do controller
                String fullResult = controller.startBattleAndReturnLog();

                // 2. Criamos uma animação para adicionar uma linha de cada vez
                String[] lines = fullResult.split("\n");
                Timeline timeline = new Timeline();

                for (int i = 0; i < lines.length; i++) {
                    final String line = lines[i];
                    // Adiciona um KeyFrame para cada linha com um atraso de 700ms entre elas para ler com calma deve ser entre 500 e 800
                    KeyFrame frame = new KeyFrame(Duration.millis(LINE_DELAY * i), event -> {
                        battleLog.appendText(line + "\n");
                        battleLog.setScrollTop(Double.MAX_VALUE);
                    });
                    timeline.getKeyFrames().add(frame);
                }

                // Desativa o botão durante a luta para evitar cliques repetidos
                fightBtn.setDisable(true);
                timeline.setOnFinished(event -> fightBtn.setDisable(false));

                timeline.play();
            }
        });
        return fightBtn;
    }

    /**
     * Cria os painéis laterais de inserção de personagens.
     */
    private VBox createArmyPanel(String title, String[] races, TextArea log) {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));
        panel.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5; -fx-background-color: #f9f9f9;");

        Label lblTitle = new Label(title);
        lblTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        TextField nameField = new TextField();
        nameField.setPromptText("Nome");

        TextField hpField = new TextField();
        hpField.setPromptText("Vida (HP)");

        ComboBox<String> raceCombo = new ComboBox<>();
        raceCombo.getItems().addAll(races);
        raceCombo.getSelectionModel().selectFirst();

        Button addBtn = new Button("Adicionar " + title);
        addBtn.setMaxWidth(Double.MAX_VALUE);

        // AÇÃO DO BOTÃO ADICIONAR
        addBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String race = raceCombo.getValue();

            // Validação imediata com Pop-up (Ponto 2)
            if (name.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Por favor, introduza um nome!").show();
                return;
            }

            try {
                int hp = Integer.parseInt(hpField.getText());

                if (hp <= 0) {
                    new Alert(Alert.AlertType.WARNING, "A vida deve ser maior que 0!").show();
                    return;
                }

                boolean success = title.equals("HEROES") ?
                        controller.validateAndAddHero(name, hp, 30, race) :
                        controller.validateAndAddBeast(name, hp, 30, race);

                if (success) {
                    // Log que acumula texto em vez de substituir (Ponto 1)
                    log.appendText("Novo recruta: " + name + " (" + race + ") juntou-se aos " + title + "\n");

                    // Limpeza de campos (Ponto 2)
                    nameField.clear();
                    hpField.clear();
                }
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "O campo Vida deve ser um número inteiro!").show();
            }
        });

        panel.getChildren().addAll(lblTitle, nameField, hpField, raceCombo, addBtn);
        return panel;
    }

    public static void launchGUI(String[] args) {
        launch(args);
    }
}
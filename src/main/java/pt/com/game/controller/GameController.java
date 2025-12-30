

package pt.com.game.controller;

import pt.com.game.model.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class GameController {
    // Estas instâncias são a "fonte de verdade" do jogo
    private final Army heroes;
    private final Army beasts;

    public GameController() {
        this.heroes = new Army();
        this.beasts = new Army();
    }

    /**
     * Valida e adiciona um Herói.
     */
    public boolean validateAndAddHero(String name, int health, int armor, String type) {
        if (name == null || name.trim().isEmpty()) return false;
        if (health <= 0) return false;

        switch (type.toLowerCase()) {
            case "elf" -> heroes.addCharacter(new Elf(name, health, armor));
            case "human" -> heroes.addCharacter(new Human(name, health, armor));
            case "hobbit" -> heroes.addCharacter(new Hobbit(name, health, armor));
            default -> { return false; }
        }
        return true;
    }

    /**
     * Valida e adiciona uma Besta.
     */
    public boolean validateAndAddBeast(String name, int health, int armor, String type) {
        if (name == null || name.trim().isEmpty()) return false;
        if (health <= 0) return false;

        switch (type.toLowerCase()) {
            case "orc" -> beasts.addCharacter(new Orc(name, health, armor));
            case "troll" -> beasts.addCharacter(new Troll(name, health, armor));
            default -> { return false; }
        }
        return true;
    }

    public boolean canStartBattle() {
        return heroes.haveSurvivors() && beasts.haveSurvivors();
    }

    /**
     * MÉTODO PARA A CONSOLA (App.java)
     * Resolve o erro no seu App.java. Ele corre a batalha e imprime no terminal.
     */
    public void startFullBattle() {
        // Simplesmente chamamos o método que gera o texto e imprimimos
        String log = startBattleAndReturnLog();
        System.out.println(log);
    }

    /**
     * MÉTODO PARA A GUI (GraphicView.java)
     * Captura o log da batalha para exibir na janela branca.
     */
    public String startBattleAndReturnLog() {
        if (!canStartBattle()) {
            return "Erro: Ambos os exércitos precisam de personagens!";
        }

        // Prepara a captura do texto que a classe Battle vai gerar
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream oldOut = System.out;

        try {
            System.setOut(ps);

            // Criamos a batalha com os exércitos que preenchemos na GUI ou Consola
            Battle battle = new Battle(this.heroes, this.beasts);
            battle.executeCompleteBattle();

            System.out.flush();
        } finally {
            // Devolve o controlo do System.out para a consola normal
            System.setOut(oldOut);
        }

        return baos.toString();
    }
}
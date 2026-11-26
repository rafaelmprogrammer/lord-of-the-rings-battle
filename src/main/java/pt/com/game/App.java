package pt.com.game;

import pt.com.game.controller.GameController;
import pt.com.game.model.CharacterType;
import pt.com.game.view.ConsoleView;

/**
 * Entry point for the Terminal/Console mode.
 */
public class App {

    /** Pause between log lines, so the player can read each one in the terminal. */
    private static final int LINE_DELAY_MS = 900;

    public static void main(String[] args) {
        GameController controller = GameController.getInstance();
        ConsoleView view = new ConsoleView();

        view.displayTitle("Lord of the Rings - Battle Game (Console Mode)");

        // Add sample characters
        controller.addHero("Legolas", 150, 30, CharacterType.ELF);
        controller.addHero("Aragorn", 150, 50, CharacterType.HUMAN);
        controller.addHero("Frodo", 120, 20, CharacterType.HOBBIT);

        controller.addBeast("Lurtz", 200, 60, CharacterType.ORC);
        controller.addBeast("Cave Troll", 180, 40, CharacterType.TROLL);

        if (controller.canStartBattle()) {
            String result = controller.startBattleAndReturnLog();
            String[] lines = result.split("\n");

            for (String line : lines) {
                view.displayColoredLogLine(line);
                if (line.isBlank()) {
                    continue; // empty lines are only spacing: no need to wait
                }
                try {
                    Thread.sleep(LINE_DELAY_MS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }

            view.displayTitle("Post-Battle Survivor Report");
            if (controller.getHeroes().haveSurvivors()) {
                view.displaySuccess("Heroes that survived:");
                controller.getHeroes().getMembers().forEach(h ->
                        view.displaySurvivor(h.getName(), h.getLife())
                );
            } else if (controller.getBeasts().haveSurvivors()) {
                view.displayError("Beasts that survived:");
                controller.getBeasts().getMembers().forEach(b ->
                        view.displaySurvivor(b.getName(), b.getLife())
                );
            } else {
                view.displayMessage("No one survived the carnage.");
            }
        } else {
            view.displayError("Error: Armies are empty!");
        }
    }
}
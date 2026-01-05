package pt.com.game;

import pt.com.game.controller.GameController;
import pt.com.game.model.CharacterType;
import pt.com.game.view.ConsoleView;

/**
 * Application entry point.
 * Initializes armies, adds sample characters, and starts the battle.
 */
public class App {
    public static void main(String[] args) {
        // Use Singleton instance of GameController
        GameController controller = GameController.getInstance();
        ConsoleView view = new ConsoleView();

        view.displayTitle("Lord of the Rings - Battle Game (Console Mode)");

        // Add sample heroes
        controller.addHero("Legolas", 150, 30, CharacterType.ELF);
        controller.addHero("Aragorn", 150, 50, CharacterType.HUMAN);
        controller.addHero("Frodo", 120, 20, CharacterType.HOBBIT);

        // Add sample beasts
        controller.addBeast("Lurtz", 200, 60, CharacterType.ORC);
        controller.addBeast("Cave Troll", 180, 40, CharacterType.TROLL);

        // Start battle if valid
        if (controller.canStartBattle()) {
            String result = controller.startBattleAndReturnLog();
            
            // Dramatic print: line by line
            String[] lines = result.split("\n");
            for (String line : lines) {
                view.displayMessage(line);
                try {
                    Thread.sleep(150); // 150ms pause for dramatic effect
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            // Post-Battle Report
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
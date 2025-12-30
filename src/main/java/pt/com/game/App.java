package pt.com.game;

import pt.com.game.controller.GameController;

public class App {
    public static void main(String[] args) {
        GameController controller = new GameController();

        // Agora ESTAMOS a usar o método validateAndAddHero
        controller.validateAndAddHero("Legolas", 150, 30, "elf");
        controller.validateAndAddHero("Aragorn", 150, 50, "human");

        // Agora ESTAMOS a usar o método validateAndAddBeast (que estava "sem uso")
        controller.validateAndAddBeast("Lurtz", 200, 60, "orc");
        controller.validateAndAddBeast("Cave Troll", 100, 30, "troll");

        // Finalmente, usamos o startFullBattle
        if (controller.canStartBattle()) {
            String resultado = controller.startBattleAndReturnLog();
            System.out.println(resultado);
        } else {
            System.out.println("Error: Armies are empty!");
        }
    }
}
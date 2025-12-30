package pt.com.game.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BattleFlowTest {

    @Test
    void testBattleEndsWhenHeroArmyIsWiped() {
        Army heroes = new Army();
        Army beasts = new Army();

        heroes.addCharacter(new Hobbit("Frodo", 1, 0)); // Fraco
        beasts.addCharacter(new Orc("Lurtz", 100, 50)); // Forte

        Battle battle = new Battle(heroes, beasts);
        battle.executeCompleteBattle(); // Método que corre o loop while

        assertFalse(heroes.haveSurvivors(), "A batalha deve terminar com o exército de heróis vazio");
        assertTrue(beasts.haveSurvivors(), "As bestas devem ser as vencedoras neste cenário");
    }
}
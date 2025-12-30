package pt.com.game.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CharacterIntegrityTest {

    @Test
    void testHealthCannotBeNegative() {
        Human target = new Human("Target", 100, 10);
        target.getDamage(500); // Dano muito superior à vida

        assertEquals(0, target.getLife(), "A vida deve ser fixada em 0 e nunca negativa");
        assertFalse(target.isAlive());
    }

    @Test
    void testArmorReductionBoundary() {
        // Testar se um Orc ataca alguém com 0 de armadura
        Orc orc = new Orc("Orc", 100, 10);
        Human target = new Human("Target", 100, 0);

        orc.attack(target);
        assertEquals(0, target.getArmour(), "Redução de 10% de zero deve continuar a ser zero");
    }
}
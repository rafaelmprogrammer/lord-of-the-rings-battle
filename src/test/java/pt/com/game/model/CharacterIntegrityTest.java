package pt.com.game.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Validates data integrity and boundary conditions for character attributes,
 * ensuring values like HP and Armour never reach invalid states.
 */
class CharacterIntegrityTest {

    @Test
    void testHealthCannotBeNegative() {
        Human target = new Human("Target", 100, 10);
        target.takeDamage(500); // Excessive damage

        assertEquals(0, target.getLife(), "Life should be fixed at 0 and never negative.");
        assertFalse(target.isAlive(), "Character should be marked as dead when life reaches 0.");
    }

    @Test
    void testArmourReductionBoundary() {
        Orc orc = new Orc("Orc", 100, 10);
        Human target = new Human("Target", 100, 0);

        orc.attack(target);
        assertEquals(0, target.getArmour(), "Armour reduction of 10% from zero should remain zero.");
    }

    @Test
    void testDamageReducesLifeCorrectly() {
        Human target = new Human("Target", 100, 10);
        target.takeDamage(30);

        assertEquals(70, target.getLife(), "Life should decrease correctly after taking damage.");
        assertTrue(target.isAlive(), "Character should still be alive with positive life.");
    }

    @Test
    void testArmourCannotBeNegative() {
        Human target = new Human("Target", 100, 5);
        target.setArmour(-50); // Force invalid value

        assertTrue(target.getArmour() >= 0, "Armour should never be negative.");
    }

    @Test
    void testAttackReturnsLogMessage() {
        Human hero = new Human("Hero", 100, 20);
        Orc beast = new Orc("Orc", 100, 20);

        String log = hero.attack(beast);
        assertNotNull(log, "Attack should return a log message.");
        assertTrue(log.contains("Hero") || log.contains("Orc"),
                "Log should mention attacker or defender names.");
    }
}
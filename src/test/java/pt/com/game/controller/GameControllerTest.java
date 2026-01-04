package pt.com.game.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for GameController.
 * Validates character creation and battle preconditions.
 */
class GameControllerTest {
    private GameController controller;

    @BeforeEach
    void setUp() {
        controller = GameController.getInstance(); // usar Singleton
    }

    /*@Test
    void testValidateAndAddHeroWithInvalidData() {
        // Test 1: Negative health
        boolean resultNegHealth = controller.validateAndAddHero("Invalid", -10, 20, "Elf");
        assertFalse(resultNegHealth, "Should not allow heroes with negative health.");

        // Test 2: Empty or blank name
        boolean resultEmptyName = controller.validateAndAddHero("   ", 100, 20, "Human");
        assertFalse(resultEmptyName, "Should not allow heroes without a valid name.");

        // Test 3: Excessive armor (business rule: max 100)
        boolean resultHighArmor = controller.validateAndAddHero("Tank", 100, 500, "Hobbit");
        assertFalse(resultHighArmor, "Should validate reasonable armor limits.");
    }

    @Test
    void testValidateAndAddBeastWithInvalidData() {
        // Test 1: Null name
        boolean resultNullName = controller.validateAndAddBeast(null, 100, 30, "Orc");
        assertFalse(resultNullName, "Should not allow beasts with null name.");

        // Test 2: Negative health
        boolean resultNegHealth = controller.validateAndAddBeast("BadOrc", -50, 30, "Orc");
        assertFalse(resultNegHealth, "Should not allow beasts with negative health.");

        // Test 3: Invalid type
        boolean resultInvalidType = controller.validateAndAddBeast("Unknown", 100, 30, "Dragon");
        assertFalse(resultInvalidType, "Should not allow beasts of unknown type.");
    }

    @Test
    void testBattlePreConditions() {
        // Controller should prevent starting a battle with empty armies
        assertFalse(controller.canStartBattle(), "Should not start battle with empty armies.");
    }

    @Test
    void testBattleCanStartWithValidArmies() {
        controller.validateAndAddHero("Legolas", 150, 30, "Elf");
        controller.validateAndAddBeast("Lurtz", 200, 60, "Orc");

        assertTrue(controller.canStartBattle(), "Battle should start when both armies have survivors.");
    }*/
}
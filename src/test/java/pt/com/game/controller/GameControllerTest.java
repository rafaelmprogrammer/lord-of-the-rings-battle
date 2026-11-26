package pt.com.game.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.com.game.exception.InvalidCharacterStatsException;
import pt.com.game.model.CharacterType;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for the GameController.
 * Since the Controller is a Singleton, the setUp method is crucial to
 * reset the army states between individual test runs.
 */
class GameControllerTest {
    private GameController controller;

    @BeforeEach
    void setUp() {
        controller = GameController.getInstance();
        // The Singleton keeps state between tests, so start each test with empty armies
        controller.resetArmies();
    }

    @Test
    void testValidateAndAddHeroWithInvalidData() {
        // Business rule: Health must be positive and armour non-negative
        assertThrows(InvalidCharacterStatsException.class, () -> controller.addHero("Invalid", -10, 20, CharacterType.ELF));

        // Test: Empty name should throw an exception
        assertThrows(InvalidCharacterStatsException.class, () -> controller.addHero("   ", 100, 20, CharacterType.HUMAN));
    }

    @Test
    void testBattleCanStartWithValidArmies() {
        controller.addHero("Legolas", 150, 30, CharacterType.ELF);
        controller.addBeast("Lurtz", 200, 60, CharacterType.ORC);

        assertTrue(controller.canStartBattle(), "Battle should start when both armies have survivors.");
    }

    @Test
    void testArmourAboveTheOpponentsMaxRollIsRejected() {
        // A hero with armour 90+ could never be hurt by a beast (max roll 90)
        assertThrows(InvalidCharacterStatsException.class,
                () -> controller.addHero("Tank", 100, GameController.MAX_HERO_ARMOUR + 1, CharacterType.HUMAN));
        assertThrows(InvalidCharacterStatsException.class,
                () -> controller.addBeast("Wall", 100, GameController.MAX_BEAST_ARMOUR + 1, CharacterType.TROLL));
    }

    @Test
    void testResetArmiesEmptiesBothArmies() {
        controller.addHero("Frodo", 80, 10, CharacterType.HOBBIT);
        controller.addBeast("Uruk", 120, 40, CharacterType.ORC);

        controller.resetArmies();

        assertTrue(controller.getHeroes().isEmpty(), "Heroes should be empty after a reset.");
        assertTrue(controller.getBeasts().isEmpty(), "Beasts should be empty after a reset.");
        assertFalse(controller.canStartBattle(), "A battle cannot start with empty armies.");
    }
}
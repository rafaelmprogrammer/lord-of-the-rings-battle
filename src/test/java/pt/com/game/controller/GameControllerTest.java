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
        // Limpar exércitos para isolar os testes
        controller.getHeroes().cleanDead();
        controller.getBeasts().cleanDead();

        // Manual cleanup of the Singleton state to ensure test isolation
        controller.getHeroes().getMembers().forEach(h -> h.takeDamage(9999));
        controller.getBeasts().getMembers().forEach(b -> b.takeDamage(9999));
        controller.getHeroes().cleanDead();
        controller.getBeasts().cleanDead();
    }

    @Test
    void testValidateAndAddHeroWithInvalidData() {
        // Business rule: Health must be positive and armor non-negative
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
}
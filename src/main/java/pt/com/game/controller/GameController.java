package pt.com.game.controller;

import lombok.Getter;
import pt.com.game.exception.BattleException;
import pt.com.game.exception.InvalidCharacterStatsException;
import pt.com.game.model.*;

/**
 * Main Controller (Singleton).
 * Bridges the gap between the UI (Console/GUI) and the Game Logic.
 * Responsible for validating input and initializing battle scenarios.
 */
public class GameController {
    // Singleton instance
    private static GameController instance;

    // Armies are the "source of truth" of the game
    @Getter
    private final Army heroes;
    @Getter
    private final Army beasts;

    // Private constructor to enforce Singleton
    private GameController() {
        this.heroes = new Army();
        this.beasts = new Army();
    }

    /**
     * Returns the single instance of GameController.
     */
    public static GameController getInstance() {
        if (instance == null) {
            instance = new GameController();
        }
        return instance;
    }

    /**
     * Validates and adds a Hero to the army.
     */
    public void addHero(String name, int life, int armor, CharacterType type) {
        validateStats(name, life, armor);
        heroes.addCharacter(createHero(name, life, armor, type));
    }

    /**
     * Validates and adds a Beast to the army.
     */
    public void addBeast(String name, int life, int armor, CharacterType type) {
        validateStats(name, life, armor);
        beasts.addCharacter(createBeast(name, life, armor, type));
    }

    private void validateStats(String name, int life, int armor) {
        if (name == null || name.trim().isEmpty() || life <= 0 || armor < 0) {
            throw new InvalidCharacterStatsException("Invalid character stats: " + name);
        }
    }

    private Fightable createHero(String name, int life, int armor, CharacterType type) {
        return switch (type) {
            case ELF -> new Elf(name, life, armor);
            case HUMAN -> new Human(name, life, armor);
            case HOBBIT -> new Hobbit(name, life, armor);
            default -> throw new InvalidCharacterStatsException("Unsupported hero type: " + type);
        };
    }

    private Fightable createBeast(String name, int life, int armor, CharacterType type) {
        return switch (type) {
            case ORC -> new Orc(name, life, armor);
            case TROLL -> new Troll(name, life, armor);
            default -> throw new InvalidCharacterStatsException("Unsupported beast type: " + type);
        };
    }

    /**
     * Checks if both armies have survivors and the battle can start.
     */
    public boolean canStartBattle() {
        return heroes.haveSurvivors() && beasts.haveSurvivors();
    }

    /**
     * Starts the battle simulation and captures the outcome.
     * @return A complete string log of the battle history.
     */
    public String startBattleAndReturnLog() {
        try {
            Battle battle = new Battle(this.heroes, this.beasts);
            BattleResult result = battle.executeCompleteBattle();
            return battle.getBattleLog() + "\nBattle Result: " + result;
        } catch (BattleException ex) {
            return "Battle Error: " + ex.getMessage();
        }
    }
}
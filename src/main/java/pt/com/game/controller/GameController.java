package pt.com.game.controller;

import lombok.Getter;
import pt.com.game.exception.BattleException;
import pt.com.game.exception.InvalidCharacterStatsException;
import pt.com.game.model.*;

/**
 * GameController (Singleton).
 * Coordinates armies, validates character creation, and runs battles.
 * Acts as the bridge between Model and View.
 */
public class GameController {
    // Singleton instance
    private static GameController instance;

    // Armies are the "source of truth" of the game
    @Getter private final Army heroes;
    @Getter private final Army beasts;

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

    /** Validates and adds a Hero to the army. */
    public void addHero(String name, int health, int armor, CharacterType type) {
        if (name == null || name.trim().isEmpty() || health <= 0 || armor < 0) {
            throw new InvalidCharacterStatsException("Invalid hero stats: " + name);
        }

        switch (type) {
            case ELF -> heroes.addCharacter(new Elf(name, health, armor));
            case HUMAN -> heroes.addCharacter(new Human(name, health, armor));
            case HOBBIT -> heroes.addCharacter(new Hobbit(name, health, armor));
            default -> throw new InvalidCharacterStatsException("Unsupported hero type: " + type);
        }
    }

    /** Validates and adds a Beast to the army. */
    public void addBeast(String name, int health, int armor, CharacterType type) {
        if (name == null || name.trim().isEmpty() || health <= 0 || armor < 0) {
            throw new InvalidCharacterStatsException("Invalid beast stats: " + name);
        }

        switch (type) {
            case ORC -> beasts.addCharacter(new Orc(name, health, armor));
            case TROLL -> beasts.addCharacter(new Troll(name, health, armor));
            default -> throw new InvalidCharacterStatsException("Unsupported beast type: " + type);
        }
    }

    /** Checks if both armies have survivors and the battle can start. */
    public boolean canStartBattle() {
        return heroes.haveSurvivors() && beasts.haveSurvivors();
    }

    /** Method for GUI and Console. Captures the battle log or returns error. */
    public String startBattleAndReturnLog() {
        try {
            Battle battle = new Battle(this.heroes, this.beasts);
            BattleResult result = battle.executeCompleteBattle();
            return battle.getBattleLog() + "\nBattle Result: " + result;
        } catch (BattleException ex) {
            return "Battle Error: " + ex.getMessage();
        }
    }

    public Army getHeroes() {
        return heroes;
    }

    public Army getBeasts() {
        return beasts;
    }
}
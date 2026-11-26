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

    /**
     * Armour must stay below the opponent's highest roll, otherwise
     * that character can never be damaged and the battle cannot end.
     */
    public static final int MAX_HERO_ARMOUR = Beast.BEAST_DICE_MAX - 1;
    public static final int MAX_BEAST_ARMOUR = Hero.HERO_DICE_MAX - 1;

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
    public void addHero(String name, int life, int armour, CharacterType type) {
        validateStats(name, life, armour, MAX_HERO_ARMOUR);
        heroes.addCharacter(createHero(name, life, armour, type));
    }

    /**
     * Validates and adds a Beast to the army.
     */
    public void addBeast(String name, int life, int armour, CharacterType type) {
        validateStats(name, life, armour, MAX_BEAST_ARMOUR);
        beasts.addCharacter(createBeast(name, life, armour, type));
    }

    private void validateStats(String name, int life, int armour, int maxArmour) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidCharacterStatsException("The name cannot be empty.");
        }
        if (life <= 0) {
            throw new InvalidCharacterStatsException("Life (HP) must be greater than 0.");
        }
        if (armour < 0 || armour > maxArmour) {
            throw new InvalidCharacterStatsException("Armour must be between 0 and " + maxArmour + ".");
        }
    }

    private Fightable createHero(String name, int life, int armour, CharacterType type) {
        return switch (type) {
            case ELF -> new Elf(name, life, armour);
            case HUMAN -> new Human(name, life, armour);
            case HOBBIT -> new Hobbit(name, life, armour);
            default -> throw new InvalidCharacterStatsException("Unsupported hero type: " + type);
        };
    }

    private Fightable createBeast(String name, int life, int armour, CharacterType type) {
        return switch (type) {
            case ORC -> new Orc(name, life, armour);
            case TROLL -> new Troll(name, life, armour);
            default -> throw new InvalidCharacterStatsException("Unsupported beast type: " + type);
        };
    }

    /**
     * Empties both armies, so the player can recruit for a new battle.
     */
    public void resetArmies() {
        heroes.clear();
        beasts.clear();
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
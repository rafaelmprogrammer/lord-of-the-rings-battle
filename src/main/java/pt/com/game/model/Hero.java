package pt.com.game.model;

import pt.com.game.util.Dice;

/**
 * Abstract base class for all Hero characters.
 * Heroes roll two dice (0–100) and take the highest value as attack power.
 */
public abstract class Hero extends Character {

    /** Highest value of a hero's die (also used to limit beast armour). */
    public static final int HERO_DICE_MAX = 100;

    public Hero(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Fightable opponent) {
        // Requirement: Heroes throw 2 dice (0-100) and take the highest value
        return Dice.rollTwoAndTakeMax(HERO_DICE_MAX);
    }
}
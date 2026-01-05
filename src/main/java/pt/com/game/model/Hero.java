package pt.com.game.model;

import lombok.Getter;
import lombok.Setter;
import pt.com.game.util.Dice;

/**
 * Abstract base class for all Hero characters.
 * Heroes roll two dice (0–100) and take the highest value as attack power.
 */
@Getter
@Setter
public abstract class Hero extends Character {

    // Constant to avoid magic number
    private static final int HERO_DICE_MAX = 100;

    public Hero(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Fightable opponent) {
        // Requirement: Heroes throw 2 dice (0-100) and take the highest value
        return Dice.rollTwoAndTakeMax(HERO_DICE_MAX);
    }
}
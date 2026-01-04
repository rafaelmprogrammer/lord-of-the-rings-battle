package pt.com.game.model;

/**
 * Human hero class.
 * Humans have no special attack rules and use the base Hero logic.
 */
public class Human extends Hero {

    public Human(String name, int life, int armour) {
        super(name, life, armour);
    }

    // No need to override calculateAttackPower since it is identical to Hero.
    // We inherit the base Hero logic directly.
}
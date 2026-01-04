package pt.com.game.model;

/**
 * Troll beast class.
 * Trolls have no special attack rules and use the base Beast logic.
 */
public class Troll extends Beast {

    public Troll(String name, int life, int armour) {
        super(name, life, armour);
    }

    // No need to override calculateAttackPower since it is identical to Beast.
    // We inherit the base Beast logic directly.
}
package pt.com.game.model;

/**
 * Defines the contract for any entity capable of participating in a battle.
 * This interface enables polymorphic treatment of both Heroes and Beasts.
 */
public interface Fightable {
    String getName();
    int getLife();
    int getArmour();
    boolean isAlive();

    /**
     * Reduces the entity's life points.
     * @param damage The amount of damage to subtract.
     */
    void takeDamage(int damage);

    /**
     * Executes an attack against a target.
     * @param opponent The entity to be attacked.
     * @return A formatted log string of the attack result.
     */
    String attack(Fightable opponent);

    /**
     * Calculates the raw offensive power before considering armour.
     * @param opponent The target (relevant for specific race bonuses).
     * @return The calculated attack power.
     */
    int calculateAttackPower(Fightable opponent);
}
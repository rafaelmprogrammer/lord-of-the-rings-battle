package pt.com.game.model;

/**
 * Interface for all fightable entities (Heroes, Beasts).
 */
public interface Fightable {
    String getName();
    int getLife();
    int getArmour();
    boolean isAlive();

    void takeDamage(int damage);
    String attack(Fightable opponent);
    int calculateAttackPower(Fightable opponent);
}
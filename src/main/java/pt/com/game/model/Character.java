package pt.com.game.model;

import lombok.Getter;
import lombok.Setter;
import pt.com.game.exception.InvalidCharacterStatsException;
import pt.com.game.util.Dice;

/**
 * Base abstract class for all characters in the game.
 * Implements core attributes and combat logic.
 */
@Getter
@Setter
public abstract class Character implements Fightable {
    private String name;
    private int life;
    private int armour;

    // Constants to avoid magic numbers
    protected static final int ELF_BONUS = 10;
    protected static final int HOBBIT_PENALTY = -5;
    protected static final double ORC_ARMOUR_REDUCTION = 0.1;

    public Character(String name, int life, int armour) {
        if (life < 0 || armour < 0) {
            throw new InvalidCharacterStatsException("Life and armour must be non-negative");
        }
        this.name = name;
        this.life = life;
        this.armour = armour;
    }

    /**
     * Each subclass defines how attack power is calculated.
     */
    @Override
    public abstract int calculateAttackPower(Fightable opponent);

    /**
     * Default: characters do not reduce opponent armour.
     * Orcs override this to apply reduction.
     */
    public boolean reducesOpponentArmour() {
        return false;
    }

    /**
     * Apply damage to this character.
     */
    @Override
    public void takeDamage(int damage) {
        if (damage > 0) {
            this.life -= damage;
            if (this.life < 0) this.life = 0;
        }
    }

    @Override
    public boolean isAlive() {
        return this.life > 0;
    }

    /**
     * Executes an attack against an opponent and returns a log string.
     */
    @Override
    public String attack(Fightable opponent) {
        int power = this.calculateAttackPower(opponent);
        int armourEffective = opponent.getArmour();
        if (this.reducesOpponentArmour()) {
            armourEffective -= (int) (armourEffective * ORC_ARMOUR_REDUCTION);
        }
        int damage = Math.max(0, power - armourEffective);

        opponent.takeDamage(damage);

        return String.format(
                "%s strikes with power %d against %d armour. Damage: %d. (%s stays with %d HP)%n",
                this.name, power, armourEffective, damage, opponent.getName(), opponent.getLife()
        );
    }

    /**
     * Rolls initiative (1–20).
     */
    public int rollInitiative() {
        return Dice.roll(20);
    }
}
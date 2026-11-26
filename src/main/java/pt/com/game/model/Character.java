package pt.com.game.model;

import lombok.Getter;
import pt.com.game.exception.InvalidCharacterStatsException;

/**
 * Abstract base for all characters, providing common logic for life management,
 * armour checks, and the core attack workflow.
 */
@Getter
public abstract class Character implements Fightable {
    private String name;
    private int life;
    private int armour;

    /** Share of the target's armour that an Orc ignores during its attack. */
    private static final double ORC_ARMOUR_REDUCTION = 0.1;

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

    /**
     * The only setter: armour can change, but never below zero.
     * Name and life have no setters, so they only change through the game rules.
     */
    public void setArmour(int armour) {
        this.armour = Math.max(0, armour);
    }

    @Override
    public boolean isAlive() {
        return this.life > 0;
    }

    /**
     * Core attack logic. 
     * Damage is calculated as: Power - Effective Armour (capped at 0).
     */
    @Override
    public String attack(Fightable opponent) {
        int power = this.calculateAttackPower(opponent);
        int armourEffective = opponent.getArmour();

        // Specific rule: Orcs ignore 10% of the opponent's armour, for this attack only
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
}
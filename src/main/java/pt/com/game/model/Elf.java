package pt.com.game.model;

/**
 * Elves are Heroes with a natural hatred for Orcs.
 */
public class Elf extends Hero {

    private static final int ORC_BONUS = 10;

    public Elf(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Fightable opponent) {
        int power = super.calculateAttackPower(opponent);
        // Requirement: Elves gain +10 power when fighting Orcs
        if (opponent instanceof Orc) power += ORC_BONUS;
        return power;
    }
}
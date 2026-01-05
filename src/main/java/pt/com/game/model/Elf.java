package pt.com.game.model;

/**
 * Elves are Heroes with a natural hatred for Orcs.
 */
public class Elf extends Hero {

    public Elf(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Fightable opponent) {
        int power = super.calculateAttackPower(opponent);
        // Requirement: Elves gain +10 power when fighting Orcs
        if (opponent instanceof Orc) power += ELF_BONUS;
        return power;
    }
}
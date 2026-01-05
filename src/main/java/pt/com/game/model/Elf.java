package pt.com.game.model;

/**
 * Elf hero class.
 * Elves gain +10 attack power when fighting Orcs.
 */
public class Elf extends Hero {

    public Elf(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Fightable opponent) {
        int power = super.calculateAttackPower(opponent);
        if (opponent instanceof Orc) power += ELF_BONUS;
        return power;
    }
}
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
        // Base attack power from Hero (rolls two dice 0–100)
        return super.calculateAttackPower(opponent);
        // Special rule (+10 vs Orc) já está tratado em Hero
    }
}
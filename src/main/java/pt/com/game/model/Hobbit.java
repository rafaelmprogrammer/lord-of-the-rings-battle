package pt.com.game.model;

/**
 * Hobbits are Heroes who suffer from fear when facing massive Trolls.
 */
public class Hobbit extends Hero {

    private static final int TROLL_PENALTY = -5;

    public Hobbit(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Fightable opponent) {
        int power = super.calculateAttackPower(opponent);
        // Requirement: Hobbits lose 5 of power when fighting Trolls
        if (opponent instanceof Troll) power += TROLL_PENALTY;
        return power;
    }
}
package pt.com.game.model;

/**
 * Hobbit hero class.
 * Hobbits suffer -5 attack power when fighting Trolls (fear penalty).
 */
public class Hobbit extends Hero {

    public Hobbit(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Fightable opponent) {
        int power = super.calculateAttackPower(opponent);
        if (opponent instanceof Troll) power += HOBBIT_PENALTY;
        return power;
    }
}
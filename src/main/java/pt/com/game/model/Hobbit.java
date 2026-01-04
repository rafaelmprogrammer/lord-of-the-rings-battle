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
        // Base attack power from Hero (rolls two dice 0–100)
        int power = super.calculateAttackPower(opponent);

        // Penalty contra Troll já está tratado em Hero
        return power;
    }
}
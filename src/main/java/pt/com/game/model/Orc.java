package pt.com.game.model;

/**
 * Orcs are Beasts with overwhelming strength that bypasses defense.
 */
public class Orc extends Beast {

    public Orc(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public boolean reducesOpponentArmour() {
        // Requirement: Orcs reduce opponent armour by 10% (temporary effect)
        return true;
    }
}
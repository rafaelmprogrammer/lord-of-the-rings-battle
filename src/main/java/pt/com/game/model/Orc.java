package pt.com.game.model;

/**
 * Orc beast class.
 * Orcs roll a single die (0–90) for attack power
 * and reduce opponent's armour by 10% during combat.
 */
public class Orc extends Beast {

    public Orc(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public boolean reducesOpponentArmour() {
        // This flag activates the 10% armour reduction in Character.attack()
        return true;
    }
}
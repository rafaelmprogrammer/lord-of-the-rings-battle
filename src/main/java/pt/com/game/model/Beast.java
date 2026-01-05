package pt.com.game.model;

import lombok.Getter;
import lombok.Setter;
import pt.com.game.util.Dice;

/**
 * Abstract base class for all Beast characters.
 * Beasts roll a single die (0–90) for attack power.
 */
@Getter
@Setter
public abstract class Beast extends Character {

    // Constant to avoid magic number
    private static final int BEAST_DICE_MAX = 90;

    public Beast(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Fightable opponent) {
        // Requirement: Beasts throw a single die (0-90)
        return Dice.roll(BEAST_DICE_MAX);
    }

    /**
     * Default: Beasts do not reduce opponent armor.
     * Orcs override this to apply reduction.
     */
    @Override
    public boolean reducesOpponentArmour() {
        return false;
    }
}
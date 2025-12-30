package pt.com.game.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Random;

@Getter
@Setter
public abstract class Beast extends Character {
    private static final Random random = new Random();

    public Beast(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Character opponent) {
        // Lançamento de um único dado entre 0 e 90
        return random.nextInt(91);
    }
}
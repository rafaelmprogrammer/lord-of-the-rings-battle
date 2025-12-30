package pt.com.game.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Random;

@Getter
@Setter
public abstract class Hero extends Character {
    private static final Random random = new Random();

    public Hero(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Character opponent) {
        // Lançamento de dois dados entre 0 e 100
        int dice1 = random.nextInt(101);
        int dice2 = random.nextInt(101);

        // Escolhe o valor maior
        return Math.max(dice1, dice2);
    }
}
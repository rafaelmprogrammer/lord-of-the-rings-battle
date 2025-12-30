package pt.com.game.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Human extends Hero {

    public Human(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Character opponent) {
        // Não tem regras especiais, apenas retorna a lógica da classe pai (Heroi)
        return super.calculateAttackPower(opponent);
    }
}
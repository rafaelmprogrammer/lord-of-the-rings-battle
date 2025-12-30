package pt.com.game.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Troll extends Beast {

    public Troll(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Character opponent) {
        // Não tem regras especiais, apenas retorna a lógica da classe pai (Besta)
        return super.calculateAttackPower(opponent);
    }
}
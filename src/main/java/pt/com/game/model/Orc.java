package pt.com.game.model;

import lombok.Getter;
import lombok.Setter;
import pt.com.game.model.Beast;

@Getter
@Setter
public class Orc extends Beast {

    public Orc(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Character opponent) {
        // O Orc usa a lógica base de ataque das Bestas (ex: rolar dado 0-90)
        return super.calculateAttackPower(opponent);
    }

    @Override
    public boolean reducesOpponentArmour() {
        // Esta "flag" ativa a redução de 10% na armadura do oponente no Character.java
        return true;
    }
}
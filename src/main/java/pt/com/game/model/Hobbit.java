package pt.com.game.model;

public class Hobbit extends Hero {

    public Hobbit(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Character opponent) {
        int power = super.calculateAttackPower(opponent);

        // Regra Especial: Medo de Trolls
        if (opponent instanceof Troll) {
            power -= 5;
            if (power < 0) power = 0; // Garante que o ataque não é negativo
            System.out.println(getName() + " treme de medo perante o Troll! Perde 5 de ataque.");
        }

        return power;
    }
}
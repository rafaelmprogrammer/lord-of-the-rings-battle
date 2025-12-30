package pt.com.game.model;

public class Elf extends Hero {

    public Elf(String name, int life, int armour) {
        super(name, life, armour);
    }

    @Override
    public int calculateAttackPower(Character opponent) {
        // Obtém o valor base do dado (ex: super.calculateAttackPower rola o dado de 0-100)
        int power = super.calculateAttackPower(opponent);

        // Regra Especial: Bónus contra Orcs
        if (opponent instanceof Orc) {
            power += 10;
            // O log ajuda o utilizador a perceber o bónus na GUI
            System.out.println("Enfurecido pela presença de um Orc, " + getName() + " ganha +10 de ataque!");
        }

        return power;
    }
}
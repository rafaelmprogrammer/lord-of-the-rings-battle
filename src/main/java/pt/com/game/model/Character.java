

package pt.com.game.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public abstract class Character {
    private String name;
    private int life;
    private int armour;

    public abstract int calculateAttackPower(Character opponent);

    // Método para o Orc (ou outros) dizerem se têm bónus de perfuração
    public boolean reducesOpponentArmour() {
        return false;
    }

    public void getDamage(int damage) {
        if (damage > 0) {
            this.life -= damage;
            if (this.life < 0) this.life = 0;
        }
    }

    public boolean isAlive() {
        return this.life > 0;
    }

    public void attack(Character opponent) {
        int power = this.calculateAttackPower(opponent);

        // Agora o oponente calcula a sua defesa baseada nas propriedades do atacante
        int armourEffective = opponent.getArmourValueAgainst(this);

        int damage = Math.max(0, power - armourEffective);
        opponent.getDamage(damage);

        System.out.println(this.getName() + " strikes with power " + power +
                " against " + opponent.getName() + " (Armour: " + armourEffective +
                "). Damage: " + damage);

        /*return String.format("%s strikes with power %d against %d the armnor. Damage: %d. (%s stays with %d HP)\n",
                this.name, power, armourEffective, damage, opponent.getName(), opponent.getLife());*/
    }

    public int getArmourValueAgainst(Character attacker) {
        int effective = this.armour;
        // Se o atacante tiver a propriedade de reduzir armadura, aplicamos o bónus
        if (attacker.reducesOpponentArmour()) {
            effective -= (int) (effective * 0.1);
        }
        return effective;
    }


    /*Método para rolar iniciativa, ou seja, que através de um número aleatório entre 1 e 10 se decida quem ataca primeiro
    public int rollInitiative() {
        return (int) (Math.random() * 10) + 1;
    }*/
}
package pt.com.game.model;

import lombok.Getter;

@Getter
public class Battle {
    private final Army heroes;
    private final Army beasts;
    private int shift;

    public Battle(Army heroes, Army beasts) {
        this.heroes = heroes;
        this.beasts = beasts;
        this.shift = 1;
    }

    /*public String playTurn (Character hero, Character beast){
        StringBuilder turnLog = new StringBuilder();

        //Lançamento de dados de iniciativa
        int heroInitiative = hero.rollInitiative();
        int beastInitiative = beast.rollInitiative();

        turnLog.append(String.format("Iniciativa: %s (%d) vs %s (%d)\\n",
                hero.getName(), heroInitiative, beast.getName(), beastInitiative));

        //Determinar quem ataca primeiro
        if (heroInitiative >= beastInitiative) {
            turnLog.append(hero.getName()).append(" attacks first.\\n");
            hero.attack(beast);
            //Se a besta ainda estiver viva, contra-ataca
            if (beast.isAlive()) {
                beast.attack(hero);
            } else {
                turnLog.append(beast.getName()).append(" was defeated and cannot fight back!\\n");
            }
        } else {
            turnLog.append(beast.getName()).append(" attacks first.\\n");
            beast.attack(hero);
            //Se o herói ainda estiver vivo, contra-ataca
            if (hero.isAlive()) {
                hero.attack(beast);
            } else {
                turnLog.append(hero.getName()).append(" was defeated and cannot fight back!\\n");
            }
        }

        return turnLog.toString();
    }*/

    public void executeCompleteBattle() {
        System.out.println("--- THE FIGHT HAS BEGUN! ---");

        while (heroes.haveSurvivors() && beasts.haveSurvivors()) {
            System.out.println("\nSHIFT " + shift + ":");
            executeShift();

            // Regra do enunciado: após os ataques, retiram-se os mortos
            heroes.cleanDead();
            beasts.cleanDead();

            System.out.println("Survivors - Heroes: " + heroes.getSize() + " | Beasts: " + beasts.getSize());
            shift++;
        }

        displayWinner();
    }

    private void executeShift() {
        // O número de duelos é o tamanho do menor exército
        int numDuels = Math.min(heroes.getSize(), beasts.getSize());

        for (int i = 0; i < numDuels; i++) {
            Character hero = heroes.getCharacter(i);
            Character beast = beasts.getCharacter(i);

            System.out.println("\nCollision between " + hero.getName() + " and " + beast.getName());

            // O Herói ataca a Besta
            hero.attack(beast);

            // A Besta ataca o Herói (apenas se ainda estiver viva após o ataque do herói)
            if (beast.isAlive()) {
                beast.attack(hero);
            } else {
                System.out.println(beast.getName() + " was defeated and cannot fight back!");
            }
        }
    }

    private void displayWinner() {
        System.out.println("\n===============================================");
        if (heroes.haveSurvivors()) {
            System.out.println("VICTORY FOR THE HEROES! Middle Earth is safe.");
        } else {
            System.out.println("VICTORY FOR THE BEASTS! Darkness has triumphed.");
        }
        System.out.println("===============================================");
    }
}
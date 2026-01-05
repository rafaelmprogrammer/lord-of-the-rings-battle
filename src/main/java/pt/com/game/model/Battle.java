package pt.com.game.model;

import lombok.Getter;
import pt.com.game.exception.BattleException;
import pt.com.game.util.Dice;

/**
 * Battle class.
 * Executes the combat between two armies (heroes vs beasts).
 * Handles initiative, shifts, duels, and declares the winner.
 */
@Getter
public class Battle {
    private final Army heroes;
    private final Army beasts;
    private int shift;
    private Boolean heroesAttackFirst = null; // initiative decided once at start
    private final BattleLog log = new BattleLog();

    public Battle(Army heroes, Army beasts) {
        if (heroes == null || beasts == null || heroes.isEmpty() || beasts.isEmpty()) {
            throw new BattleException("Cannot start battle: both armies must be initialized and non-empty!");
        }
        this.heroes = heroes;
        this.beasts = beasts;
        this.shift = 1;
    }

    /**
     * Executes the entire battle until one army is defeated.
     * @return the result of the battle
     */
    public BattleResult executeCompleteBattle() {
        log.addEntry("--- THE FIGHT HAS BEGUN! ---");

        while (heroes.haveSurvivors() && beasts.haveSurvivors()) {
            log.addEntry("\nSHIFT " + shift + ":");
            executeShift();

            heroes.cleanDead();
            beasts.cleanDead();

            log.addEntry("Survivors - Heroes: " + heroes.getSize() + " | Beasts: " + beasts.getSize());
            shift++;
        }
        return displayWinner();
    }

    /**
     * Executes one shift (round of duels).
     */
    private void executeShift() {
        int numDuels = Math.min(heroes.getSize(), beasts.getSize());

        // Initiative decided only once at the start of battle
        if (heroesAttackFirst == null) {
            int hInit = Dice.roll(20);
            int bInit = Dice.roll(20);

            log.addEntry(String.format("Initial Initiative: Heroes (%d) vs Beasts (%d)", hInit, bInit));

            heroesAttackFirst = (hInit >= bInit);

            log.addEntry(heroesAttackFirst
                    ? "Heroes won the initiative for the entire battle!"
                    : "Beasts won the initiative for the entire battle!");
        }

        for (int i = 0; i < numDuels; i++) {
            Fightable hero = heroes.getCharacter(i);
            Fightable beast = beasts.getCharacter(i);

            if (hero == null || beast == null) continue;

            //Garantir que ambos estão vivos para começar o duelo do turno
            if (!hero.isAlive() || !beast.isAlive()) continue;

            log.addEntry("\nCollision: " + hero.getName() + " vs " + beast.getName());

            // Exemplo simplificado: Heróis atacam sempre primeiro
            log.addEntry("[Hero Attack]");
            log.addEntry(hero.attack(beast));
            
            if (beast.isAlive()) {
                log.addEntry("[Beast Counter-Attack]");
                log.addEntry(beast.attack(hero));
            } else {
                log.addEntry(beast.getName() + " was defeated and cannot counter-attack!");
            }
        }
    }

    /**
     * Displays the winner at the end of the battle.
     */
    private BattleResult displayWinner() {
        log.addEntry("\n===============================================");
        if (heroes.haveSurvivors()) {
            log.addEntry("VICTORY FOR THE HEROES! Middle Earth is safe.");
            log.addEntry("===============================================");
            return BattleResult.HEROES_WIN;
        } else if (beasts.haveSurvivors()) {
            log.addEntry("VICTORY FOR THE BEASTS! Darkness has triumphed.");
            log.addEntry("===============================================");
            return BattleResult.BEASTS_WIN;
        } else {
            log.addEntry("It's a draw!");
            log.addEntry("===============================================");
            return BattleResult.DRAW;
        }
    }

    /**
     * Returns the full battle log.
     */
    public String getBattleLog() {
        return log.getFullLog();
    }
}
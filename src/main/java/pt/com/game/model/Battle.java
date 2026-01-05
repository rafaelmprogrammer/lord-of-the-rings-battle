package pt.com.game.model;

import lombok.Getter;
import pt.com.game.exception.BattleException;


/**
 * Orchestrates the combat between two armies. 
 * Executes turns (shifts) until total victory or a draw is achieved.
 */
@Getter
public class Battle {
    private final Army heroes;
    private final Army beasts;
    private int shift;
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
     * Runs the simulation loop until one side is wiped out.
     * @return The final result of the confrontation.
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
     * Executes a single round of duels between positioned opponents.
     * Heroes always strike first in each duel.
     */
    private void executeShift() {
        int numDuels = Math.min(heroes.getSize(), beasts.getSize());

        for (int i = 0; i < numDuels; i++) {
            Fightable hero = heroes.getCharacter(i);
            Fightable beast = beasts.getCharacter(i);

            if (hero == null || beast == null) continue;

            //Garantir que ambos estão vivos para começar o duelo do turno
            if (!hero.isAlive() || !beast.isAlive()) continue;

            log.addEntry("\nDuel " + (i + 1) + ": " + hero.getName() + " vs " + beast.getName());

            //Heroes always attack first
            log.addEntry("[Hero Attack]");
            log.addEntry(hero.attack(beast));

            //Beasts only counter-attacks if still alive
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
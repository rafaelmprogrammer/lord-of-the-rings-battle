package pt.com.game.model;

import lombok.Getter;
import pt.com.game.exception.BattleException;

/**
 * Orchestrates the combat between two armies.
 * Runs rounds until one army is wiped out, or until the round limit
 * is reached (a safety net so a battle where nobody can deal damage
 * still ends, as a draw).
 */
@Getter
public class Battle {

    /** Safety limit: after this many rounds the battle ends as a draw. */
    public static final int MAX_ROUNDS = 500;

    private static final String SEPARATOR = "===============================================";

    private final Army heroes;
    private final Army beasts;
    private int round;
    private final BattleLog log = new BattleLog();

    public Battle(Army heroes, Army beasts) {
        if (heroes == null || beasts == null || heroes.isEmpty() || beasts.isEmpty()) {
            throw new BattleException("Cannot start battle: both armies must be initialized and non-empty!");
        }
        this.heroes = heroes;
        this.beasts = beasts;
        this.round = 1;
    }

    /**
     * Runs the simulation loop until one side is wiped out or the round limit is reached.
     * @return The final result of the confrontation.
     */
    public BattleResult executeCompleteBattle() {
        log.addEntry("--- THE FIGHT HAS BEGUN! ---");

        while (heroes.haveSurvivors() && beasts.haveSurvivors() && round <= MAX_ROUNDS) {
            log.addEntry("\nROUND " + round + ":");
            executeRound();

            heroes.cleanDead();
            beasts.cleanDead();

            log.addEntry("Survivors - Heroes: " + heroes.getSize() + " | Beasts: " + beasts.getSize());
            round++;
        }
        return displayWinner();
    }

    /**
     * Executes a single round of duels between opponents in the same position.
     * Heroes always strike first in each duel.
     */
    private void executeRound() {
        int numDuels = Math.min(heroes.getSize(), beasts.getSize());

        for (int i = 0; i < numDuels; i++) {
            Fightable hero = heroes.getCharacter(i);
            Fightable beast = beasts.getCharacter(i);

            // Both must be alive to start this round's duel
            if (!hero.isAlive() || !beast.isAlive()) {
                continue;
            }

            log.addEntry("\nDuel " + (i + 1) + ": " + hero.getName() + " vs " + beast.getName());

            // Heroes always attack first
            log.addEntry("[Hero Attack]");
            log.addEntry(hero.attack(beast));

            // Beasts only counter-attack if still alive
            if (beast.isAlive()) {
                log.addEntry("[Beast Counter-Attack]");
                log.addEntry(beast.attack(hero));
            } else {
                log.addEntry(beast.getName() + " was defeated and cannot counter-attack!");
            }
        }
    }

    /**
     * Writes the outcome to the log and returns it.
     */
    private BattleResult displayWinner() {
        log.addEntry("\n" + SEPARATOR);
        BattleResult result;
        if (heroes.haveSurvivors() && beasts.haveSurvivors()) {
            log.addEntry("It's a draw! No winner after " + MAX_ROUNDS
                    + " rounds: the armour is too strong for the attacks to get through.");
            result = BattleResult.DRAW;
        } else if (heroes.haveSurvivors()) {
            log.addEntry("VICTORY FOR THE HEROES! Middle Earth is safe.");
            result = BattleResult.HEROES_WIN;
        } else if (beasts.haveSurvivors()) {
            log.addEntry("VICTORY FOR THE BEASTS! Darkness has triumphed.");
            result = BattleResult.BEASTS_WIN;
        } else {
            log.addEntry("It's a draw!");
            result = BattleResult.DRAW;
        }
        log.addEntry(SEPARATOR);
        return result;
    }

    /**
     * Returns the full battle log.
     */
    public String getBattleLog() {
        return log.getFullLog();
    }
}

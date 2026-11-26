package pt.com.game.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for the Battle engine.
 * Ensures the simulation loop correctly identifies winners and terminates
 * when an army is defeated.
 */
class BattleFlowTest {

    @Test
    void testBattleEndsWhenHeroArmyIsWiped() {
        Army heroes = new Army();
        Army beasts = new Army();

        heroes.addCharacter(new Hobbit("Frodo", 1, 0)); // Weak
        beasts.addCharacter(new Orc("Lurtz", 100, 50)); // Strong

        Battle battle = new Battle(heroes, beasts);
        battle.executeCompleteBattle();

        assertFalse(heroes.haveSurvivors(), "Battle should end with hero army wiped out.");
        assertTrue(beasts.haveSurvivors(), "Beasts should be the winners in this scenario.");
    }

    @Test
    void testBattleEndsWhenBeastArmyIsWiped() {
        Army heroes = new Army();
        Army beasts = new Army();

        heroes.addCharacter(new Elf("Legolas", 200, 50)); // Strong
        beasts.addCharacter(new Orc("WeakOrc", 1, 0));    // Weak

        Battle battle = new Battle(heroes, beasts);
        battle.executeCompleteBattle();

        assertTrue(heroes.haveSurvivors(), "Heroes should be the winners in this scenario.");
        assertFalse(beasts.haveSurvivors(), "Battle should end with beast army wiped out.");
    }

    @Test
    void testBattleWhereNobodyCanBeHurtEndsAsDrawAtTheRoundLimit() {
        Army heroes = new Army();
        Army beasts = new Army();

        // Armour above every possible roll: no damage is ever dealt
        heroes.addCharacter(new Human("Iron Man", 100, 500));
        beasts.addCharacter(new Troll("Stone Troll", 100, 500));

        Battle battle = new Battle(heroes, beasts);
        BattleResult result = battle.executeCompleteBattle();

        assertEquals(BattleResult.DRAW, result, "An unwinnable battle must end as a draw.");
        assertEquals(Battle.MAX_ROUNDS + 1, battle.getRound(), "The battle must stop at the round limit.");
    }

    @Test
    void testBattleWithEqualStrengthArmies() {
        Army heroes = new Army();
        Army beasts = new Army();

        heroes.addCharacter(new Human("Aragorn", 100, 30));
        beasts.addCharacter(new Troll("CaveTroll", 100, 30));

        Battle battle = new Battle(heroes, beasts);
        battle.executeCompleteBattle();

        // One of the armies must be wiped out
        assertTrue(!heroes.haveSurvivors() || !beasts.haveSurvivors(),
                "Battle must end with one army defeated.");
    }
}
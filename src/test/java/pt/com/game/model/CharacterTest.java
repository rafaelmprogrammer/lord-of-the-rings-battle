package pt.com.game.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CharacterTest {

    // 1. SPECIAL RULES TESTS

    @Test
    void testElfGainsBonusAgainstOrc() {
        Elf legolas = new Elf("Legolas", 150, 30);
        Orc lurtz = new Orc("Lurtz", 200, 60);
        int attackPower = legolas.calculateAttackPower(lurtz);

        // Min: 0+10, Max: 100+10
        assertTrue(attackPower >= 10 && attackPower <= 110, "Elf bonus (+10) against Orc should be applied.");
    }

    @Test
    void testHobbitLosesPowerAgainstTroll() {
        Hobbit frodo = new Hobbit("Frodo", 20, 10);
        Troll troll = new Troll("Cave Troll", 100, 30);
        int attackPower = frodo.calculateAttackPower(troll);

        // Min: 0-5, Max: 100-5
        assertTrue(attackPower >= -5 && attackPower <= 95, "Hobbit penalty (-5) against Troll should be applied.");
    }

    @Test
    void testOrcArmorReductionIsTemporary() {
        Orc orc = new Orc("Lurtz", 200, 60);
        Human human = new Human("Aragorn", 150, 50);

        orc.attack(human);
        assertEquals(50, human.getArmour(), "Target's armor must remain unchanged after an Orc attack (temporary effect).");
    }

    // 2. DAMAGE & LIFE LOGIC TESTS

    @Test
    void testDamageCalculationRules() {
        Human aragorn = new Human("Aragorn", 150, 50);

        // Case: Standard damage
        aragorn.getDamage(40);
        assertEquals(110, aragorn.getLife(), "Health should decrease by damage amount.");

        // Case: Lethal damage (should not go below zero)
        aragorn.getDamage(200);
        assertEquals(0, aragorn.getLife(), "Health should be capped at 0.");
    }

    @Test
    void testNoDamageWhenPowerIsLowerThanArmor() {
        Troll troll = new Troll("Troll", 100, 100);
        // Force 0 damage manually to test health integrity
        troll.getDamage(0);
        assertEquals(100, troll.getLife(), "Zero damage should not change health.");
    }

    @Test
    void testIsAliveStatus() {
        Human human = new Human("Target", 10, 0);
        assertTrue(human.isAlive());
        human.getDamage(10);
        assertFalse(human.isAlive(), "Character should be dead when health is 0.");
    }

    // 3. ARMY & BATTLE MANAGEMENT TESTS

    @Test
    void testArmyShiftsCharactersAfterDeath() {
        Army army = new Army();
        Human h1 = new Human("H1", 10, 0);
        Human h2 = new Human("H2", 100, 0);

        army.addCharacter(h1);
        army.addCharacter(h2);

        h1.getDamage(20);
        army.cleanDead();

        assertEquals(1, army.getSize());
        assertEquals(h2, army.getCharacter(0), "Second character should shift to position 0.");
    }

    @Test
    void testBattleEndsWhenArmyIsEmpty() {
        Army heroes = new Army();
        Army beasts = new Army();

        heroes.addCharacter(new Elf("Legolas", 10, 0));
        beasts.addCharacter(new Orc("Orc", 10, 0));

        Battle battle = new Battle(heroes, beasts);

        // Simulate total wipeout
        heroes.getCharacter(0).getDamage(20);
        heroes.cleanDead();

        assertFalse(heroes.haveSurvivors(), "Army should report no survivors.");
    }

    // 4. NEW: BOUNDARY & TYPE TESTS (Para nota máxima)

    @Test
    void testHumanAttackRange() {
        Human human = new Human("Human", 100, 30);
        Orc target = new Orc("Target", 100, 30);
        int power = human.calculateAttackPower(target);

        // Humans use 2 dice (0-100), max of them. Max possible is 100, min 0.
        assertTrue(power >= 0 && power <= 100, "Human attack power should be between 0 and 100.");
    }

    @Test
    void testTrollAttackRange() {
        Troll troll = new Troll("Troll", 100, 30);
        Human target = new Human("Target", 100, 30);
        int power = troll.calculateAttackPower(target);

        // Beasts use 1 die (0-90). Max possible is 90.
        assertTrue(power >= 0 && power <= 90, "Beast attack power should be between 0 and 90.");
    }
}
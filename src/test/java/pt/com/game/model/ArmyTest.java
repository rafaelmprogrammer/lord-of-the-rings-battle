package pt.com.game.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Army class.
 * Validates adding, retrieving, and cleaning characters.
 */
class ArmyTest {

    @Test
    void testArmyAddAndOrder() {
        Army army = new Army();
        Elf elf = new Elf("Legolas", 100, 10);
        Human human = new Human("Aragorn", 100, 10);

        army.addCharacter(elf);
        army.addCharacter(human);

        assertEquals(2, army.getSize(), "Army should contain 2 members after adding.");
        assertEquals(elf, army.getCharacter(0), "First added character should be at index 0.");
        assertEquals(human, army.getCharacter(1), "Second added character should be at index 1.");
    }

    @Test
    void testGetCharacterOutOfBounds() {
        Army army = new Army();
        assertNull(army.getCharacter(99), "Should return null for out-of-bounds index.");
        assertNull(army.getCharacter(-1), "Should return null for negative index.");
    }

    @Test
    void testRemoveDeadComplex() {
        Army army = new Army();
        Human h1 = new Human("H1", 0, 0); // Dead
        Human h2 = new Human("H2", 50, 0); // Alive
        Human h3 = new Human("H3", 0, 0); // Dead

        army.addCharacter(h1);
        army.addCharacter(h2);
        army.addCharacter(h3);

        army.cleanDead();

        assertEquals(1, army.getSize(), "Only alive characters should remain.");
        assertEquals("H2", army.getCharacter(0).getName(), "Survivor should slide to index 0.");
    }

    @Test
    void testHaveSurvivors() {
        Army army = new Army();
        assertFalse(army.haveSurvivors(), "Empty army should report no survivors.");

        army.addCharacter(new Human("Boromir", 100, 20));
        assertTrue(army.haveSurvivors(), "Army with alive members should report survivors.");
    }

    @Test
    void testIsEmpty() {
        Army army = new Army();
        assertTrue(army.isEmpty(), "New army should be empty.");

        army.addCharacter(new Elf("Legolas", 100, 10));
        assertFalse(army.isEmpty(), "Army with members should not be empty.");
    }
}
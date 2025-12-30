package pt.com.game.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArmyTest {

    @Test
    void testArmyAddAndOrder() {
        Army army = new Army();
        Elf elf = new Elf("Legolas", 100, 10);
        Human human = new Human("Aragorn", 100, 10);

        army.addCharacter(elf);
        army.addCharacter(human);

        assertEquals(2, army.getSize());
        assertEquals(elf, army.getCharacter(0), "O primeiro adicionado deve estar no índice 0");
    }

    @Test
    void testGetCharacterOutOfBounds() {
        Army army = new Army();
        // Testar se o sistema lida com pedidos de índices inexistentes sem crashar
        assertNull(army.getCharacter(99), "Deve retornar null para índices fora do limite");
        assertNull(army.getCharacter(-1), "Deve retornar null para índices negativos");
    }

    @Test
    void testRemoveDeadComplex() {
        Army army = new Army();
        Human h1 = new Human("H1", 0, 0); // Morto
        Human h2 = new Human("H2", 50, 0); // Vivo
        Human h3 = new Human("H3", 0, 0); // Morto

        army.addCharacter(h1);
        army.addCharacter(h2);
        army.addCharacter(h3);

        army.cleanDead();

        assertEquals(1, army.getSize(), "Apenas os vivos devem permanecer");
        assertEquals("H2", army.getCharacter(0).getName(), "O sobrevivente deve deslizar para a posição 0");
    }
}
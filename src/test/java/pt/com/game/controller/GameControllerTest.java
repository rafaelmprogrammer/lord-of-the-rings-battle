package pt.com.game.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameControllerTest {
    private GameController controller;

    @BeforeEach
    void setUp() {
        controller = new GameController();
    }

    @Test
    void testValidateAndAddHeroWithInvalidData() {
        // Teste 1: Vida negativa
        boolean resultNegHealth = controller.validateAndAddHero("Invalid", -10, 20, "Elf");
        assertFalse(resultNegHealth, "Não deve permitir heróis com vida negativa.");

        // Teste 2: Nome vazio ou apenas espaços
        boolean resultEmptyName = controller.validateAndAddHero("   ", 100, 20, "Human");
        assertFalse(resultEmptyName, "Não deve permitir heróis sem nome.");

        // Teste 3: Armadura excessiva (Regra de negócio opcional, ex: max 100)
        boolean resultHighArmor = controller.validateAndAddHero("Tank", 100, 500, "Hobbit");
        assertFalse(resultHighArmor, "Deve validar limites razoáveis de armadura.");
    }

    @Test
    void testBattlePreConditions() {
        // Testar se o Controller impede o início de uma batalha sem combatentes
        // (Isso evita o erro IndexOutOfBoundsException no Model)
        assertFalse(controller.canStartBattle(), "Não deve iniciar batalha com exércitos vazios.");
    }
}
package pt.com.game.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.com.game.view.LogLineClassifier.LineStyle;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the log colouring rules (no JavaFX needed).
 */
class LogLineClassifierTest {

    private LogLineClassifier classifier;

    @BeforeEach
    void setUp() {
        classifier = new LogLineClassifier();
    }

    @Test
    void testStrikeIsColouredByAttackerNotByNamesInTheLine() {
        // The hero's line mentions the beast as the target: it must still be a hero strike
        classifier.classify("[Hero Attack]");
        assertEquals(LineStyle.HERO_STRIKE,
                classifier.classify("Legolas strikes with power 86 against 40 armour. (Beast1 stays with 150 HP)"));

        classifier.classify("[Beast Counter-Attack]");
        assertEquals(LineStyle.BEAST_STRIKE,
                classifier.classify("Lurtz strikes with power 54 against 30 armour. (Legolas stays with 150 HP)"));
    }

    @Test
    void testOutcomeLines() {
        assertEquals(LineStyle.HEROES_VICTORY, classifier.classify("VICTORY FOR THE HEROES! Middle Earth is safe."));
        assertEquals(LineStyle.BEASTS_VICTORY, classifier.classify("VICTORY FOR THE BEASTS! Darkness has triumphed."));
        assertEquals(LineStyle.DRAW, classifier.classify("It's a draw!"));
        assertEquals(LineStyle.RESULT, classifier.classify("Battle Result: HEROES_WIN"));
    }

    @Test
    void testEmptyLinesAreSkipped() {
        assertEquals(LineStyle.SKIP, classifier.classify("   "));
        assertEquals(LineStyle.SKIP, classifier.classify(null));
    }
}

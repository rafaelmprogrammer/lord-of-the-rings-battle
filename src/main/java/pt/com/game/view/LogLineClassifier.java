package pt.com.game.view;

/**
 * Decides how each battle log line should look, without any JavaFX code,
 * so the rules can be unit tested.
 *
 * <p>It is stateful: strike lines are classified by who is attacking,
 * which comes from the "[Hero Attack]" / "[Beast Counter-Attack]" header
 * printed just before them, not by the names that appear in the line.
 */
public class LogLineClassifier {

    /** How a log line should be displayed. */
    public enum LineStyle {
        PLAIN,
        HEADING,
        HERO_STRIKE,
        BEAST_STRIKE,
        HEROES_VICTORY,
        BEASTS_VICTORY,
        DRAW,
        RESULT,
        SKIP
    }

    private boolean heroesAttacking = true;

    public LineStyle classify(String line) {
        if (line == null || line.trim().isEmpty()) {
            return LineStyle.SKIP;
        }
        if (line.startsWith("Battle Result:")) {
            return LineStyle.RESULT;
        }
        if (line.contains("[Hero Attack]")) {
            heroesAttacking = true;
            return LineStyle.PLAIN;
        }
        if (line.contains("[Beast Counter-Attack]")) {
            heroesAttacking = false;
            return LineStyle.PLAIN;
        }
        if (line.contains("THE FIGHT HAS BEGUN")) {
            return LineStyle.HEADING;
        }
        if (line.contains("VICTORY")) {
            return line.contains("HEROES") ? LineStyle.HEROES_VICTORY : LineStyle.BEASTS_VICTORY;
        }
        if (line.toLowerCase().contains("draw")) {
            return LineStyle.DRAW;
        }
        if (line.contains("strikes")) {
            return heroesAttacking ? LineStyle.HERO_STRIKE : LineStyle.BEAST_STRIKE;
        }
        return LineStyle.PLAIN;
    }
}

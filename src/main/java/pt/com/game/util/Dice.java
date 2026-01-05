package pt.com.game.util;

/**
 * Utility class for dice rolls.
 */
public class Dice {

    /**
     * Rolls a single die between 0 and sides (inclusive).
     * Uses Math.random() as per professor requirements.
     */
    public static int roll(int sides) {
        return (int) (Math.random() * (sides + 1));
    }

    /**
     * Rolls two dice and returns the highest value.
     */
    public static int rollTwoAndTakeMax(int sides) {
        return Math.max(roll(sides), roll(sides));
    }
}
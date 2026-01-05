package pt.com.game.util;

/**
 * Global utility for randomized dice rolls.
 * Uses Math.random() as specified in the project requirements.
 */
public class Dice {

    /**
     * Rolls a die with a specified number of sides.
     *
     * @param sides The maximum value possible (inclusive).
     * @return A random integer between 0 and sides.
     */
    public static int roll(int sides) {
        return (int) (Math.random() * (sides + 1));
    }

    /**
     * Rolls two dice and returns the highest value.
     * Requirement: Heroes use this for attack power.
     *
     * @param sides The maximum value possible for each die.
     * @return The maximum value of the two rolls.
     */
    public static int rollTwoAndTakeMax(int sides) {
        return Math.max(roll(sides), roll(sides));
    }
}
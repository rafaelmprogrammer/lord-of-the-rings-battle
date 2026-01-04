package pt.com.game.util;

import java.util.Random;

/**
 * Utility class for dice rolls.
 */
public class Dice {
    private static final Random random = new Random();

    public static int roll(int sides) {
        return random.nextInt(sides + 1); // 0 até sides
    }

    public static int rollTwoAndTakeMax(int sides) {
        return Math.max(roll(sides), roll(sides));
    }
}
package pt.com.game.exception;

/**
 * Thrown when character creation fails due to non-positive life
 * or negative armour values.
 */
public class InvalidCharacterStatsException extends RuntimeException {
    public InvalidCharacterStatsException(String message) {
        super(message);
    }
}
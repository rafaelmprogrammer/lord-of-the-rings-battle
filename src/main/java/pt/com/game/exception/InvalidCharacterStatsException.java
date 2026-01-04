package pt.com.game.exception;

/**
 * Exception thrown when a character is created with invalid stats.
 */
public class InvalidCharacterStatsException extends RuntimeException {
    public InvalidCharacterStatsException(String message) {
        super(message);
    }
}
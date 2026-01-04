package pt.com.game.exception;

/**
 * Exception thrown when trying to start a battle with empty armies.
 */
public class ArmyEmptyException extends RuntimeException {
    public ArmyEmptyException(String message) {
        super(message);
    }
}
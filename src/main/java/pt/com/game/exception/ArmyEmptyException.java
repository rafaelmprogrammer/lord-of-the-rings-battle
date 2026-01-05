package pt.com.game.exception;

/**
 * Thrown when an operation is attempted on an army with no members,
 * such as starting a battle or retrieving a character.
 */
public class ArmyEmptyException extends RuntimeException {
    public ArmyEmptyException(String message) {
        super(message);
    }
}
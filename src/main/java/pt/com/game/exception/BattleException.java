package pt.com.game.exception;

/**
 * General exception for battle-related errors.
 */
public class BattleException extends RuntimeException {
    public BattleException(String message) {
        super(message);
    }
}
package pt.com.game.exception;

/**
 * General exception for logical errors during battle initialization
 * or execution flow.
 */
public class BattleException extends RuntimeException {
    public BattleException(String message) {
        super(message);
    }
}
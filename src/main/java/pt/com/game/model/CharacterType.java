package pt.com.game.model;

/**
 * Enumeration of all available character races in the game.
 * Used by the Factory and Controller to instantiate the correct subclasses.
 */
public enum CharacterType {
    ELF,
    HUMAN,
    HOBBIT,
    ORC,
    TROLL
}
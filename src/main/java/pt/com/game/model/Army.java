package pt.com.game.model;

import lombok.Getter;
import pt.com.game.exception.ArmyEmptyException;
import pt.com.game.exception.InvalidCharacterStatsException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Army class.
 * Represents a collection of fightable entities (heroes or beasts).
 * Provides methods to manage members and check battle status.
 */
@Getter
public class Army {
    private final List<Fightable> members;

    public Army() {
        this.members = new ArrayList<>();
    }

    /**
     * Adds a character to the army.
     * @param character the character to add
     */
    public void addCharacter(Fightable character) {
        if (character == null) {
            throw new InvalidCharacterStatsException("Cannot add null character to army");
        }
        members.add(character);
    }

    /**
     * Removes all dead characters (life <= 0).
     * The ArrayList automatically shifts remaining elements.
     */
    public void cleanDead() {
        members.removeIf(p -> !p.isAlive());
    }

    /**
     * Returns the current size of the army.
     */
    public int getSize() {
        return members.size();
    }

    /**
     * Gets the character at a specific index (for 1vs1 duels).
     * @param index position in the list
     * @return fightable at index
     * @throws ArmyEmptyException if army is empty
     * @throws IndexOutOfBoundsException if index is invalid
     */
    public Fightable getCharacter(int index) {
        if (members.isEmpty()) {
            throw new ArmyEmptyException("Cannot get character from empty army");
        }
        return members.get(index); // IndexOutOfBoundsException é lançado automaticamente se inválido
    }

    /**
     * Returns an unmodifiable view of the army members.
     * Useful for displaying without allowing external modification.
     */
    public List<Fightable> getMembersSafe() {
        return Collections.unmodifiableList(members);
    }

    /**
     * Checks if the army still has at least one survivor.
     */
    public boolean haveSurvivors() {
        return members.stream().anyMatch(Fightable::isAlive);
    }

    /**
     * Checks if the army is empty (no members).
     */
    public boolean isEmpty() {
        return members.isEmpty();
    }
}
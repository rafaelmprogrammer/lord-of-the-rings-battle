package pt.com.game.model;

import pt.com.game.exception.ArmyEmptyException;
import pt.com.game.exception.InvalidCharacterStatsException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages a collection of combatants. 
 * Handles recruitment, removal of the fallen, and maintains army order.
 */
public class Army {
    private final List<Fightable> members;

    public Army() {
        this.members = new ArrayList<>();
    }

    /**
     * Adds a character to the army.
     *
     * @param character the character to add
     */
    public void addCharacter(Fightable character) {
        if (character == null) {
            throw new InvalidCharacterStatsException("Cannot add null character to army");
        }
        members.add(character);
    }

    /**
     * Removes dead characters from the list. 
     * Per requirements, remaining members shift forward to cover the gaps.
     */
    public void cleanDead() {
        members.removeIf(p -> !p.isAlive());
    }

    /**
     * Removes every member, so a new battle can start from an empty army.
     */
    public void clear() {
        members.clear();
    }

    /**
     * Returns the current size of the army.
     */
    public int getSize() {
        return members.size();
    }

    /**
     * Gets the character at a specific index (for 1vs1 duels).
     *
     * @param index position in the list
     * @return fightable at index
     * @throws ArmyEmptyException        if the army is empty
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public Fightable getCharacter(int index) {
        if (members.isEmpty()) {
            throw new ArmyEmptyException("Cannot get character from empty army");
        }
        return members.get(index); // throws IndexOutOfBoundsException if the index is invalid
    }

    /**
     * Checks if there's at least one warrior standing.
     * @return true if there are survivors.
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

    /**
     * Returns an unmodifiable list of members.
     */
    public List<Fightable> getMembers() {
        return Collections.unmodifiableList(members);
    }
}
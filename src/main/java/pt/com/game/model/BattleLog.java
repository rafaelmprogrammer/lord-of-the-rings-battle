package pt.com.game.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to store and format battle logs.
 */
public class BattleLog {
    private final List<String> entries = new ArrayList<>();

    public void addEntry(String entry) {
        entries.add(entry);
    }

    public String getFullLog() {
        return String.join("\n", entries);
    }

    public void clear() {
        entries.clear();
    }
}
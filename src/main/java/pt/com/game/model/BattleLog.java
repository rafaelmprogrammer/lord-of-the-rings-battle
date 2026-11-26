package pt.com.game.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Ordered list of battle events (not thread-safe: the battle runs on one thread).
 * Keeps the engine free of any UI code: each view decides how to show the text.
 */
public class BattleLog {
    private final List<String> entries = new ArrayList<>();

    public void addEntry(String entry) {
        entries.add(entry);
    }

    public String getFullLog() {
        return String.join("\n", entries);
    }
}
package pt.com.game.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Thread-safe container for battle events.
 * Allows decoupled logging between the engine and the UI.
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
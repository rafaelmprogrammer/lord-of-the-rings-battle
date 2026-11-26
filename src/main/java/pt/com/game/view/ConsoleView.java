package pt.com.game.view;

/**
 * Handles terminal-based presentation.
 * Uses ANSI escape codes for colour, and the same {@link LogLineClassifier}
 * as the graphic mode, so both modes colour the battle log the same way.
 */
public class ConsoleView {
    // ANSI escape codes
    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";

    private final LogLineClassifier classifier = new LogLineClassifier();

    /**
     * Displays a generic message.
     *
     * @param message the message to display
     */
    public void displayMessage(String message) {
        if (message != null && !message.isBlank()) {
            System.out.println(message);
        }
    }

    /**
     * Displays a formatted title.
     *
     * @param title the title to display
     */
    public void displayTitle(String title) {
        System.out.println("\n==========================================================");
        System.out.println("      " + (title != null ? title.toUpperCase() : ""));
        System.out.println("==========================================================\n");
    }

    /**
     * Displays an error message in a standardized format.
     *
     * @param error the error message
     */
    public void displayError(String error) {
        System.err.println(RED + "[ERROR] " + error + RESET);
    }

    /**
     * Displays a success message in a standardized format.
     *
     * @param success the success message
     */
    public void displaySuccess(String success) {
        System.out.println(GREEN + "[SUCCESS] " + success + RESET);
    }

    /**
     * Displays one survivor with the life points left.
     */
    public void displaySurvivor(String name, int hp) {
        System.out.println(BLUE + "- " + name + " [HP: " + hp + "]" + RESET);
    }

    /**
     * Prints one battle log line, coloured by who is attacking
     * (green for heroes, red for beasts) and in bold for headings and the outcome.
     */
    public void displayColoredLogLine(String line) {
        switch (classifier.classify(line)) {
            case SKIP -> System.out.println();
            case HEADING, RESULT -> System.out.println(YELLOW + BOLD + line + RESET);
            case HERO_STRIKE -> System.out.println(GREEN + line + RESET);
            case BEAST_STRIKE -> System.out.println(RED + line + RESET);
            case HEROES_VICTORY -> System.out.println(GREEN + BOLD + line + RESET);
            case BEASTS_VICTORY -> System.out.println(RED + BOLD + line + RESET);
            case DRAW -> System.out.println(BOLD + line + RESET);
            case PLAIN -> System.out.println(line);
        }
    }
}

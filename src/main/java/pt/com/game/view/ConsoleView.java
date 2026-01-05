package pt.com.game.view;

/**
 * Handles terminal-based presentation.
 * Uses ANSI escape codes to provide colorized feedback for the user.
 */
public class ConsoleView {
    // ANSI Colors
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String BLUE = "\u001B[34m";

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

    public void displaySurvivor(String name, int hp) {
        System.out.println(BLUE + "- " + name + " [HP: " + hp + "]" + RESET);
    }

    /**
     * Processes a single log line and prints it with ANSI colors in the terminal.
     */
    public void displayColoredLogLine(String line) {
        if (line.contains("[Hero Attack]")) {
            System.out.println(GREEN + line + RESET);
        } else if (line.contains("[Beast Counter-Attack]")) {
            System.out.println(RED + line + RESET);
        } else if (line.contains("VICTORY FOR THE HEROES")) {
            System.out.println(GREEN + "\u001B[1m" + line + RESET); // Negrito + Verde
        } else if (line.contains("VICTORY FOR THE BEASTS")) {
            System.out.println(RED + "\u001B[1m" + line + RESET);   // Negrito + Vermelho
        } else if (line.contains("Duel")) {
            System.out.println("\u001B[33m" + line + RESET);        // Amarelo para cabeçalhos de duelo
        } else {
            System.out.println(line); // Texto normal
        }
    }
}
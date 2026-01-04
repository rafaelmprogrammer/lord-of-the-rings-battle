package pt.com.game.view;

import java.util.Scanner;

/**
 * ConsoleView class.
 * Handles all console input/output for the game.
 * Keeps presentation logic separated from the Model and Controller.
 */
public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Displays a generic message.
     * @param message the message to display
     */
    public void displayMessage(String message) {
        if (message != null && !message.isBlank()) {
            System.out.println(message);
        }
    }

    /**
     * Displays a separator line.
     */
    public void displaySeparator() {
        System.out.println("--------------------------------------------------");
    }

    /**
     * Displays a formatted title.
     * @param title the title to display
     */
    public void displayTitle(String title) {
        System.out.println("\n==========================================================");
        System.out.println("      " + (title != null ? title.toUpperCase() : ""));
        System.out.println("==========================================================\n");
    }

    /**
     * Displays an error message in a standardized format.
     * @param error the error message
     */
    public void displayError(String error) {
        System.err.println("[ERROR] " + error);
    }

    /**
     * Displays a success message in a standardized format.
     * @param success the success message
     */
    public void displaySuccess(String success) {
        System.out.println("[SUCCESS] " + success);
    }

    /**
     * Displays the full battle log line by line.
     * @param log the battle log string
     */
    public void displayBattleLog(String log) {
        if (log != null && !log.isBlank()) {
            for (String line : log.split("\n")) {
                displayMessage(line);
            }
        }
    }

    /**
     * Asks the user for input with a prompt.
     * @param prompt the message to show before input
     * @return the user input string
     */
    public String askInput(String prompt) {
        displayMessage(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Asks the user for an integer input with validation.
     * @param prompt the message to show before input
     * @return the integer entered by the user
     */
    public int askInt(String prompt) {
        while (true) {
            try {
                displayMessage(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                displayError("Invalid number, please try again.");
            }
        }
    }
}
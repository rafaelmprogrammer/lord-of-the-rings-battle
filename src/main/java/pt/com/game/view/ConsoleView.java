package pt.com.game.view;

/**
 * ConsoleView class.
 * Handles all console output for the game.
 * Keeps presentation logic separated from the Model and Controller.
 */
public class ConsoleView {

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

    public void displayBattleLog(String result) {
        System.out.println(result);
    }
}
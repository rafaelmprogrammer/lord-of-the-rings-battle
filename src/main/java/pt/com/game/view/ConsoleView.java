package pt.com.game.view;

public class ConsoleView {

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displaySeparator() {
        System.out.println("--------------------------------------------------");
    }

    public void displayTitle(String title) {
        System.out.println("\n==========================================================");
        System.out.println("      " + title.toUpperCase());
        System.out.println("==========================================================\n");
    }
}
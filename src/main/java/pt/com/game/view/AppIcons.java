package pt.com.game.view;

import javafx.scene.control.Dialog;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.InputStream;

/**
 * Sets the application icon (crossed swords) on any window or dialog.
 * Several sizes are added so the OS picks the sharpest one
 * for the title bar, the taskbar and Alt+Tab.
 */
public final class AppIcons {

    private static final int[] SIZES = {16, 32, 64, 128};

    private AppIcons() {
        // Utility class: no instances
    }

    public static void apply(Stage stage) {
        for (int size : SIZES) {
            InputStream in = AppIcons.class.getResourceAsStream("/icons/icon-" + size + ".png");
            if (in != null) {
                stage.getIcons().add(new Image(in));
            }
        }
    }

    /**
     * Sets the icon on a dialog that has no owner window
     * (owned dialogs already reuse their owner's icon).
     */
    public static void apply(Dialog<?> dialog) {
        Window window = dialog.getDialogPane().getScene().getWindow();
        if (window instanceof Stage dialogStage) {
            apply(dialogStage);
        }
    }
}

module pt.com.game {
    requires javafx.controls;
    requires javafx.graphics;
    requires static lombok;

    // Permite que o JavaFX desenhe as janelas e aceda ao Controller
    opens pt.com.game.view to javafx.graphics;
    opens pt.com.game.controller to javafx.base;
    opens pt.com.game to javafx.graphics;

    exports pt.com.game;
}
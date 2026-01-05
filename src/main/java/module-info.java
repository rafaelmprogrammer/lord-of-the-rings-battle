/**
 * Java Module System configuration.
 * Defines dependencies and reflective access for JavaFX and Lombok.
 */

module pt.com.game {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.base;
    requires static lombok;

    // Allows JavaFX to access private and protected members
    opens pt.com.game.view to javafx.graphics, javafx.base;
    opens pt.com.game.controller to javafx.base;
    opens pt.com.game.model to javafx.base; // útil se usares bindings ou FXML
    opens pt.com.game to javafx.graphics;

    // Exports only the necessary classes for other modules to use
    exports pt.com.game;
    exports pt.com.game.controller;
    exports pt.com.game.view;
    exports pt.com.game.model;
}
/**
 * Java Module System configuration.
 * Defines dependencies and reflective access for JavaFX and Lombok.
 */

module pt.com.game {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.base;
    requires static lombok;

    // JavaFX creates the Application classes (Launcher, GraphicView) by reflection
    opens pt.com.game.view to javafx.graphics;
    opens pt.com.game to javafx.graphics;

    // Packages visible to other modules
    exports pt.com.game;
    exports pt.com.game.controller;
    exports pt.com.game.view;
    exports pt.com.game.model;
}
package app;

import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

// Bygger applikationens rod - binder visibility til AppModel
public class AppViewBuilder {
    private final AppModel model;
    private final Region mainMenuView;
    private final Region settingsView;
    private final Region chatView;
    private final Region gameView;

    public AppViewBuilder(AppModel model, Region mainMenuView, Region settingsView,
                          Region chatView, Region gameView) {
        this.model        = model;
        this.mainMenuView = mainMenuView;
        this.settingsView = settingsView;
        this.chatView     = chatView;
        this.gameView     = gameView;
    }

    public Region build() {
        // Kun én skærm vises ad gangen via visibility-binding
        mainMenuView.visibleProperty().bind(model.mainMenuActive);
        settingsView.visibleProperty().bind(model.settingsActive);
        chatView.visibleProperty().bind(model.chatActive);
        gameView.visibleProperty().bind(model.gameActive);

        return new StackPane(mainMenuView, settingsView, chatView, gameView);
    }
}

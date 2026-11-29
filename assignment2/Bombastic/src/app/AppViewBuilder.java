package app;

import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

// Bygger applikationens øverste view - styrer hvilken skærm der er synlig via model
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
        // Synlighed styres reaktivt via model-properties
        mainMenuView.visibleProperty().bind(model.mainMenuActive);
        settingsView.visibleProperty().bind(model.settingsActive);
        chatView.visibleProperty().bind(model.chatActive);
        gameView.visibleProperty().bind(model.gameActive);

        return new StackPane(mainMenuView, settingsView, chatView, gameView);
    }
}

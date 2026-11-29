package menu;

import app.AppModel;
import javafx.application.Platform;
import javafx.scene.layout.Region;

// Controller for hovedmenuen - opretter ViewBuilder og sender Runnables til navigation
public class MainMenuController {

    private final MainMenuViewBuilder view;

    public MainMenuController(AppModel model, Runnable openSettings, Runnable openChat, Runnable startGame) {
        view = new MainMenuViewBuilder(model, openSettings, openChat, startGame, Platform::exit);
    }

    public Region getView() { return view.build(); }
}

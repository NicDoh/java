package app;

import chat.ChatController;
import game.GameController;
import javafx.scene.layout.Region;
import menu.MainMenuController;
import settings.SettingsController;

// Øverste controller - opretter alle sub-controllers og styrer navigation via model
public class AppController {

    private final AppModel model;
    private final AppViewBuilder view;
    private final GameController gameController;

    public AppController() {
        model = new AppModel();

        gameController = new GameController(model, this::showMainMenu);

        MainMenuController mainMenu = new MainMenuController(model, this::showSettings, this::showChat, this::showGame);
        SettingsController settings = new SettingsController(model, this::showMainMenu);
        ChatController chat         = new ChatController(model, this::showMainMenu);

        view = new AppViewBuilder(model, mainMenu.getView(), settings.getView(), chat.getView(), gameController.getView());
    }

    public Region getView() { return view.build(); }

    private void showMainMenu() {
        model.mainMenuActive.set(true);
        model.settingsActive.set(false);
        model.chatActive.set(false);
        model.gameActive.set(false);
    }

    private void showSettings() {
        model.mainMenuActive.set(false);
        model.settingsActive.set(true);
        model.chatActive.set(false);
        model.gameActive.set(false);
    }

    private void showChat() {
        model.mainMenuActive.set(false);
        model.settingsActive.set(false);
        model.chatActive.set(true);
        model.gameActive.set(false);
    }

    private void showGame() {
        // Start spillet forfra ved hvert nyt spil
        gameController.restart();
        model.mainMenuActive.set(false);
        model.settingsActive.set(false);
        model.chatActive.set(false);
        model.gameActive.set(true);
    }
}

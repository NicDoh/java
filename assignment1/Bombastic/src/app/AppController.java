package app;

import chat.ChatController;
import game.GameController;
import menu.MainMenuController;
import settings.SettingsController;
import javafx.scene.layout.Region;

// Orkestrerer hele applikationen og styrer navigation mellem skærme
public class AppController {
    private final AppModel model;
    private final AppViewBuilder view;

    public AppController() {
        model = new AppModel();

        MainMenuController mainMenu = new MainMenuController(model,
            this::showSettings,
            this::showChat,
            this::showGame
        );
        SettingsController settings = new SettingsController(model, this::showMainMenu);
        ChatController chat         = new ChatController(model, this::showMainMenu);
        GameController game         = new GameController(model, this::showMainMenu);

        view = new AppViewBuilder(model,
            mainMenu.getView(),
            settings.getView(),
            chat.getView(),
            game.getView()
        );
    }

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
        model.mainMenuActive.set(false);
        model.settingsActive.set(false);
        model.chatActive.set(false);
        model.gameActive.set(true);
    }

    public Region getView() {
        return view.build();
    }
}

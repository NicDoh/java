package menu;

import app.AppModel;
import javafx.beans.binding.Bindings;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

// Bygger hovedmenuens UI - ingen logik, kun præsentation
public class MainMenuViewBuilder {

    private final AppModel model;
    private final Runnable openSettings;
    private final Runnable openChat;
    private final Runnable startGame;
    private final Runnable exit;

    public MainMenuViewBuilder(AppModel model, Runnable openSettings, Runnable openChat,
                               Runnable startGame, Runnable exit) {
        this.model        = model;
        this.openSettings = openSettings;
        this.openChat     = openChat;
        this.startGame    = startGame;
        this.exit         = exit;
    }

    public Region build() {
        ImageView bg = new ImageView();
        // Baggrundsbillede bundet reaktivt til model
        bg.imageProperty().bind(Bindings.createObjectBinding(
            () -> loadBg(model.background.get()), model.background
        ));
        bg.setFitWidth(800);
        bg.setFitHeight(580);
        bg.setPreserveRatio(false);

        Button startBtn    = new Button("Start Game");
        Button chatBtn     = new Button("Chat");
        Button settingsBtn = new Button("Settings");
        Button exitBtn     = new Button("Exit");

        startBtn.setOnAction(e -> startGame.run());
        chatBtn.setOnAction(e -> openChat.run());
        settingsBtn.setOnAction(e -> openSettings.run());
        exitBtn.setOnAction(e -> exit.run());

        for (Button btn : new Button[]{startBtn, chatBtn, settingsBtn, exitBtn})
            btn.setPrefWidth(160);

        VBox menu = new VBox(12, startBtn, chatBtn, settingsBtn, exitBtn);
        menu.setAlignment(Pos.CENTER);

        return new StackPane(bg, menu);
    }

    private Image loadBg(String name) {
        return new Image(getClass().getResourceAsStream("/assets/backgrounds/" + name));
    }
}

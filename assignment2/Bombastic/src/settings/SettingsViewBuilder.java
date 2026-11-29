package settings;

import app.AppModel;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

// Bygger indstillingernes UI - ingen logik, kun præsentation
public class SettingsViewBuilder {

    private final AppModel model;
    private final Runnable goBack;

    public SettingsViewBuilder(AppModel model, Runnable goBack) {
        this.model  = model;
        this.goBack = goBack;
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

        // Dropdown-menu til valg af baggrund
        MenuButton bgMenu = new MenuButton("Background");
        MenuItem bg1Item  = new MenuItem("Background 1");
        MenuItem bg2Item  = new MenuItem("Background 2");
        MenuItem bg3Item  = new MenuItem("Background 3");
        bg1Item.setOnAction(e -> { model.background.set("bg1.png"); bgMenu.setText("Background 1"); });
        bg2Item.setOnAction(e -> { model.background.set("bg2.png"); bgMenu.setText("Background 2"); });
        bg3Item.setOnAction(e -> { model.background.set("bg3.png"); bgMenu.setText("Background 3"); });
        bgMenu.getItems().addAll(bg1Item, bg2Item, bg3Item);
        bgMenu.setPrefWidth(200);

        // Dropdown-menu til valg af arena
        MenuButton arenaMenu = new MenuButton("Arena");
        MenuItem a1Item      = new MenuItem("Arena 1");
        MenuItem a2Item      = new MenuItem("Arena 2");
        MenuItem a3Item      = new MenuItem("Arena 3");
        a1Item.setOnAction(e -> { model.arena.set("Arena 1"); arenaMenu.setText("Arena 1"); });
        a2Item.setOnAction(e -> { model.arena.set("Arena 2"); arenaMenu.setText("Arena 2"); });
        a3Item.setOnAction(e -> { model.arena.set("Arena 3"); arenaMenu.setText("Arena 3"); });
        arenaMenu.getItems().addAll(a1Item, a2Item, a3Item);
        arenaMenu.setPrefWidth(200);

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> goBack.run());
        backBtn.setPrefWidth(200);

        VBox panel = new VBox(10, bgMenu, arenaMenu, backBtn);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(30));
        panel.setMaxWidth(240);

        return new StackPane(bg, panel);
    }

    private Image loadBg(String name) {
        return new Image(getClass().getResourceAsStream("/assets/backgrounds/" + name));
    }
}

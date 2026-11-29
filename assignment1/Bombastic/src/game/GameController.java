package game;

import app.AppModel;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

// Spilvisning — spilimplementering kommer i assignment 2
public class GameController {
    private final Runnable goBack;

    public GameController(AppModel model, Runnable goBack) {
        this.goBack = goBack;
    }

    public Region getView() {
        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> goBack.run());
        backBtn.setPrefWidth(160);

        VBox panel = new VBox(backBtn);
        panel.setAlignment(Pos.CENTER);

        return new StackPane(panel);
    }
}

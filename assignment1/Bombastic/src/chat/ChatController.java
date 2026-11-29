package chat;

import app.AppModel;
import javafx.scene.layout.Region;

// Styrer chatrummets logik og sender beskeder til model
public class ChatController {
    private final AppModel model;
    private final ChatViewBuilder view;

    public ChatController(AppModel model, Runnable goBack) {
        this.model = model;
        view = new ChatViewBuilder(model, this::sendMessage, goBack);
    }

    private void sendMessage(String text) {
        if (!text.isEmpty()) model.appendMessage("You: " + text);
    }

    public Region getView() {
        return view.build();
    }
}

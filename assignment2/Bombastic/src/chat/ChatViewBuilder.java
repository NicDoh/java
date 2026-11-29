package chat;

import app.AppModel;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import java.util.function.Consumer;

// Bygger chatrummets UI - ingen logik, kun præsentation
public class ChatViewBuilder {

    private final AppModel model;
    private final Consumer<String> sendMessage;
    private final Runnable goBack;

    public ChatViewBuilder(AppModel model, Consumer<String> sendMessage, Runnable goBack) {
        this.model       = model;
        this.sendMessage = sendMessage;
        this.goBack      = goBack;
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

        // Brugerliste bundet til model via SimpleListProperty
        ListView<String> userList = new ListView<>();
        userList.itemsProperty().bind(model.users);
        userList.setPrefWidth(140);

        TextArea messageArea = new TextArea();
        messageArea.setEditable(false);
        messageArea.setPrefHeight(460);
        // Beskedfelt opdateres reaktivt via model
        model.messages.addListener((obs, old, val) -> {
            messageArea.setText(val);
            messageArea.setScrollTop(Double.MAX_VALUE);
        });

        TextField input = new TextField();
        input.setPromptText("Type a message...");

        Button sendBtn = new Button("Send");
        sendBtn.setOnAction(e -> {
            sendMessage.accept(input.getText().trim());
            input.clear();
        });
        input.setOnAction(e -> sendBtn.fire());

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> goBack.run());

        HBox inputRow = new HBox(8, input, sendBtn, backBtn);
        inputRow.setPadding(new Insets(8));
        HBox.setHgrow(input, Priority.ALWAYS);

        BorderPane chatPanel = new BorderPane();
        chatPanel.setLeft(userList);
        chatPanel.setCenter(messageArea);
        chatPanel.setBottom(inputRow);
        chatPanel.setPadding(new Insets(20));
        chatPanel.setMaxSize(760, 540);

        return new StackPane(bg, chatPanel);
    }

    private Image loadBg(String name) {
        return new Image(getClass().getResourceAsStream("/assets/backgrounds/" + name));
    }
}

package app;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

// Delt model for hele applikationen - indeholder al tilstand
public class AppModel {
    // Aktiv skærm
    public final SimpleBooleanProperty mainMenuActive = new SimpleBooleanProperty(true);
    public final SimpleBooleanProperty settingsActive = new SimpleBooleanProperty(false);
    public final SimpleBooleanProperty chatActive     = new SimpleBooleanProperty(false);
    public final SimpleBooleanProperty gameActive     = new SimpleBooleanProperty(false);

    // Indstillinger
    public final StringProperty background = new SimpleStringProperty("bg1.png");
    public final StringProperty arena      = new SimpleStringProperty("Arena 1");

    // Chat
    private final ObservableList<String> userList =
        FXCollections.observableArrayList("Lars", "Allan", "Baune", "Baunshøj");
    public final SimpleListProperty<String> users = new SimpleListProperty<>(userList);
    public final StringProperty messages = new SimpleStringProperty("");

    public void appendMessage(String msg) {
        messages.set(messages.get() + msg + "\n");
    }
}

package settings;

import app.AppModel;
import javafx.scene.layout.Region;

// Styrer indstillingernes logik
public class SettingsController {
    private final SettingsViewBuilder view;

    public SettingsController(AppModel model, Runnable goBack) {
        view = new SettingsViewBuilder(model, goBack);
    }

    public Region getView() {
        return view.build();
    }
}

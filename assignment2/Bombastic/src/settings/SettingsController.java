package settings;

import app.AppModel;
import javafx.scene.layout.Region;

// Controller for indstillinger - opretter ViewBuilder og sender Runnable til navigation
public class SettingsController {

    private final SettingsViewBuilder view;

    public SettingsController(AppModel model, Runnable goBack) {
        view = new SettingsViewBuilder(model, goBack);
    }

    public Region getView() { return view.build(); }
}

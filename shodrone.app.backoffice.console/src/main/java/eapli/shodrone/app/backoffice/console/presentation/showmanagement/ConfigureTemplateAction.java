package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.actions.Action;

public class ConfigureTemplateAction implements Action {

    @Override
    public boolean execute() {
        return new ConfigureTemplateUI().show();
    }
}
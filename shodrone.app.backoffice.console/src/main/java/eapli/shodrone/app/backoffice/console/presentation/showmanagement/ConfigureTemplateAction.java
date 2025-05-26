package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.actions.Action;
import eapli.shodrone.persistence.impl.jpa.JpaRepositoryFactory;

public class ConfigureTemplateAction implements Action {
    @Override
    public boolean execute() {
        var repository = new JpaRepositoryFactory().proposalTemplates();
        return new ConfigureTemplateUI(repository).show();
    }
}
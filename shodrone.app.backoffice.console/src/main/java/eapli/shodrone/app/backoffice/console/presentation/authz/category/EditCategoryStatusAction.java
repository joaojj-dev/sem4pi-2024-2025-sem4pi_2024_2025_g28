package eapli.shodrone.app.backoffice.console.presentation.authz.category;

import eapli.framework.actions.Action;

public class EditCategoryStatusAction implements Action {

    @Override
    public boolean execute() {
        return new EditCategoryStatusUI().show();
    }
}

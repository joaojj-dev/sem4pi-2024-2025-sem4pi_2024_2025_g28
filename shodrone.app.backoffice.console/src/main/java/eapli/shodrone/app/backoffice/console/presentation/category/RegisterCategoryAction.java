package eapli.shodrone.app.backoffice.console.presentation.category;


import eapli.framework.actions.Action;

public class RegisterCategoryAction implements Action {

    @Override
    public boolean execute() {
        return new RegisterCategoryUI().show();
    }
}
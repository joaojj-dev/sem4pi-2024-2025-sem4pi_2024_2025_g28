package eapli.shodrone.figuremanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;

public class TemplatePasswordPolicy implements PasswordPolicy {
    @Override
    public boolean isSatisfiedBy(String rawPassword) {
        return true;
    }
}

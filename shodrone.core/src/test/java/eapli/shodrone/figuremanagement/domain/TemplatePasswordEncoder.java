package eapli.shodrone.figuremanagement.domain;

import org.springframework.security.crypto.password.PasswordEncoder;

public class TemplatePasswordEncoder implements PasswordEncoder {
    @Override
    public String encode(CharSequence rawPassword) {
        return rawPassword.toString();
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return rawPassword.toString().equals(encodedPassword);
    }
}

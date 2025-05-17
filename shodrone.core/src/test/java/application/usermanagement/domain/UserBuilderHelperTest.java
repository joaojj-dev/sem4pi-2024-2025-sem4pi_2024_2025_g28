package application.usermanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import org.junit.jupiter.api.Test;
import usermanagement.domain.UserBuilderHelper;
import utentemanagement.domain.SignupRequestBuilder;

import static org.junit.jupiter.api.Assertions.*;

class UserBuilderHelperTest {

    @Test
    void testBuilderReturnsSystemUserBuilder() {
        SystemUserBuilder builder = UserBuilderHelper.builder();
        assertNotNull(builder, "SystemUserBuilder não deve ser nulo");
        assertTrue(builder instanceof SystemUserBuilder, "Deve retornar uma instância de SystemUserBuilder");
    }

    @Test
    void testSignupBuilderReturnsSignupRequestBuilder() {
        SignupRequestBuilder signupBuilder = UserBuilderHelper.signupBuilder();
        assertNotNull(signupBuilder, "SignupRequestBuilder não deve ser nulo");
        assertTrue(signupBuilder instanceof SignupRequestBuilder, "Deve retornar uma instância de SignupRequestBuilder");
    }
}
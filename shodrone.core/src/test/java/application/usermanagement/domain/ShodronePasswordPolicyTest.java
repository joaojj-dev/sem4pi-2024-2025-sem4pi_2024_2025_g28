package application.usermanagement.domain;

import org.junit.jupiter.api.Test;
import usermanagement.domain.ShodronePasswordPolicy;

import static org.junit.jupiter.api.Assertions.*;

class ShodronePasswordPolicyTest {

    private final ShodronePasswordPolicy policy = new ShodronePasswordPolicy();

    @Test
    void testPasswordMeetsRequirements() {
        assertTrue(policy.isSatisfiedBy("Password1"));
    }

    @Test
    void testPasswordTooShort() {
        assertFalse(policy.isSatisfiedBy("Pass1"));
    }

    @Test
    void testPasswordWithoutDigit() {
        assertFalse(policy.isSatisfiedBy("Password"));
    }

    @Test
    void testPasswordWithoutCapitalLetter() {
        assertFalse(policy.isSatisfiedBy("password1"));
    }

    @Test
    void testPasswordStrengthWeak() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.WEAK, policy.strength("Pass1"));
    }

    @Test
    void testPasswordStrengthGood() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.GOOD, policy.strength("Password1"));
    }

    @Test
    void testPasswordStrengthExcellent() {
        assertEquals(ShodronePasswordPolicy.PasswordStrength.EXCELENT, policy.strength("Password1$"));
    }
}
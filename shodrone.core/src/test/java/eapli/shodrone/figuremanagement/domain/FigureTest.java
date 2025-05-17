package eapli.shodrone.figuremanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.*;
import eapli.framework.general.domain.model.Designation;
import eapli.shodrone.customermanagement.domain.Customer;
import eapli.shodrone.customermanagement.domain.VatNumber;
import eapli.shodrone.customermanagement.domain.Address;
import eapli.shodrone.customermanagement.domain.CustomerStatus;
import eapli.shodrone.customermanagement.domain.PhoneNumber;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class TemplatePasswordPolicy implements PasswordPolicy {
    @Override
    public boolean isSatisfiedBy(String rawPassword) {
        return true;
    }
}

class TemplatePasswordEncoder implements PasswordEncoder {
    @Override
    public String encode(CharSequence rawPassword) {
        return rawPassword.toString();
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return rawPassword.toString().equals(encodedPassword);
    }
}

class FigureTest {
    private SystemUser userTemplate() {
        PasswordPolicy policy = new TemplatePasswordPolicy();
        PasswordEncoder encoder = new TemplatePasswordEncoder();
        return new SystemUserBuilder(policy, encoder)
                .withUsername("user1")
                .withPassword("Password1")
                .withName("User", "Test")
                .withEmail("user@test.com")
                .build();
    }

    private Customer customerTemplate() {
        return new Customer(
                Designation.valueOf("customer n1"),
                new VatNumber("123456789"),
                new Address("Test Street", "4000-000"),
                CustomerStatus.valueOf("CREATED"),
                new PhoneNumber("962345678")
        );
    }

    @Test
    void testValidFigureCreationPublic() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        SystemUser user = userTemplate();
        Figure f = new Figure(cat, desc, code, "v1", true, null, user);
        assertEquals("cat", f.categoryName());
        assertEquals(desc, f.description());
        assertEquals(code, f.code());
        assertEquals("v1", f.version());
        assertTrue(f.isPublic());
        assertNull(f.customer());
        assertEquals(user, f.createdBy());
    }

    @Test
    void testValidFigureCreationPrivate() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        SystemUser user = userTemplate();
        Customer customer = customerTemplate();
        Figure f = new Figure(cat, desc, code, "v1", false, customer, user);
        assertEquals("cat", f.categoryName());
        assertEquals(desc, f.description());
        assertEquals(code, f.code());
        assertEquals("v1", f.version());
        assertFalse(f.isPublic());
        assertEquals(customer, f.customer());
        assertEquals(user, f.createdBy());
    }

    @Test
    void testSetAndIsPublic() {
        Category cat = new Category("cat");
        SystemUser user = userTemplate();
        Customer customer = customerTemplate();
        Figure f = new Figure(cat, new Description("desc"), new Code("c1"), "v1", false, customer, user);
        f.setPublic(true);
        assertTrue(f.isPublic());
        f.setPublic(false);
        assertFalse(f.isPublic());
    }

    @Test
    void testEqualsAndHashCode() {
        Category cat = new Category("cat");
        SystemUser user = userTemplate();
        Customer customer = customerTemplate();
        Figure f1 = new Figure(cat, new Description("desc"), new Code("c1"), "v1", false, customer, user);
        Figure f2 = f1;
        assertEquals(f1, f2);
        assertEquals(f1.hashCode(), f2.hashCode());
    }

    @Test
    void testFigureCreationWithNullArgumentsThrows() {
        Category cat = new Category("cat");
        Description desc = new Description("desc");
        Code code = new Code("c1");
        SystemUser user = userTemplate();
        assertThrows(IllegalArgumentException.class, () -> new Figure(null, desc, code, "v1", true, null, user));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, null, code, "v1", true, null, user));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, null, "v1", true, null, user));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, code, null, true, null, user));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, code, "v1", true, null, null));
        assertThrows(IllegalArgumentException.class, () -> new Figure(cat, desc, code, "v1", false, null, user));
    }
}
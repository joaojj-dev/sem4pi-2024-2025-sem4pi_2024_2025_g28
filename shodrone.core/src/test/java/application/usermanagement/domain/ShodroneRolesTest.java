package application.usermanagement.domain;

import eapli.framework.infrastructure.authz.domain.model.Role;
import org.junit.jupiter.api.Test;
import usermanagement.domain.ShodroneRoles;

import static org.junit.jupiter.api.Assertions.*;

class ShodroneRolesTest {

    @Test
    void testNonUserValues() {
        Role[] roles = ShodroneRoles.nonUserValues();
        assertNotNull(roles);
        assertTrue(roles.length > 0);
    }

    @Test
    void testIsCollaborator() {
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.ADMIN));
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.CRM_COLLABORATOR));
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.CRM_MANAGER));
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.DRONE_TECH));
        assertTrue(new ShodroneRoles().isCollaborator(ShodroneRoles.SHOW_DESIGNER));
        assertFalse(new ShodroneRoles().isCollaborator(ShodroneRoles.UTENTE));
        assertFalse(new ShodroneRoles().isCollaborator(ShodroneRoles.REPRESENTATIVE));
        assertFalse(new ShodroneRoles().isCollaborator(ShodroneRoles.CUSTOMER));
    }
}
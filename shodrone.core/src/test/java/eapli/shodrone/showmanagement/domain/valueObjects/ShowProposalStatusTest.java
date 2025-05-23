package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShowProposalStatusTest {
    @Test
    public void testValidStatusAccepted() {
        ShowProposalStatus status = ShowProposalStatus.ACCEPTED;
        assertEquals(ShowProposalStatus.ACCEPTED, status);
    }

    @Test
    public void testValidStatusPending() {
        ShowProposalStatus status = ShowProposalStatus.PENDING;
        assertEquals(ShowProposalStatus.PENDING, status);
    }

    @Test
    public void testValidStatusRejected() {
        ShowProposalStatus status = ShowProposalStatus.REJECTED;
        assertEquals(ShowProposalStatus.REJECTED, status);
    }



    @Test
    public void testInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () -> {
            ShowProposalStatus status = ShowProposalStatus.valueOf("invalid");
        });
    }
}

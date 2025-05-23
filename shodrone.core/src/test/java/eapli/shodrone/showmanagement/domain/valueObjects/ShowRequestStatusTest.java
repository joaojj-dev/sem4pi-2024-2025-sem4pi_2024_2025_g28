package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShowRequestStatusTest {

    @Test
    public void testValidStatusConcluded() {
        ShowRequestStatus status = ShowRequestStatus.CONCLUDED;
        assertEquals(ShowRequestStatus.CONCLUDED, status);
    }

    @Test
    public void testValidStatusPending() {
        ShowRequestStatus status = ShowRequestStatus.PENDING;
        assertEquals(ShowRequestStatus.PENDING, status);
    }

    @Test
    public void testValidStatusRejected() {
        ShowRequestStatus status = ShowRequestStatus.REJECTED;
        assertEquals(ShowRequestStatus.REJECTED, status);
    }

    @Test
    public void testValidStatusCancelled() {
        ShowRequestStatus status = ShowRequestStatus.CANCELLED;
        assertEquals(ShowRequestStatus.CANCELLED, status);
    }

    @Test
    public void testInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () -> {
            ShowRequestStatus status = ShowRequestStatus.valueOf("invalid");
        });
    }
}
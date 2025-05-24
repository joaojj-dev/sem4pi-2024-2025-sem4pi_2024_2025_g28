package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SequenceTest {
    @Test
    public void testValidSequence() {
        Sequence seq = new Sequence("Sequence-001");
        assertEquals("Sequence-001", seq.sequence());
    }

    @Test
    public void testInvalidSequence() {
        assertThrows(IllegalArgumentException.class, () -> new Sequence(""));
    }
}

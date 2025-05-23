package eapli.shodrone.showmanagement.domain.entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SequenceOfFiguresTest {

    @Test
    public void testValidSequence() {
        SequenceOfFigures sequence = new SequenceOfFigures("Figure 1", "Figure 2", "Figure 3");
        assertEquals(3, sequence.figures().size());
    }

    @Test
    public void testEmptySequence() {
        assertThrows(IllegalArgumentException.class, () -> new SequenceOfFigures());
    }
}
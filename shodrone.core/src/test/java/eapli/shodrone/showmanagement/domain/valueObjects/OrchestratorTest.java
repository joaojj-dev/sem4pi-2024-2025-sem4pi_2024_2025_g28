package eapli.shodrone.showmanagement.domain.valueObjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrchestratorTest {
    @Test
    public void testValidOrchestrator() {
        Orchestrator orch = new Orchestrator("Main Orchestrator");
        assertEquals("Main Orchestrator", orch.value());
    }

    @Test
    public void testInvalidOrchestrator() {
        assertThrows(IllegalArgumentException.class, () -> new Orchestrator(""));
    }
}

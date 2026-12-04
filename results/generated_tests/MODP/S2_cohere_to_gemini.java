package humaneval;

import humaneval.correct.MODP;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MODPTest {

    @Test
    public void testModpNormalCases() {
        assertEquals(3, MODP.modp(3, 5));
        assertEquals(2, MODP.modp(1101, 101));
        assertEquals(8, MODP.modp(3, 11));
        assertEquals(1, MODP.modp(100, 101));
    }

    @Test
    public void testModpBoundaryValues() {
        assertEquals(1, MODP.modp(0, 101));
        assertEquals(0, MODP.modp(0, 1));
        assertEquals(1, MODP.modp(0, 1000));
    }

    @Test
    public void testModpEdgeCases() {
        assertEquals(0, MODP.modp(1, 1));
        assertEquals(2, MODP.modp(2, 3));
        assertEquals(4, MODP.modp(4, 5));
    }

    @Test
    public void testModpZeroN() {
        assertEquals(1, MODP.modp(0, 5));
        assertEquals(0, MODP.modp(0, 1));
    }

    @Test
    public void testModpLargeN() {
        // Test with larger values to ensure loop execution and correctness
        assertEquals(2, MODP.modp(10, 10));
        assertEquals(4, MODP.modp(10, 7));
    }
}
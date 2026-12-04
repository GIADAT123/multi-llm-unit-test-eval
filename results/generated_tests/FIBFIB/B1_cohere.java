package humaneval;

import humaneval.correct.FIBFIB;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FIBFIBTest {

    @Test
    void testFibfib_NormalCase() {
        assertEquals(0, FIBFIB.fibfib(1));
        assertEquals(4, FIBFIB.fibfib(5));
        assertEquals(24, FIBFIB.fibfib(8));
    }

    @Test
    void testFibfib_BoundaryValues() {
        assertEquals(0, FIBFIB.fibfib(0));
        assertEquals(0, FIBFIB.fibfib(1));
        assertEquals(1, FIBFIB.fibfib(2));
    }

    @Test
    void testFibfib_EdgeCases() {
        assertEquals(0, FIBFIB.fibfib(3));
        assertEquals(2, FIBFIB.fibfib(4));
        assertEquals(8, FIBFIB.fibfib(6));
    }

    @Test
    void testFibfib_NegativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> FIBFIB.fibfib(-1));
        assertThrows(IllegalArgumentException.class, () -> FIBFIB.fibfib(-5));
    }
}
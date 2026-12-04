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
        // According to specification:
        // fibfib(0) == 0
        // fibfib(1) == 0
        // fibfib(2) == 1
        // fibfib(3) == fibfib(2) + fibfib(1) + fibfib(0) = 1 + 0 + 0 = 1
        assertEquals(1, FIBFIB.fibfib(3));
        // fibfib(4) == fibfib(3) + fibfib(2) + fibfib(1) = 1 + 1 + 0 = 2
        assertEquals(2, FIBFIB.fibfib(4));
        // fibfib(6) == fibfib(5) + fibfib(4) + fibfib(3) = 4 + 2 + 1 = 7
        assertEquals(7, FIBFIB.fibfib(6));
    }
}
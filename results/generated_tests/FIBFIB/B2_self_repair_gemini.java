package humaneval;

import humaneval.correct.FIBFIB;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIBFIBTest {

    @Test
    public void testBaseCases() {
        assertEquals(0, FIBFIB.fibfib(0));
        assertEquals(0, FIBFIB.fibfib(1));
        assertEquals(1, FIBFIB.fibfib(2));
    }

    @Test
    public void testSmallSequenceValues() {
        // fibfib(3) = fibfib(2) + fibfib(1) + fibfib(0) = 1 + 0 + 0 = 1
        assertEquals(1, FIBFIB.fibfib(3));
        
        // fibfib(4) = fibfib(3) + fibfib(2) + fibfib(1) = 1 + 1 + 0 = 2
        assertEquals(2, FIBFIB.fibfib(4));
        
        // fibfib(5) = fibfib(4) + fibfib(3) + fibfib(2) = 2 + 1 + 1 = 4
        assertEquals(4, FIBFIB.fibfib(5));
    }

    @Test
    public void testLargerSequenceValues() {
        // As given in docstring: fibfib(8) == 24
        assertEquals(24, FIBFIB.fibfib(8));
    }
}
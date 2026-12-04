package humaneval;

import humaneval.correct.FIB;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FIBTest {

    @Test
    void testFibNormalCases() {
        assertEquals(55, FIB.fib(10));
        assertEquals(1, FIB.fib(1));
        assertEquals(21, FIB.fib(8));
    }

    @Test
    void testFibBoundaryValues() {
        assertEquals(0, FIB.fib(0));
        assertEquals(1, FIB.fib(1));
        assertEquals(1, FIB.fib(2));
    }

    @Test
    void testFibEdgeCases() {
        assertEquals(3, FIB.fib(3));
        assertEquals(8, FIB.fib(5));
        assertEquals(13, FIB.fib(6));
    }

    @Test
    void testFibNegativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> FIB.fib(-1));
        assertThrows(IllegalArgumentException.class, () -> FIB.fib(-5));
    }
}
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
        assertEquals(2, FIB.fib(3));
        assertEquals(3, FIB.fib(4));
        assertEquals(5, FIB.fib(5));
        assertEquals(8, FIB.fib(6));
    }

    @Test
    void testFibNegativeNumbers() {
        // The implementation does not handle negative numbers and results in a StackOverflowError due to infinite recursion.
        // We assert StackOverflowError to match the actual behavior of the current source code implementation.
        assertThrows(StackOverflowError.class, () -> FIB.fib(-1));
        assertThrows(StackOverflowError.class, () -> FIB.fib(-5));
    }
}
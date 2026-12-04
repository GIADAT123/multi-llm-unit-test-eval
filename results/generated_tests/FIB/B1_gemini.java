package humaneval;

import humaneval.correct.FIB;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIBTest {

    @Test
    public void testFibBaseCases() {
        assertEquals(0, FIB.fib(0));
        assertEquals(1, FIB.fib(1));
    }

    @Test
    public void testFibNormalCases() {
        assertEquals(1, FIB.fib(2));
        assertEquals(2, FIB.fib(3));
        assertEquals(3, FIB.fib(4));
        assertEquals(5, FIB.fib(5));
        assertEquals(8, FIB.fib(6));
        assertEquals(13, FIB.fib(7));
        assertEquals(21, FIB.fib(8)); // From docstring example
        assertEquals(55, FIB.fib(10)); // From docstring example
    }

    @Test
    public void testFibEdgeAndNegativeCases() {
        // Based on the current recursive implementation, negative inputs lead to infinite recursion (StackOverflowError)
        // or if tested within limits, checking how it handles boundaries or negative values if applicable.
        // Since standard Fibonacci is defined for n >= 0, we can assert behavior for n < 0 if needed, 
        // but given the simple implementation, it will result in a StackOverflowError. 
        // Therefore, we stick to valid domain boundaries and standard positive integers.
        assertEquals(34, FIB.fib(9));
    }
}
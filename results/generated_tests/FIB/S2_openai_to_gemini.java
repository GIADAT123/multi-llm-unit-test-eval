package humaneval;

import humaneval.correct.FIB;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FIBTest {

    @Test
    void returnsSpecifiedValues() {
        assertEquals(55, FIB.fib(10));
        assertEquals(1, FIB.fib(1));
        assertEquals(21, FIB.fib(8));
    }

    @Test
    void handlesBoundaryValues() {
        assertEquals(0, FIB.fib(0));
        assertEquals(1, FIB.fib(2));
    }

    @Test
    void returnsFibonacciValuesForSmallInputs() {
        int[] expected = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55};

        for (int n = 0; n < expected.length; n++) {
            assertEquals(expected[n], FIB.fib(n), "fib(" + n + ")");
        }
    }

    @Test
    void handlesNegativeInputAccordingToImplementation() {
        assertThrows(StackOverflowError.class, () -> FIB.fib(-1));
    }
}
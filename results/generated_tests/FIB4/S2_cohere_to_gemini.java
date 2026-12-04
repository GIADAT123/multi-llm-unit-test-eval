package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import humaneval.correct.FIB4;
import org.junit.jupiter.api.Test;

public class FIB4Test {

    @Test
    public void testFib4BaseCases() {
        assertEquals(0, FIB4.fib4(0));
        assertEquals(0, FIB4.fib4(1));
        assertEquals(2, FIB4.fib4(2));
        assertEquals(0, FIB4.fib4(3));
    }

    @Test
    public void testFib4PositiveSequence() {
        // fib4(4) = fib4(3) + fib4(2) + fib4(1) + fib4(0) = 0 + 2 + 0 + 0 = 2
        assertEquals(2, FIB4.fib4(4));
        // fib4(5) = fib4(4) + fib4(3) + fib4(2) + fib4(1) = 2 + 0 + 2 + 0 = 4
        assertEquals(4, FIB4.fib4(5));
        // fib4(6) = fib4(5) + fib4(4) + fib4(3) + fib4(2) = 4 + 2 + 0 + 2 = 8
        assertEquals(8, FIB4.fib4(6));
        // fib4(7) = fib4(6) + fib4(5) + fib4(4) + fib4(3) = 8 + 4 + 2 + 0 = 14
        assertEquals(14, FIB4.fib4(7));
        // fib4(8) = fib4(7) + fib4(6) + fib4(5) + fib4(4) = 14 + 8 + 4 + 2 = 28
        assertEquals(28, FIB4.fib4(8));
        // fib4(9) = fib4(8) + fib4(7) + fib4(6) + fib4(5) = 28 + 14 + 8 + 4 = 54
        assertEquals(54, FIB4.fib4(9));
    }

    @Test
    public void testFib4LargerValues() {
        // Checking efficiency and correctness for a larger n
        assertEquals(927, FIB4.fib4(12));
    }
}
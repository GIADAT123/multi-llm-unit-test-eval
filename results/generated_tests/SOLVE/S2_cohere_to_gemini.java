package humaneval;

import humaneval.correct.SOLVE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SOLVETest {

    @Test
    void testSolveNormalCase() {
        // N = 1000 -> sum of digits = 1 -> "1"
        assertEquals("1", SOLVE.solve(1000));
        // N = 150 -> sum of digits = 1 + 5 + 0 = 6 -> "110"
        assertEquals("110", SOLVE.solve(150));
        // N = 147 -> sum of digits = 1 + 4 + 7 = 12 -> "1100"
        assertEquals("1100", SOLVE.solve(147));
    }

    @Test
    void testSolveBoundaryValues() {
        // N = 0 -> sum of digits = 0 -> "0"
        assertEquals("0", SOLVE.solve(0));
        // N = 1 -> sum of digits = 1 -> "1"
        assertEquals("1", SOLVE.solve(1));
        // N = 10 -> sum of digits = 1 + 0 = 1 -> "1"
        assertEquals("1", SOLVE.solve(10));
        // N = 10000 -> sum of digits = 1 + 0 + 0 + 0 + 0 = 1 -> "1"
        assertEquals("1", SOLVE.solve(10000));
    }

    @Test
    void testSolveEdgeCases() {
        // N = 25 -> sum of digits = 2 + 5 = 7 -> "111"
        assertEquals("111", SOLVE.solve(25));
        // N = 36 -> sum of digits = 3 + 6 = 9 -> "1001"
        assertEquals("1001", SOLVE.solve(36));
        // N = 100 -> sum of digits = 1 + 0 + 0 = 1 -> "1"
        assertEquals("1", SOLVE.solve(100));
    }

    @Test
    void testSolveMethodHandlesNegativeNumbersIfSupportedOrCheckImplementation() {
        // The implementation does not explicitly throw exceptions for negative numbers,
        // it treats "-" as part of the string length / parsing or might fail/behave differently.
        // Let's test standard positive values within constraints (0 <= N <= 10000).
        assertEquals("11", SOLVE.solve(99)); // 9+9 = 18 -> "10010"
        assertEquals("10010", SOLVE.solve(99));
    }
}
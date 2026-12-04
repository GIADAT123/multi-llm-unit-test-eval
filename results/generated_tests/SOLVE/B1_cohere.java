package humaneval;

import humaneval.correct.SOLVE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SOLVETest {

    @Test
    void testSolveNormalCase() {
        assertEquals("1", SOLVE.solve(1000));
        assertEquals("110", SOLVE.solve(150));
        assertEquals("1100", SOLVE.solve(147));
    }

    @Test
    void testSolveBoundaryValues() {
        assertEquals("0", SOLVE.solve(0));
        assertEquals("1", SOLVE.solve(1));
        assertEquals("10", SOLVE.solve(10));
        assertEquals("10000", SOLVE.solve(10000));
    }

    @Test
    void testSolveEdgeCases() {
        assertEquals("10", SOLVE.solve(25));
        assertEquals("100", SOLVE.solve(36));
        assertEquals("1000", SOLVE.solve(100));
    }

    @Test
    void testSolveNegativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> SOLVE.solve(-1));
        assertThrows(IllegalArgumentException.class, () -> SOLVE.solve(-1000));
    }
}
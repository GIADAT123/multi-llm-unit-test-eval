package humaneval;

import humaneval.correct.SOLVE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SOLVETest {

    @Test
    void handlesExamples() {
        assertEquals("1", SOLVE.solve(1000));
        assertEquals("110", SOLVE.solve(150));
        assertEquals("1100", SOLVE.solve(147));
    }

    @Test
    void handlesBoundaryValues() {
        assertEquals("0", SOLVE.solve(0));
        assertEquals("1", SOLVE.solve(1));
        assertEquals("1", SOLVE.solve(10_000));
    }

    @Test
    void handlesOtherValidInputs() {
        assertEquals("101", SOLVE.solve(123));   // 1 + 2 + 3 = 6
        assertEquals("1111", SOLVE.solve(9999)); // 9 + 9 + 9 + 9 = 36
        assertEquals("110", SOLVE.solve(102));   // 1 + 0 + 2 = 3
        assertEquals("1010", SOLVE.solve(19));   // 1 + 9 = 10
    }

    @Test
    void handlesNegativeInputOutsideSpecifiedRange() {
        assertEquals("1", SOLVE.solve(-1));
        assertEquals("10", SOLVE.solve(-10));
    }
}
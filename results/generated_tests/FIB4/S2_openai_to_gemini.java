package humaneval;

import humaneval.correct.FIB4;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FIB4Test {

    @Test
    void returnsDefinedBaseValues() {
        assertEquals(0, FIB4.fib4(0));
        assertEquals(0, FIB4.fib4(1));
        assertEquals(2, FIB4.fib4(2));
        assertEquals(0, FIB4.fib4(3));
    }

    @Test
    void returnsSpecifiedExamples() {
        assertEquals(4, FIB4.fib4(5));
        assertEquals(8, FIB4.fib4(6));
        assertEquals(14, FIB4.fib4(7));
    }

    @Test
    void computesFurtherValuesFromTheRecurrence() {
        // fib4(4) = fib4(3) + fib4(2) + fib4(1) + fib4(0) = 0 + 2 + 0 + 0 = 2
        assertEquals(2, FIB4.fib4(4));
        // fib4(5) = fib4(4) + fib4(3) + fib4(2) + fib4(1) = 2 + 0 + 2 + 0 = 4
        // fib4(6) = fib4(5) + fib4(4) + fib4(3) + fib4(2) = 4 + 2 + 0 + 2 = 8
        // fib4(7) = fib4(6) + fib4(5) + fib4(4) + fib4(3) = 8 + 4 + 2 + 0 = 14
        // fib4(8) = fib4(7) + fib4(6) + fib4(5) + fib4(4) = 14 + 8 + 4 + 2 = 28
        assertEquals(28, FIB4.fib4(8));
        // fib4(9) = fib4(8) + fib4(7) + fib4(6) + fib4(5) = 28 + 14 + 8 + 4 = 54
        assertEquals(54, FIB4.fib4(9));
        // fib4(10) = fib4(9) + fib4(8) + fib4(7) + fib4(6) = 54 + 28 + 14 + 8 = 104
        assertEquals(104, FIB4.fib4(10));
    }

    @Test
    void computesValuesIterativelyAcrossMultipleSteps() {
        int previousFour = 0; // fib4(0)
        int previousThree = 0; // fib4(1)
        int previousTwo = 2; // fib4(2)
        int previousOne = 0; // fib4(3)

        for (int n = 4; n <= 20; n++) {
            int current = previousOne + previousTwo + previousThree + previousFour;
            assertEquals(current, FIB4.fib4(n), "Unexpected value for n = " + n);

            previousFour = previousThree;
            previousThree = previousTwo;
            previousTwo = previousOne;
            previousOne = current;
        }
    }

    @Test
    void negativeInputsAreOutsideTheSpecifiedDomain() {
        assertThrows(IndexOutOfBoundsException.class, () -> FIB4.fib4(-1));
    }
}
package humaneval;

import humaneval.correct.LARGEST_DIVISOR;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LARGEST_DIVISORTest {

    @Test
    void returnsLargestProperDivisorForCompositeNumbers() {
        assertEquals(3, LARGEST_DIVISOR.largest_divisor(6));
        assertEquals(4, LARGEST_DIVISOR.largest_divisor(8));
        assertEquals(5, LARGEST_DIVISOR.largest_divisor(10));
        assertEquals(6, LARGEST_DIVISOR.largest_divisor(12));
        assertEquals(7, LARGEST_DIVISOR.largest_divisor(14));
        assertEquals(8, LARGEST_DIVISOR.largest_divisor(16));
    }

    @Test
    void returnsOneForPrimeNumbers() {
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(2));
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(3));
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(17));
    }

    @Test
    void handlesSmallBoundaryValues() {
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(1));
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(2));
        // Added boundary test for n = 3 to kill the ConditionalsBoundaryMutator mutant on `i >= 1` vs `i > 1`
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(3));
    }

    @Test
    void handlesNegativeNumbersAccordingToImplementation() {
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(0));
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(-1));
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(-6));
    }
}
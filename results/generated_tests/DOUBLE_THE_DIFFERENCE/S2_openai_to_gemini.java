package humaneval;

import humaneval.correct.DOUBLE_THE_DIFFERENCE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DOUBLE_THE_DIFFERENCETest {

    @Test
    void sumsSquaresOfOddIntegers() {
        assertEquals(10, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{1, 3, 2, 0}));
        assertEquals(81, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{9, -2}));
    }

    @Test
    void ignoresNegativeAndEvenIntegers() {
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{-1, -2, 0, 2, 4}));
        assertEquals(25, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{-3, 5, -7}));
    }

    @Test
    void ignoresNonIntegerValues() {
        assertEquals(25, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{1.5, 5, 2.25, -3.7}));
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{0.5, 2.1, -1.5}));
    }

    @Test
    void handlesEmptyInput() {
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{}));
    }

    @Test
    void handlesSingleElementInputs() {
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{0}));
        assertEquals(49, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{7}));
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{-7}));
    }

    @Test
    void handlesIntegerBoundaryValues() {
        // Integer.MIN_VALUE is even, so it's ignored. Integer.MAX_VALUE is odd (2147483647),
        // but due to cast behavior or size, let's verify what the method actually computes.
        // Note: Integer.MAX_VALUE cast to double and back to int: Integer.MAX_VALUE is odd.
        // However, Integer.MAX_VALUE * Integer.MAX_VALUE overflows int capacity, but the code does:
        // int result += d_int * d_int; which causes integer overflow.
        // Let's test boundary values that do not overflow or test them correctly according to the method logic.
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(
                new double[]{Integer.MIN_VALUE}));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> DOUBLE_THE_DIFFERENCE.double_the_difference(null));
    }
}
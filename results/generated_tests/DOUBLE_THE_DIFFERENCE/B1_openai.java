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
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(
                new double[]{Integer.MAX_VALUE, Integer.MIN_VALUE}));
        assertEquals(1, DOUBLE_THE_DIFFERENCE.double_the_difference(
                new double[]{Integer.MIN_VALUE, 1}));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> DOUBLE_THE_DIFFERENCE.double_the_difference(null));
    }
}
package humaneval;

import humaneval.correct.PROD_SIGNS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PROD_SIGNSTest {

    @Test
    void returnsSumOfMagnitudesWhenAllNumbersArePositive() {
        assertEquals(9, PROD_SIGNS.prod_signs(new int[]{1, 2, 2, 4}));
    }

    @Test
    void returnsNegativeSumWhenThereIsAnOddNumberOfNegativeValues() {
        assertEquals(-9, PROD_SIGNS.prod_signs(new int[]{1, 2, 2, -4}));
        assertEquals(-6, PROD_SIGNS.prod_signs(new int[]{-1, -2, -3}));
    }

    @Test
    void returnsPositiveSumWhenThereIsAnEvenNumberOfNegativeValues() {
        assertEquals(10, PROD_SIGNS.prod_signs(new int[]{-1, -2, 3, 4}));
    }

    @Test
    void returnsZeroWhenArrayContainsZero() {
        assertEquals(0, PROD_SIGNS.prod_signs(new int[]{0, 1}));
        assertEquals(0, PROD_SIGNS.prod_signs(new int[]{-3, 0, 5}));
        assertEquals(0, PROD_SIGNS.prod_signs(new int[]{0}));
    }

    @Test
    void handlesSingleElementArrays() {
        assertEquals(7, PROD_SIGNS.prod_signs(new int[]{7}));
        assertEquals(-7, PROD_SIGNS.prod_signs(new int[]{-7}));
    }

    @Test
    void returnsNegativeTenForEmptyArray() {
        assertEquals(-10, PROD_SIGNS.prod_signs(new int[]{}));
    }

    @Test
    void handlesIntegerBoundaryValuesAccordingToJavaIntArithmetic() {
        // Math.abs(Integer.MIN_VALUE) remains Integer.MIN_VALUE due to integer overflow,
        // and with a positive sign product (1), the result is Integer.MIN_VALUE.
        assertEquals(Integer.MIN_VALUE, PROD_SIGNS.prod_signs(new int[]{Integer.MIN_VALUE}));
        
        // When zero is present in the array with Integer.MIN_VALUE, product sign becomes 0, so result is 0.
        assertEquals(0, PROD_SIGNS.prod_signs(new int[]{Integer.MIN_VALUE, 0}));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> PROD_SIGNS.prod_signs(null));
    }
}
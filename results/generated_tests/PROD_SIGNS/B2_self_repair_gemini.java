package humaneval;

import humaneval.correct.PROD_SIGNS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PROD_SIGNSTest {

    @Test
    public void testExample1() {
        // [1, 2, 2, -4] -> sum of magnitudes = 1 + 2 + 2 + 4 = 9
        // product of signs = 1 * 1 * 1 * (-1) = -1
        // result = -1 * 9 = -9
        int[] arr = {1, 2, 2, -4};
        assertEquals(-9, PROD_SIGNS.prod_signs(arr));
    }

    @Test
    public void testExample2() {
        // [0, 1] -> sum of magnitudes = 0 + 1 = 1
        // product of signs contains 0, so product = 0
        // result = 0 * 1 = 0
        int[] arr = {0, 1};
        assertEquals(0, PROD_SIGNS.prod_signs(arr));
    }

    @Test
    public void testExample3EmptyArray() {
        // Note: return -10 for empty arr.
        int[] arr = {};
        assertEquals(-10, PROD_SIGNS.prod_signs(arr));
    }

    @Test
    public void testAllPositiveNumbers() {
        // [1, 3, 5] -> sum of magnitudes = 9, prod of signs = 1 -> 9
        int[] arr = {1, 3, 5};
        assertEquals(9, PROD_SIGNS.prod_signs(arr));
    }

    @Test
    public void testAllNegativeNumbersEvenCount() {
        // [-2, -3] -> sum of magnitudes = 5, prod of signs = (-1) * (-1) = 1 -> 5
        int[] arr = {-2, -3};
        assertEquals(5, PROD_SIGNS.prod_signs(arr));
    }

    @Test
    public void testAllNegativeNumbersOddCount() {
        // [-1, -2, -3] -> sum of magnitudes = 6, prod of signs = -1 -> -6
        int[] arr = {-1, -2, -3};
        assertEquals(-6, PROD_SIGNS.prod_signs(arr));
    }

    @Test
    public void testArrayWithSingleZero() {
        // [0] -> sum = 0, prod = 0 -> 0
        int[] arr = {0};
        assertEquals(0, PROD_SIGNS.prod_signs(arr));
    }

    @Test
    public void testArrayWithSinglePositive() {
        // [5] -> sum = 5, prod = 1 -> 5
        int[] arr = {5};
        assertEquals(5, PROD_SIGNS.prod_signs(arr));
    }

    @Test
    public void testArrayWithSingleNegative() {
        // [-5] -> sum = 5, prod = -1 -> -5
        int[] arr = {-5};
        assertEquals(-5, PROD_SIGNS.prod_signs(arr));
    }

    @Test
    public void testZeroWithOtherNegativeNumbers() {
        // Tests the boundary/interaction where 0 is present alongside negatives to kill conditionals boundary mutants
        // [-2, 0, -3] -> sum of magnitudes = 2 + 0 + 3 = 5, product of signs = 0 (due to 0) -> 0 * 5 = 0
        int[] arr = {-2, 0, -3};
        assertEquals(0, PROD_SIGNS.prod_signs(arr));
    }
}
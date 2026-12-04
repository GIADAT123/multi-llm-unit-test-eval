package humaneval;

import humaneval.correct.TRIPLES_SUM_TO_ZERO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRIPLES_SUM_TO_ZEROTest {

    @Test
    public void testDocStringExample1() {
        int[] numbers = {1, 3, 5, 0};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testDocStringExample2() {
        int[] numbers = {1, 3, -2, 1};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testDocStringExample3() {
        int[] numbers = {1, 2, 3, 7};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testDocStringExample4() {
        int[] numbers = {2, 4, -5, 3, 9, 7};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testDocStringExample5() {
        int[] numbers = {1};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testEmptyArray() {
        int[] numbers = {};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testTwoElementsArray() {
        int[] numbers = {0, 0};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testExactThreeElementsSumToZero() {
        int[] numbers = {-1, 0, 1};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testExactThreeElementsDoNotSumToZero() {
        int[] numbers = {1, 2, 3};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testMultipleZeros() {
        int[] numbers = {0, 0, 0, 1};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testAllNegativeNumbers() {
        int[] numbers = {-1, -2, -3, -4};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testZeroSumAtTheVeryEnd() {
        // Ensures that combinations involving the very last element of arrays of various lengths are fully checked (kills loop boundary mutants)
        int[] numbers = {1, 2, 3, 4, -5};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }

    @Test
    public void testZeroSumAtTheVeryBeginning() {
        int[] numbers = {-5, 1, 4, 2, 3};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }
}
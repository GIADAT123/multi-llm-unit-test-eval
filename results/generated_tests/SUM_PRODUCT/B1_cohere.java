package humaneval;

import humaneval.correct.SUM_PRODUCT;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class SUM_PRODUCTTest {

    @Test
    public void testSumProduct() {
        // Normal case with positive numbers
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        Integer[] expected = {15, 120};
        assertArrayEquals(expected, SUM_PRODUCT.sum_product(numbers));
    }

    @Test
    public void testEmptyList() {
        // Edge case: empty list
        List<Integer> emptyList = Arrays.asList();
        Integer[] expectedEmpty = {0, 1};
        assertArrayEquals(expectedEmpty, SUM_PRODUCT.sum_product(emptyList));
    }

    @Test
    public void testNullInput() {
        // Edge case: null input
        List<Integer> nullList = null;
        Integer[] expectedNull = {0, 1};
        assertArrayEquals(expectedNull, SUM_PRODUCT.sum_product(nullList));
    }

    @Test
    public void testSingleElementList() {
        // Boundary value: single element list
        List<Integer> singleElement = Arrays.asList(10);
        Integer[] expectedSingle = {10, 10};
        assertArrayEquals(expectedSingle, SUM_PRODUCT.sum_product(singleElement));
    }

    @Test
    public void testNegativeNumbers() {
        // Negative numbers
        List<Integer> negativeNumbers = Arrays.asList(-2, -3, -4);
        Integer[] expectedNegative = {-9, -24};
        assertArrayEquals(expectedNegative, SUM_PRODUCT.sum_product(negativeNumbers));
    }
}
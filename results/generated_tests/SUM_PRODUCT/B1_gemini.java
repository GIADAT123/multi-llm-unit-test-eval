package humaneval;

import humaneval.correct.SUM_PRODUCT;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SUM_PRODUCTTest {

    @Test
    public void testEmptyList() {
        List<Integer> numbers = Collections.emptyList();
        Integer[] expected = new Integer[]{0, 1};
        Integer[] actual = SUM_PRODUCT.sum_product(numbers);
        assertArrayEquals(expected, actual, "Empty list should result in sum=0 and product=1");
    }

    @Test
    public void testSingleElementPositive() {
        List<Integer> numbers = List.of(5);
        Integer[] expected = new Integer[]{5, 5};
        Integer[] actual = SUM_PRODUCT.sum_product(numbers);
        assertArrayEquals(expected, actual, "Single positive element should have sum=5 and product=5");
    }

    @Test
    public void testMultiplePositiveElements() {
        List<Integer> numbers = List.of(1, 2, 3, 4);
        Integer[] expected = new Integer[]{10, 24};
        Integer[] actual = SUM_PRODUCT.sum_product(numbers);
        assertArrayEquals(expected, actual, "Sum should be 10 and product should be 24");
    }

    @Test
    public void testListContainingZero() {
        List<Integer> numbers = List.of(1, 2, 0, 4);
        Integer[] expected = new Integer[]{7, 0};
        Integer[] actual = SUM_PRODUCT.sum_product(numbers);
        assertArrayEquals(expected, actual, "Sum should include 0 (7) and product should become 0");
    }

    @Test
    public void testNegativeNumbers() {
        List<Integer> numbers = List.of(-1, -2, 3);
        Integer[] expected = new Integer[]{0, 6};
        Integer[] actual = SUM_PRODUCT.sum_product(numbers);
        assertArrayEquals(expected, actual, "Sum should be 0 (-1 + -2 + 3) and product should be 6 (-1 * -2 * 3)");
    }

    @Test
    public void testAllZeros() {
        List<Integer> numbers = List.of(0, 0, 0);
        Integer[] expected = new Integer[]{0, 0};
        Integer[] actual = SUM_PRODUCT.sum_product(numbers);
        assertArrayEquals(expected, actual, "Sum should be 0 and product should be 0 for all zeros");
    }
}
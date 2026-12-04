package humaneval;

import humaneval.correct.SUM_PRODUCT;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SUM_PRODUCTTest {

    @Test
    void returnsSumAndProductForTypicalNumbers() {
        Integer[] result = SUM_PRODUCT.sum_product(Arrays.asList(1, 2, 3, 4));

        assertArrayEquals(new Integer[]{10, 24}, result);
    }

    @Test
    void handlesSingleNumber() {
        Integer[] result = SUM_PRODUCT.sum_product(Collections.singletonList(7));

        assertArrayEquals(new Integer[]{7, 7}, result);
    }

    @Test
    void handlesEmptyList() {
        Integer[] result = SUM_PRODUCT.sum_product(Collections.emptyList());

        assertArrayEquals(new Integer[]{0, 1}, result);
    }

    @Test
    void handlesNegativeNumbers() {
        Integer[] result = SUM_PRODUCT.sum_product(Arrays.asList(-2, 3, -4));

        assertArrayEquals(new Integer[]{-3, 24}, result);
    }

    @Test
    void handlesZero() {
        Integer[] result = SUM_PRODUCT.sum_product(Arrays.asList(5, 0, -2));

        assertArrayEquals(new Integer[]{3, 0}, result);
    }

    @Test
    void handlesBoundaryIntegerValuesWithoutOverflow() {
        // Use values whose sum and product remain within the Integer range.
        List<Integer> numbers = Arrays.asList(Integer.MAX_VALUE, 0);

        Integer[] result = SUM_PRODUCT.sum_product(numbers);

        assertArrayEquals(new Integer[]{Integer.MAX_VALUE, 0}, result);
    }

    @Test
    void returnsExpectedResultsForRepeatedValues() {
        Integer[] result = SUM_PRODUCT.sum_product(Arrays.asList(2, 2, 2));

        assertArrayEquals(new Integer[]{6, 8}, result);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SUM_PRODUCT.sum_product(null));
    }
}
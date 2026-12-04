package humaneval;

import humaneval.correct.SUM_PRODUCT;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class SUM_PRODUCTTest {
    @Test
        public void test_gemini_0() {
            List<Integer> numbers = Collections.emptyList();
            Integer[] expected = new Integer[]{0, 1};
            Integer[] actual = SUM_PRODUCT.sum_product(numbers);
            assertArrayEquals(expected, actual, "Empty list should result in sum=0 and product=1");
        }

    @Test
        public void test_gemini_1() {
            List<Integer> numbers = List.of(5);
            Integer[] expected = new Integer[]{5, 5};
            Integer[] actual = SUM_PRODUCT.sum_product(numbers);
            assertArrayEquals(expected, actual, "Single positive element should have sum=5 and product=5");
        }

    @Test
        public void test_gemini_2() {
            List<Integer> numbers = List.of(1, 2, 3, 4);
            Integer[] expected = new Integer[]{10, 24};
            Integer[] actual = SUM_PRODUCT.sum_product(numbers);
            assertArrayEquals(expected, actual, "Sum should be 10 and product should be 24");
        }

    @Test
        public void test_gemini_3() {
            List<Integer> numbers = List.of(1, 2, 0, 4);
            Integer[] expected = new Integer[]{7, 0};
            Integer[] actual = SUM_PRODUCT.sum_product(numbers);
            assertArrayEquals(expected, actual, "Sum should include 0 (7) and product should become 0");
        }

    @Test
        public void test_gemini_4() {
            List<Integer> numbers = List.of(-1, -2, 3);
            Integer[] expected = new Integer[]{0, 6};
            Integer[] actual = SUM_PRODUCT.sum_product(numbers);
            assertArrayEquals(expected, actual, "Sum should be 0 (-1 + -2 + 3) and product should be 6 (-1 * -2 * 3)");
        }

    @Test
        public void test_gemini_5() {
            List<Integer> numbers = List.of(0, 0, 0);
            Integer[] expected = new Integer[]{0, 0};
            Integer[] actual = SUM_PRODUCT.sum_product(numbers);
            assertArrayEquals(expected, actual, "Sum should be 0 and product should be 0 for all zeros");
        }

    @Test
        void test_openai_0() {
            Integer[] result = SUM_PRODUCT.sum_product(Arrays.asList(1, 2, 3, 4));
    
            assertArrayEquals(new Integer[]{10, 24}, result);
        }

    @Test
        void test_openai_1() {
            Integer[] result = SUM_PRODUCT.sum_product(Collections.singletonList(7));
    
            assertArrayEquals(new Integer[]{7, 7}, result);
        }

    @Test
        void test_openai_2() {
            Integer[] result = SUM_PRODUCT.sum_product(Collections.emptyList());
    
            assertArrayEquals(new Integer[]{0, 1}, result);
        }

    @Test
        void test_openai_3() {
            Integer[] result = SUM_PRODUCT.sum_product(Arrays.asList(-2, 3, -4));
    
            assertArrayEquals(new Integer[]{-3, 24}, result);
        }

    @Test
        void test_openai_4() {
            Integer[] result = SUM_PRODUCT.sum_product(Arrays.asList(5, 0, -2));
    
            assertArrayEquals(new Integer[]{3, 0}, result);
        }

    @Test
        void test_openai_5() {
            // Use values whose sum and product remain within the Integer range.
            List<Integer> numbers = Arrays.asList(Integer.MAX_VALUE, 0);
    
            Integer[] result = SUM_PRODUCT.sum_product(numbers);
    
            assertArrayEquals(new Integer[]{Integer.MAX_VALUE, 0}, result);
        }

    @Test
        void test_openai_6() {
            Integer[] result = SUM_PRODUCT.sum_product(Arrays.asList(2, 2, 2));
    
            assertArrayEquals(new Integer[]{6, 8}, result);
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> SUM_PRODUCT.sum_product(null));
        }

    @Test
        public void test_cohere_0() {
            // Normal case with positive numbers
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
            Integer[] expected = {15, 120};
            assertArrayEquals(expected, SUM_PRODUCT.sum_product(numbers));
        }

    @Test
        public void test_cohere_1() {
            // Edge case: empty list
            List<Integer> emptyList = Arrays.asList();
            Integer[] expectedEmpty = {0, 1};
            assertArrayEquals(expectedEmpty, SUM_PRODUCT.sum_product(emptyList));
        }

    @Test
        public void test_cohere_3() {
            // Boundary value: single element list
            List<Integer> singleElement = Arrays.asList(10);
            Integer[] expectedSingle = {10, 10};
            assertArrayEquals(expectedSingle, SUM_PRODUCT.sum_product(singleElement));
        }

    @Test
        public void test_cohere_4() {
            // Negative numbers
            List<Integer> negativeNumbers = Arrays.asList(-2, -3, -4);
            Integer[] expectedNegative = {-9, -24};
            assertArrayEquals(expectedNegative, SUM_PRODUCT.sum_product(negativeNumbers));
        }
}

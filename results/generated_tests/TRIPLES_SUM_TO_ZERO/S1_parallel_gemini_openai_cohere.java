package humaneval;

import humaneval.correct.TRIPLES_SUM_TO_ZERO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRIPLES_SUM_TO_ZEROTest {
    @Test
        public void test_gemini_0() {
            int[] numbers = {1, 3, 5, 0};
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_1() {
            int[] numbers = {1, 3, -2, 1};
            assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_2() {
            int[] numbers = {1, 2, 3, 7};
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_3() {
            int[] numbers = {2, 4, -5, 3, 9, 7};
            assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_4() {
            int[] numbers = {1};
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_5() {
            int[] numbers = {};
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_6() {
            int[] numbers = {0, 0};
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_7() {
            int[] numbers = {-1, 0, 1};
            assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_8() {
            int[] numbers = {1, 2, 3};
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_9() {
            int[] numbers = {0, 0, 0, 1};
            assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        public void test_gemini_10() {
            int[] numbers = {-1, -2, -3, -4};
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
        }

    @Test
        void test_openai_0() {
            assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, 3, -2, 1}));
            assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{2, 4, -5, 3, 9, 7}));
            assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{-1, 0, 1}));
            assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{-5, -2, 7}));
        }

    @Test
        void test_openai_1() {
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, 3, 5, 0}));
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, 2, 3, 7}));
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1}));
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, 2}));
        }

    @Test
        void test_openai_2() {
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{}));
            assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{0, 0, 0}));
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{0, 0, 1}));
            assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, -1}));
        }

    @Test
        void test_openai_4() {
            assertThrows(NullPointerException.class,
                    () -> TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(null));
        }
}

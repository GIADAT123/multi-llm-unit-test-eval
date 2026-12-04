package humaneval;

import humaneval.correct.PAIRS_SUM_TO_ZERO;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PAIRS_SUM_TO_ZEROTest {
    @Test
        public void test_gemini_0() {
            List<Integer> list = Arrays.asList(1, 3, 5, 0, -1);
            assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
        }

    @Test
        public void test_gemini_1() {
            List<Integer> list = Arrays.asList(1, 3, 5, 2);
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
        }

    @Test
        public void test_gemini_2() {
            List<Integer> list = Arrays.asList(0, 0);
            assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
        }

    @Test
        public void test_gemini_3() {
            List<Integer> list = Collections.singletonList(0);
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
        }

    @Test
        public void test_gemini_4() {
            List<Integer> list = Arrays.asList(-2, 4, 2, 5);
            assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
        }

    @Test
        public void test_gemini_5() {
            List<Integer> list = Arrays.asList(-3, -2, -1);
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
        }

    @Test
        public void test_gemini_6() {
            List<Integer> list = Collections.emptyList();
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
        }

    @Test
        public void test_gemini_7() {
            // A single element '0' at index 0 cannot form a pair with itself (distinct elements required)
            List<Integer> list = Collections.singletonList(0);
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
        }

    @Test
        void test_openai_0() {
            assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(3, -3)));
            assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(-8, 5, 8)));
        }

    @Test
        void test_openai_1() {
            assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(0, 0)));
        }

    @Test
        void test_openai_2() {
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Collections.singletonList(0)));
        }

    @Test
        void test_openai_3() {
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(1, 2, 3)));
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(-1, -2, -3)));
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(-2, 1, 4)));
        }

    @Test
        void test_openai_4() {
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Collections.emptyList()));
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Collections.singletonList(7)));
        }

    @Test
        void test_openai_5() {
            assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(4, 4, -4)));
            assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(6, 1, -1, 9)));
        }

    @Test
        void test_openai_6() {
            assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(
                    Arrays.asList(Integer.MAX_VALUE, -Integer.MAX_VALUE)));
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(
                    Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE)));
            assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(
                    Arrays.asList(Integer.MIN_VALUE, 0)));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class,
                    () -> PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(null));
        }
}

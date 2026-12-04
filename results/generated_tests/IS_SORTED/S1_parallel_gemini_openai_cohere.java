package humaneval;

import humaneval.correct.IS_SORTED;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_SORTEDTest {
    @Test
        public void test_gemini_0() {
            assertTrue(IS_SORTED.is_sorted(new int[]{5}));
        }

    @Test
        public void test_gemini_1() {
            assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5}));
            assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5, 6}));
            assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5, 6, 7}));
        }

    @Test
        public void test_gemini_2() {
            assertFalse(IS_SORTED.is_sorted(new int[]{1, 3, 2, 4, 5}));
            assertFalse(IS_SORTED.is_sorted(new int[]{1, 3, 2, 4, 5, 6, 7}));
            assertFalse(IS_SORTED.is_sorted(new int[]{5, 4, 3, 2, 1}));
        }

    @Test
        public void test_gemini_3() {
            // Up to 2 duplicates are allowed if sorted
            assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 2, 3, 3, 4}));
            assertTrue(IS_SORTED.is_sorted(new int[]{1, 1, 2, 2, 3, 3}));
        }

    @Test
        public void test_gemini_4() {
            // More than 1 duplicate (i.e., frequency > 2) should return false
            assertFalse(IS_SORTED.is_sorted(new int[]{1, 2, 2, 2, 3, 4}));
            assertFalse(IS_SORTED.is_sorted(new int[]{3, 3, 3, 3}));
        }

    @Test
        public void test_gemini_5() {
            // An empty array has no elements out of order and no excessive duplicates
            assertTrue(IS_SORTED.is_sorted(new int[]{}));
        }

    @Test
        public void test_gemini_6() {
            // Even with valid duplicate counts, if not sorted, should return false
            assertFalse(IS_SORTED.is_sorted(new int[]{2, 2, 1, 3}));
        }

    @Test
        void test_openai_0() {
            assertTrue(IS_SORTED.is_sorted(new int[]{5}));
            assertTrue(IS_SORTED.is_sorted(new int[]{}));
        }

    @Test
        void test_openai_1() {
            assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5}));
            assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5, 6, 7}));
        }

    @Test
        void test_openai_2() {
            assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 2, 3, 3, 4}));
            assertTrue(IS_SORTED.is_sorted(new int[]{7, 7}));
        }

    @Test
        void test_openai_3() {
            assertFalse(IS_SORTED.is_sorted(new int[]{1, 2, 2, 2, 3, 4}));
            assertFalse(IS_SORTED.is_sorted(new int[]{5, 5, 5}));
        }

    @Test
        void test_openai_4() {
            assertFalse(IS_SORTED.is_sorted(new int[]{1, 3, 2, 4, 5}));
            assertFalse(IS_SORTED.is_sorted(new int[]{1, 3, 2, 4, 5, 6, 7}));
            assertFalse(IS_SORTED.is_sorted(new int[]{3, 2, 1}));
        }

    @Test
        void test_openai_5() {
            assertTrue(IS_SORTED.is_sorted(new int[]{1, 1, 2}));
            assertTrue(IS_SORTED.is_sorted(new int[]{2, 2}));
        }

    @Test
        void test_openai_6() {
            assertTrue(IS_SORTED.is_sorted(new int[]{0, Integer.MAX_VALUE}));
            assertTrue(IS_SORTED.is_sorted(new int[]{Integer.MIN_VALUE, 0}));
        }

    @Test
        void test_openai_7() {
            assertTrue(IS_SORTED.is_sorted(new int[]{-3, -2, -1, 0}));
            assertFalse(IS_SORTED.is_sorted(new int[]{-1, -3, 0}));
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class, () -> IS_SORTED.is_sorted(null));
        }

    @Test
        public void test_cohere_0() {
            int[] sortedList = {1, 2, 3, 4, 5};
            assertTrue(IS_SORTED.is_sorted(sortedList));
        }

    @Test
        public void test_cohere_2() {
            int[] descendingList = {5, 4, 3, 2, 1};
            assertFalse(IS_SORTED.is_sorted(descendingList));
        }

    @Test
        public void test_cohere_3() {
            int[] unsortedList = {1, 3, 2, 4, 5};
            assertFalse(IS_SORTED.is_sorted(unsortedList));
        }

    @Test
        public void test_cohere_4() {
            int[] boundaryValues = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
            assertTrue(IS_SORTED.is_sorted(boundaryValues));
        }

    @Test
        public void test_cohere_5() {
            int[] emptyList = {};
            assertTrue(IS_SORTED.is_sorted(emptyList));
        }
}

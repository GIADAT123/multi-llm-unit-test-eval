package humaneval;

import humaneval.correct.MONOTONIC;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MONOTONICTest {
    @Test
        public void test_gemini_0() {
            int[] input = {1, 2, 4, 20};
            assertTrue(MONOTONIC.monotonic(input));
        }

    @Test
        public void test_gemini_1() {
            int[] input = {4, 1, 0, -10};
            assertTrue(MONOTONIC.monotonic(input));
        }

    @Test
        public void test_gemini_2() {
            int[] input = {1, 20, 4, 10};
            assertFalse(MONOTONIC.monotonic(input));
        }

    @Test
        public void test_gemini_3() {
            int[] input = {5, 5, 5, 5};
            assertTrue(MONOTONIC.monotonic(input));
        }

    @Test
        public void test_gemini_4() {
            int[] input = {42};
            assertTrue(MONOTONIC.monotonic(input));
        }

    @Test
        public void test_gemini_5() {
            int[] input = {};
            assertTrue(MONOTONIC.monotonic(input));
        }

    @Test
        public void test_gemini_6() {
            int[] input = {1, 2};
            assertTrue(MONOTONIC.monotonic(input));
        }

    @Test
        public void test_gemini_7() {
            int[] input = {2, 1};
            assertTrue(MONOTONIC.monotonic(input));
        }

    @Test
        public void test_gemini_8() {
            int[] input = {-10, -5, -2, 0};
            assertTrue(MONOTONIC.monotonic(input));
        }

    @Test
        public void test_gemini_9() {
            int[] input = {1, 2, 3, 2, 5};
            assertFalse(MONOTONIC.monotonic(input));
        }

    @Test
        void test_openai_0() {
            assertTrue(MONOTONIC.monotonic(new int[]{1, 2, 4, 20}));
            assertTrue(MONOTONIC.monotonic(new int[]{-10, -3, 0, 7}));
        }

    @Test
        void test_openai_1() {
            assertTrue(MONOTONIC.monotonic(new int[]{4, 1, 0, -10}));
            assertTrue(MONOTONIC.monotonic(new int[]{20, 4, 2, 1}));
        }

    @Test
        void test_openai_2() {
            assertTrue(MONOTONIC.monotonic(new int[]{1, 1, 2, 2}));
            assertTrue(MONOTONIC.monotonic(new int[]{5, 5, 3, 3}));
            assertTrue(MONOTONIC.monotonic(new int[]{2, 2, 2}));
        }

    @Test
        void test_openai_3() {
            assertFalse(MONOTONIC.monotonic(new int[]{1, 20, 4, 10}));
            assertFalse(MONOTONIC.monotonic(new int[]{1, 3, 2}));
            assertFalse(MONOTONIC.monotonic(new int[]{3, 1, 2}));
        }

    @Test
        void test_openai_4() {
            assertTrue(MONOTONIC.monotonic(new int[]{}));
            assertTrue(MONOTONIC.monotonic(new int[]{42}));
            assertTrue(MONOTONIC.monotonic(new int[]{0}));
        }

    @Test
        void test_openai_5() {
            assertTrue(MONOTONIC.monotonic(new int[]{
                    Integer.MIN_VALUE, 0, Integer.MAX_VALUE
            }));
            assertTrue(MONOTONIC.monotonic(new int[]{
                    Integer.MAX_VALUE, 0, Integer.MIN_VALUE
            }));
            assertFalse(MONOTONIC.monotonic(new int[]{
                    Integer.MIN_VALUE, Integer.MAX_VALUE, 0
            }));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> MONOTONIC.monotonic(null));
        }
}

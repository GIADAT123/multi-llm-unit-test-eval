package humaneval;

import humaneval.correct.COMMON;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class COMMONTest {
    @Test
        public void test_gemini_0() {
            int[] l1 = {1, 4, 3, 34, 653, 2, 5};
            int[] l2 = {5, 7, 1, 5, 9, 653, 121};
            int[] expected = {1, 5, 653};
            assertArrayEquals(expected, COMMON.common(l1, l2));
        }

    @Test
        public void test_gemini_1() {
            int[] l1 = {5, 3, 2, 8};
            int[] l2 = {3, 2};
            int[] expected = {2, 3};
            assertArrayEquals(expected, COMMON.common(l1, l2));
        }

    @Test
        public void test_gemini_2() {
            int[] l1 = {1, 2, 3};
            int[] l2 = {4, 5, 6};
            int[] expected = {};
            assertArrayEquals(expected, COMMON.common(l1, l2));
        }

    @Test
        public void test_gemini_3() {
            int[] l1 = {2, 2, 3, 3, 5, 5};
            int[] l2 = {2, 3, 3, 5, 5, 5};
            int[] expected = {2, 3, 5};
            assertArrayEquals(expected, COMMON.common(l1, l2));
        }

    @Test
        public void test_gemini_4() {
            int[] l1 = {-1, -5, 3, 0};
            int[] l2 = {-5, 0, 7, 3};
            int[] expected = {-5, 0, 3};
            assertArrayEquals(expected, COMMON.common(l1, l2));
        }

    @Test
        public void test_gemini_5() {
            int[] l1 = {};
            int[] l2 = {1, 2, 3};
            int[] expected = {};
            assertArrayEquals(expected, COMMON.common(l1, l2));
        }

    @Test
        public void test_gemini_6() {
            int[] l1 = {};
            int[] l2 = {};
            int[] expected = {};
            assertArrayEquals(expected, COMMON.common(l1, l2));
        }

    @Test
        public void test_gemini_7() {
            int[] l1 = {4, 1, 3};
            int[] l2 = {4, 1, 3};
            int[] expected = {1, 3, 4};
            assertArrayEquals(expected, COMMON.common(l1, l2));
        }

    @Test
        void test_openai_0() {
            assertArrayEquals(
                    new int[]{1, 5, 653},
                    COMMON.common(
                            new int[]{1, 4, 3, 34, 653, 2, 5},
                            new int[]{5, 7, 1, 5, 9, 653, 121}
                    )
            );
        }

    @Test
        void test_openai_1() {
            assertArrayEquals(
                    new int[]{2, 3},
                    COMMON.common(new int[]{5, 3, 2, 8}, new int[]{3, 2})
            );
        }

    @Test
        void test_openai_2() {
            assertArrayEquals(
                    new int[0],
                    COMMON.common(new int[]{1, 2, 3}, new int[]{4, 5, 6})
            );
        }

    @Test
        void test_openai_3() {
            assertArrayEquals(new int[0], COMMON.common(new int[0], new int[]{1, 2}));
            assertArrayEquals(new int[0], COMMON.common(new int[]{1, 2}, new int[0]));
            assertArrayEquals(new int[0], COMMON.common(new int[0], new int[0]));
        }

    @Test
        void test_openai_4() {
            assertArrayEquals(
                    new int[]{2, 5},
                    COMMON.common(new int[]{5, 2, 5, 2, 5}, new int[]{2, 5, 2, 5})
            );
        }

    @Test
        void test_openai_5() {
            assertArrayEquals(
                    new int[]{Integer.MIN_VALUE, -3, 0, Integer.MAX_VALUE},
                    COMMON.common(
                            new int[]{Integer.MAX_VALUE, -3, 0, Integer.MIN_VALUE, -8},
                            new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE, -3, 9}
                    )
            );
        }

    @Test
        void test_openai_6() {
            assertArrayEquals(new int[]{7}, COMMON.common(new int[]{7}, new int[]{7}));
            assertArrayEquals(new int[0], COMMON.common(new int[]{7}, new int[]{8}));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> COMMON.common(null, new int[]{1}));
            assertThrows(NullPointerException.class, () -> COMMON.common(new int[]{1}, null));
            assertThrows(NullPointerException.class, () -> COMMON.common(null, null));
        }

    @Test
        public void test_cohere_0() {
            int[] l1 = {1, 4, 3, 34, 653, 2, 5};
            int[] l2 = {5, 7, 1, 5, 9, 653, 121};
            int[] expected = {1, 5, 653};
            int[] actual = COMMON.common(l1, l2);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_1() {
            int[] l1 = {5, 3, 2, 8};
            int[] l2 = {3, 2};
            int[] expected = {2, 3};
            int[] actual = COMMON.common(l1, l2);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_2() {
            int[] l1 = {};
            int[] l2 = {};
            int[] expected = {};
            int[] actual = COMMON.common(l1, l2);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_4() {
            int[] l1 = {-5, -3, -2, -8};
            int[] l2 = {-3, -2};
            int[] expected = {-3, -2};
            int[] actual = COMMON.common(l1, l2);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_5() {
            int[] l1 = {Integer.MIN_VALUE, Integer.MAX_VALUE};
            int[] l2 = {Integer.MIN_VALUE, Integer.MAX_VALUE};
            int[] expected = {Integer.MIN_VALUE, Integer.MAX_VALUE};
            int[] actual = COMMON.common(l1, l2);
            assertArrayEquals(expected, actual);
        }
}

package humaneval;

import humaneval.correct.SUM_SQUARES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SUM_SQUARESTest {
    @Test
        public void test_gemini_0() {
            int[] lst = {};
            assertEquals(0, SUM_SQUARES.sum_squares(lst));
        }

    @Test
        public void test_gemini_1() {
            // lst = [1, 2, 3]
            // i = 0: index 0 (multiple of 3) -> 1^2 = 1
            // i = 1: index 1 (not multiple of 3 or 4) -> 2
            // i = 2: index 2 (not multiple of 3 or 4) -> 3
            // Total = 1 + 2 + 3 = 6
            int[] lst = {1, 2, 3};
            assertEquals(6, SUM_SQUARES.sum_squares(lst));
        }

    @Test
        public void test_gemini_2() {
            // lst = [-1, -5, 2, -1, -5]
            // i = 0: index 0 (multiple of 3) -> (-1)^2 = 1
            // i = 1: index 1 (none) -> -5
            // i = 2: index 2 (none) -> 2
            // i = 3: index 3 (multiple of 3) -> (-1)^2 = 1
            // i = 4: index 4 (multiple of 4 and NOT 3) -> (-5)^3 = -125
            // Total = 1 + (-5) + 2 + 1 + (-125) = -126
            int[] lst = {-1, -5, 2, -1, -5};
            assertEquals(-126, SUM_SQUARES.sum_squares(lst));
        }

    @Test
        public void test_gemini_3() {
            // Index 4 is a multiple of 4 and not 3.
            // lst = [0, 0, 0, 0, 2]
            // i = 0 (multiple of 3) -> 0^2 = 0
            // i = 1 -> 0
            // i = 2 -> 0
            // i = 3 (multiple of 3) -> 0^2 = 0
            // i = 4 (multiple of 4, not 3) -> 2^3 = 8
            // Total = 8
            int[] lst = {0, 0, 0, 0, 2};
            assertEquals(8, SUM_SQUARES.sum_squares(lst));
        }

    @Test
        public void test_gemini_4() {
            // Indices 1, 2, 5 are neither multiples of 3 nor 4.
            // lst = [0, 5, 3, 0, 0, 7]
            // i = 0: 0^2 = 0
            // i = 1: 5
            // i = 2: 3
            // i = 3: 0^2 = 0
            // i = 4: 0^3 = 0
            // i = 5: 7
            // Total = 0 + 5 + 3 + 0 + 0 + 7 = 15
            int[] lst = {0, 5, 3, 0, 0, 7};
            assertEquals(15, SUM_SQUARES.sum_squares(lst));
        }

    @Test
        void test_openai_0() {
            assertEquals(6, SUM_SQUARES.sum_squares(new int[]{1, 2, 3}));
        }

    @Test
        void test_openai_1() {
            assertEquals(0, SUM_SQUARES.sum_squares(new int[]{}));
        }

    @Test
        void test_openai_2() {
            // Index 0 is a multiple of both, so it is squared; index 4 is cubed;
            // index 8 is cubed; index 12 is squared.
            int[] values = {2, 1, 1, 1, 3, 1, 1, 1, -2, 1, 1, 1, -3};
            assertEquals(4 + 1 + 1 + 1 + 27 + 1 + 1 + 1 - 8 + 1 + 1 + 1 + 9,
                    SUM_SQUARES.sum_squares(values));
        }

    @Test
        void test_openai_3() {
            assertEquals(-126, SUM_SQUARES.sum_squares(new int[]{-1, -5, 2, -1, -5}));
        }

    @Test
        void test_openai_4() {
            assertEquals(25, SUM_SQUARES.sum_squares(new int[]{-5}));
        }

    @Test
        void test_openai_5() {
            assertEquals(7, SUM_SQUARES.sum_squares(new int[]{0, 7, 0, 0, 0}));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> SUM_SQUARES.sum_squares(null));
        }
}

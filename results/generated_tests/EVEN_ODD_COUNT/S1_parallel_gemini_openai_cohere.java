package humaneval;

import humaneval.correct.EVEN_ODD_COUNT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EVEN_ODD_COUNTTest {
    @Test
        public void test_gemini_0() {
            int[] result = EVEN_ODD_COUNT.even_odd_count(-12);
            assertArrayEquals(new int[] {1, 1}, result, "For -12, expected 1 even and 1 odd digit");
        }

    @Test
        public void test_gemini_1() {
            int[] result = EVEN_ODD_COUNT.even_odd_count(123);
            assertArrayEquals(new int[] {1, 2}, result, "For 123, expected 1 even and 2 odd digits");
        }

    @Test
        public void test_gemini_2() {
            int[] result = EVEN_ODD_COUNT.even_odd_count(0);
            assertArrayEquals(new int[] {1, 0}, result, "For 0, expected 1 even and 0 odd digits");
        }

    @Test
        public void test_gemini_3() {
            int[] result = EVEN_ODD_COUNT.even_odd_count(2468);
            assertArrayEquals(new int[] {4, 0}, result, "For 2468, expected 4 even and 0 odd digits");
        }

    @Test
        public void test_gemini_4() {
            int[] result = EVEN_ODD_COUNT.even_odd_count(13579);
            assertArrayEquals(new int[] {0, 5}, result, "For 13579, expected 0 even and 5 odd digits");
        }

    @Test
        public void test_gemini_5() {
            int[] result = EVEN_ODD_COUNT.even_odd_count(-8642);
            assertArrayEquals(new int[] {4, 0}, result, "For -8642, expected 4 even and 0 odd digits");
        }

    @Test
        public void test_gemini_6() {
            int[] result = EVEN_ODD_COUNT.even_odd_count(-97531);
            assertArrayEquals(new int[] {0, 5}, result, "For -97531, expected 0 even and 5 odd digits");
        }

    @Test
        public void test_gemini_7() {
            int[] result = EVEN_ODD_COUNT.even_odd_count(20485);
            assertArrayEquals(new int[] {4, 1}, result, "For 20485, expected 4 even and 1 odd digit");
        }

    @Test
        void test_openai_2() {
            assertArrayEquals(new int[]{1, 0}, EVEN_ODD_COUNT.even_odd_count(0));
            assertArrayEquals(new int[]{1, 0}, EVEN_ODD_COUNT.even_odd_count(8));
            assertArrayEquals(new int[]{0, 1}, EVEN_ODD_COUNT.even_odd_count(7));
            assertArrayEquals(new int[]{0, 1}, EVEN_ODD_COUNT.even_odd_count(-9));
        }
}

package humaneval;

import humaneval.correct.GREATEST_COMMON_DIVISOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GREATEST_COMMON_DIVISORTest {
    @Test
        public void test_gemini_0() {
            assertEquals(3, GREATEST_COMMON_DIVISOR.greatest_common_divisor(3, 9));
            assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(3, 5));
            assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(10, 15));
            assertEquals(7, GREATEST_COMMON_DIVISOR.greatest_common_divisor(49, 14));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(17, 19));
            assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(8, 9));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(10, GREATEST_COMMON_DIVISOR.greatest_common_divisor(10, 100));
            assertEquals(4, GREATEST_COMMON_DIVISOR.greatest_common_divisor(24, 4));
        }

    @Test
        public void test_gemini_3() {
            assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(5, 0));
            assertEquals(12, GREATEST_COMMON_DIVISOR.greatest_common_divisor(0, 12));
        }

    @Test
        public void test_gemini_4() {
            assertEquals(7, GREATEST_COMMON_DIVISOR.greatest_common_divisor(7, 7));
            assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(1, 1));
        }

    @Test
        public void test_gemini_5() {
            assertEquals(1024, GREATEST_COMMON_DIVISOR.greatest_common_divisor(1024 * 3, 1024 * 5));
            assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(1000000, 999999));
        }

    @Test
        void test_openai_0() {
            assertEquals(6, GREATEST_COMMON_DIVISOR.greatest_common_divisor(54, 24));
            assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(17, 13));
            assertEquals(12, GREATEST_COMMON_DIVISOR.greatest_common_divisor(12, 36));
        }

    @Test
        void test_openai_1() {
            assertEquals(7, GREATEST_COMMON_DIVISOR.greatest_common_divisor(7, 0));
            assertEquals(0, GREATEST_COMMON_DIVISOR.greatest_common_divisor(0, 0));
            assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(0, 5));
        }

    @Test
        void test_openai_2() {
            assertEquals(-7, GREATEST_COMMON_DIVISOR.greatest_common_divisor(-7, 0));
            assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(-5, 5));
            assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(5, -5));
            assertEquals(-5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(-5, -5));
        }

    @Test
        void test_openai_3() {
            assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(Integer.MAX_VALUE, 1));
            assertEquals(Integer.MAX_VALUE,
                    GREATEST_COMMON_DIVISOR.greatest_common_divisor(Integer.MAX_VALUE, 0));
            assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(Integer.MIN_VALUE, 1));
            assertEquals(Integer.MIN_VALUE,
                    GREATEST_COMMON_DIVISOR.greatest_common_divisor(Integer.MIN_VALUE, 0));
        }
}

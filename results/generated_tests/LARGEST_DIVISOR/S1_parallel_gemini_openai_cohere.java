package humaneval;

import humaneval.correct.LARGEST_DIVISOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LARGEST_DIVISORTest {
    @Test
        public void test_gemini_0() {
            // 7 is a prime number, its largest divisor strictly less than 7 is 1
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(7));
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(13));
        }

    @Test
        public void test_gemini_1() {
            // 15 is divisible by 5, 3, 1. The largest less than 15 is 5.
            assertEquals(5, LARGEST_DIVISOR.largest_divisor(15));
            
            // 10 is divisible by 5, 2, 1. The largest less than 10 is 5.
            assertEquals(5, LARGEST_DIVISOR.largest_divisor(10));
            
            // 4 is divisible by 2, 1. The largest less than 4 is 2.
            assertEquals(2, LARGEST_DIVISOR.largest_divisor(4));
        }

    @Test
        public void test_gemini_3() {
            // For n = 2, the loop checks i = 1, which returns 1.
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(2));
        }

    @Test
        void test_openai_0() {
            assertEquals(3, LARGEST_DIVISOR.largest_divisor(6));
            assertEquals(4, LARGEST_DIVISOR.largest_divisor(8));
            assertEquals(5, LARGEST_DIVISOR.largest_divisor(10));
            assertEquals(6, LARGEST_DIVISOR.largest_divisor(12));
            assertEquals(7, LARGEST_DIVISOR.largest_divisor(14));
            assertEquals(8, LARGEST_DIVISOR.largest_divisor(16));
        }

    @Test
        void test_openai_1() {
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(2));
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(3));
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(17));
        }

    @Test
        void test_openai_2() {
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(1));
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(2));
        }

    @Test
        void test_openai_3() {
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(0));
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(-1));
            assertEquals(1, LARGEST_DIVISOR.largest_divisor(-6));
        }
}

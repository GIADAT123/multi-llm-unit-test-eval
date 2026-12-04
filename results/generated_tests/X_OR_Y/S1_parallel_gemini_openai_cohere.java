package humaneval;

import humaneval.correct.X_OR_Y;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class X_OR_YTest {
    @Test
        public void test_gemini_0() {
            // n = 7 (prime), should return x = 34
            assertEquals(34, X_OR_Y.x_or_y(7, 34, 12));
        }

    @Test
        public void test_gemini_1() {
            // n = 15 (not prime), should return y = 5
            assertEquals(5, X_OR_Y.x_or_y(15, 8, 5));
        }

    @Test
        public void test_gemini_2() {
            // n = 1 is not considered prime by this implementation, should return y
            assertEquals(99, X_OR_Y.x_or_y(1, 42, 99));
        }

    @Test
        public void test_gemini_3() {
            // n = 2 is prime, should return x
            assertEquals(10, X_OR_Y.x_or_y(2, 10, 20));
        }

    @Test
        public void test_gemini_4() {
            // n = 11 is prime, should return x
            assertEquals(100, X_OR_Y.x_or_y(11, 100, 200));
        }

    @Test
        public void test_gemini_5() {
            // n = 4 is not prime, should return y
            assertEquals(20, X_OR_Y.x_or_y(4, 10, 20));
        }

    @Test
        void test_openai_0() {
            assertEquals(34, X_OR_Y.x_or_y(7, 34, 12));
            assertEquals(8, X_OR_Y.x_or_y(2, 8, 5));
            assertEquals(-10, X_OR_Y.x_or_y(13, -10, 20));
        }

    @Test
        void test_openai_1() {
            assertEquals(5, X_OR_Y.x_or_y(15, 8, 5));
            assertEquals(99, X_OR_Y.x_or_y(4, -3, 99));
            assertEquals(0, X_OR_Y.x_or_y(9, 0, 0));
        }

    @Test
        void test_openai_2() {
            assertEquals(12, X_OR_Y.x_or_y(1, 34, 12));
        }
}

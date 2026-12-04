package humaneval;

import humaneval.correct.MODP;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MODPTest {
    @Test
        public void test_gemini_0() {
            // modp(3, 5) -> 2^3 % 5 = 8 % 5 = 3
            assertEquals(3, MODP.modp(3, 5));
        }

    @Test
        public void test_gemini_1() {
            // modp(1101, 101) -> 2^1101 % 101 = 2
            assertEquals(2, MODP.modp(1101, 101));
        }

    @Test
        public void test_gemini_2() {
            // modp(0, 101) -> 2^0 % 101 = 1 % 101 = 1
            assertEquals(1, MODP.modp(0, 101));
        }

    @Test
        public void test_gemini_3() {
            // modp(3, 11) -> 2^3 % 11 = 8 % 11 = 8
            assertEquals(8, MODP.modp(3, 11));
        }

    @Test
        public void test_gemini_4() {
            // 2^0 % p should always be 1 (for p > 1)
            assertEquals(1, MODP.modp(0, 7));
        }

    @Test
        public void test_gemini_5() {
            // Anything modulo 1 is 0
            assertEquals(0, MODP.modp(5, 1));
        }

    @Test
        public void test_gemini_6() {
            // Tests performance and numerical stability of the loop for larger n
            int result = MODP.modp(10, 1000);
            assertEquals(1024 % 1000, result);
        }

    @Test
        void test_openai_0() {
            assertEquals(3, MODP.modp(3, 5));
            assertEquals(2, MODP.modp(1101, 101));
            assertEquals(1, MODP.modp(0, 101));
            assertEquals(8, MODP.modp(3, 11));
            assertEquals(1, MODP.modp(100, 101));
        }

    @Test
        void test_openai_2() {
            assertEquals(16, MODP.modp(4, 100));
            assertEquals(32, MODP.modp(5, 1000));
        }

    @Test
        void test_openai_3() {
            assertEquals(1, MODP.modp(-1, 7));
            assertEquals(1, MODP.modp(-10, 13));
        }

    @Test
        void test_openai_5() {
            assertEquals(1, MODP.modp(0, 0));
        }

    @Test
        public void test_cohere_0() {
            assertEquals(3, MODP.modp(3, 5));
            assertEquals(2, MODP.modp(1101, 101));
            assertEquals(8, MODP.modp(3, 11));
            assertEquals(1, MODP.modp(100, 101));
        }

    @Test
        public void test_cohere_1() {
            assertEquals(1, MODP.modp(0, 101));
            assertEquals(1, MODP.modp(0, 1));
            assertEquals(1, MODP.modp(0, 1000));
        }
}

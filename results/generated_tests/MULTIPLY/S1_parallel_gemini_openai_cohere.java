package humaneval;

import humaneval.correct.MULTIPLY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MULTIPLYTest {
    @Test
        public void test_gemini_0() {
            assertEquals(16, MULTIPLY.multiply(148, 412));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(72, MULTIPLY.multiply(19, 28));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(0, MULTIPLY.multiply(2020, 1851));
        }

    @Test
        public void test_gemini_3() {
            assertEquals(20, MULTIPLY.multiply(14, -15));
        }

    @Test
        public void test_gemini_4() {
            assertEquals(35, MULTIPLY.multiply(-5, -7));
        }

    @Test
        public void test_gemini_5() {
            assertEquals(24, MULTIPLY.multiply(-4, 6));
        }

    @Test
        public void test_gemini_6() {
            assertEquals(0, MULTIPLY.multiply(0, 0));
            assertEquals(0, MULTIPLY.multiply(10, 0));
            assertEquals(0, MULTIPLY.multiply(0, 15));
        }

    @Test
        public void test_gemini_7() {
            assertEquals(9, MULTIPLY.multiply(3, 3));
            assertEquals(8, MULTIPLY.multiply(2, 4));
        }

    @Test
        void test_openai_0() {
            assertEquals(16, MULTIPLY.multiply(148, 412));
            assertEquals(72, MULTIPLY.multiply(19, 28));
            assertEquals(0, MULTIPLY.multiply(2020, 1851));
            assertEquals(20, MULTIPLY.multiply(14, -15));
        }

    @Test
        void test_openai_1() {
            assertEquals(0, MULTIPLY.multiply(0, 123));
            assertEquals(0, MULTIPLY.multiply(123, 0));
            assertEquals(0, MULTIPLY.multiply(0, 0));
            assertEquals(1, MULTIPLY.multiply(1, 1));
            assertEquals(81, MULTIPLY.multiply(9, 9));
        }

    @Test
        void test_openai_2() {
            assertEquals(72, MULTIPLY.multiply(-19, 28));
            assertEquals(72, MULTIPLY.multiply(19, -28));
            assertEquals(72, MULTIPLY.multiply(-19, -28));
            assertEquals(20, MULTIPLY.multiply(-14, -15));
        }

    @Test
        void test_openai_3() {
            assertEquals(56, MULTIPLY.multiply(Integer.MIN_VALUE, Integer.MAX_VALUE));
            assertEquals(64, MULTIPLY.multiply(Integer.MIN_VALUE, Integer.MIN_VALUE));
            assertEquals(49, MULTIPLY.multiply(Integer.MAX_VALUE, Integer.MAX_VALUE));
        }
}

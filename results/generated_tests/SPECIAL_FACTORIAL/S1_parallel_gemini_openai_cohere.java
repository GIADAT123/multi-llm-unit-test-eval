package humaneval;

import humaneval.correct.SPECIAL_FACTORIAL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SPECIAL_FACTORIALTest {
    @Test
        public void test_gemini_0() {
            // special_factorial(1) = 1! = 1
            assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(1));
        }

    @Test
        public void test_gemini_1() {
            // special_factorial(2) = 2! * 1! = 2 * 1 = 2
            assertEquals(2L, SPECIAL_FACTORIAL.special_factorial(2));
        }

    @Test
        public void test_gemini_2() {
            // special_factorial(3) = 3! * 2! * 1! = 6 * 2 * 1 = 12
            assertEquals(12L, SPECIAL_FACTORIAL.special_factorial(3));
        }

    @Test
        public void test_gemini_3() {
            // As given in example: special_factorial(4) = 4! * 3! * 2! * 1! = 24 * 6 * 2 * 1 = 288
            assertEquals(288L, SPECIAL_FACTORIAL.special_factorial(4));
        }

    @Test
        public void test_gemini_4() {
            // special_factorial(5) = 5! * 4! * 3! * 2! * 1! = 120 * 288 = 34560
            assertEquals(34560L, SPECIAL_FACTORIAL.special_factorial(5));
        }

    @Test
        void test_openai_0() {
            assertEquals(288L, SPECIAL_FACTORIAL.special_factorial(4));
        }

    @Test
        void test_openai_1() {
            assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(1));
            assertEquals(2L, SPECIAL_FACTORIAL.special_factorial(2));
            assertEquals(12L, SPECIAL_FACTORIAL.special_factorial(3));
            assertEquals(34_560L, SPECIAL_FACTORIAL.special_factorial(5));
        }

    @Test
        void test_openai_2() {
            assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(0));
        }

    @Test
        void test_openai_3() {
            assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(-1));
            assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(-10));
        }
}

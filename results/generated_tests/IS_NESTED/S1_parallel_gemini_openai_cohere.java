package humaneval;

import humaneval.correct.IS_NESTED;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_NESTEDTest {
    @Test
        public void test_gemini_0() {
            // 'is_nested("[[]]") ➞ True'
            assertTrue(IS_NESTED.is_nested("[[]]"));
        }

    @Test
        public void test_gemini_1() {
            // 'is_nested("[]]]]]]][[[[[]") ➞ False'
            assertFalse(IS_NESTED.is_nested("[]]]]]]][[[[[]"));
        }

    @Test
        public void test_gemini_2() {
            // 'is_nested("[][]") ➞ False'
            assertFalse(IS_NESTED.is_nested("[][]"));
        }

    @Test
        public void test_gemini_3() {
            // 'is_nested("[]") ➞ False'
            assertFalse(IS_NESTED.is_nested("[]"));
        }

    @Test
        public void test_gemini_4() {
            // 'is_nested("[[][]]") ➞ True'
            assertTrue(IS_NESTED.is_nested("[[][]]"));
        }

    @Test
        public void test_gemini_5() {
            // 'is_nested("[[]][[") ➞ True'
            assertTrue(IS_NESTED.is_nested("[[]][["));
        }

    @Test
        public void test_gemini_6() {
            // Empty string has no brackets, should be False
            assertFalse(IS_NESTED.is_nested(""));
        }

    @Test
        void test_openai_0() {
            assertTrue(IS_NESTED.is_nested("[[]]"));
            assertTrue(IS_NESTED.is_nested("[[][]]"));
            assertTrue(IS_NESTED.is_nested("[[]][["));
        }

    @Test
        void test_openai_1() {
            assertFalse(IS_NESTED.is_nested("[]"));
            assertFalse(IS_NESTED.is_nested("[][]"));
            assertFalse(IS_NESTED.is_nested(""));
            assertFalse(IS_NESTED.is_nested("]]][[["));
        }

    @Test
        void test_openai_4() {
            assertThrows(NullPointerException.class, () -> IS_NESTED.is_nested(null));
        }

    @Test
        public void test_cohere_0() {
            assertTrue(IS_NESTED.is_nested("[[]]"));
            assertTrue(IS_NESTED.is_nested("[[][]]"));
            assertTrue(IS_NESTED.is_nested("[[]][["));
            assertTrue(IS_NESTED.is_nested("[[[]]]"));
            assertTrue(IS_NESTED.is_nested("[[[]]][[[[]]]"));
        }
}

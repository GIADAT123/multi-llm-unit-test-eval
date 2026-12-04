package humaneval;

import humaneval.correct.IS_HAPPY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_HAPPYTest {
    @Test
        public void test_gemini_0() {
            // Length 0 (edge case / null-like handling or empty string)
            assertFalse(IS_HAPPY.is_happy(""));
            
            // Length 1 (from example: is_happy(a) => False)
            assertFalse(IS_HAPPY.is_happy("a"));
            
            // Length 2 (from example: is_happy(aa) => False)
            assertFalse(IS_HAPPY.is_happy("aa"));
            assertFalse(IS_HAPPY.is_happy("ab"));
        }

    @Test
        public void test_gemini_1() {
            // Length 3 with all distinct characters (from example: is_happy(adb) => True)
            assertTrue(IS_HAPPY.is_happy("adb"));
            assertTrue(IS_HAPPY.is_happy("abc"));
        }

    @Test
        public void test_gemini_2() {
            // Length 3 with duplicates
            assertFalse(IS_HAPPY.is_happy("aab"));
            assertFalse(IS_HAPPY.is_happy("aba"));
            assertFalse(IS_HAPPY.is_happy("baa"));
            assertFalse(IS_HAPPY.is_happy("aaa"));
        }

    @Test
        public void test_gemini_3() {
            // Length 4 with all 3-consecutive distinct (from example: is_happy(abcd) => True)
            assertTrue(IS_HAPPY.is_happy("abcd"));
            assertTrue(IS_HAPPY.is_happy("abcdef"));
        }

    @Test
        public void test_gemini_4() {
            // From example: is_happy(aabb) => False
            assertFalse(IS_HAPPY.is_happy("aabb"));
            
            // From example: is_happy(xyy) => False
            assertFalse(IS_HAPPY.is_happy("xyy"));
            
            // Duplicate at the end
            assertFalse(IS_HAPPY.is_happy("abcdeff"));
            
            // Duplicate in the middle
            assertFalse(IS_HAPPY.is_happy("abccde"));
        }

    @Test
        public void test_gemini_5() {
            // Depending on implementation, null might throw NullPointerException or return false.
            // Let's protect or test the actual behavior. If the code throws NPE for null, we can catch it or skip.
            // Looking at the code: s.length() will throw NullPointerException if s is null. 
            // Therefore, we don't pass null unless handled, or we test that it throws NPE.
            assertThrows(NullPointerException.class, () -> {
                IS_HAPPY.is_happy(null);
            });
        }

    @Test
        void test_openai_0() {
            assertFalse(IS_HAPPY.is_happy(""));
            assertFalse(IS_HAPPY.is_happy("a"));
            assertFalse(IS_HAPPY.is_happy("ab"));
            assertFalse(IS_HAPPY.is_happy("aa"));
        }

    @Test
        void test_openai_1() {
            assertTrue(IS_HAPPY.is_happy("abc"));
            assertTrue(IS_HAPPY.is_happy("abcd"));
            assertTrue(IS_HAPPY.is_happy("adb"));
            assertTrue(IS_HAPPY.is_happy("abcdef"));
            assertTrue(IS_HAPPY.is_happy("abca"));
        }

    @Test
        void test_openai_2() {
            assertFalse(IS_HAPPY.is_happy("aaa"));
            assertFalse(IS_HAPPY.is_happy("aab"));
            assertFalse(IS_HAPPY.is_happy("abb"));
            assertFalse(IS_HAPPY.is_happy("aba"));
            assertFalse(IS_HAPPY.is_happy("xyy"));
            assertFalse(IS_HAPPY.is_happy("aabb"));
        }

    @Test
        void test_openai_4() {
            assertTrue(IS_HAPPY.is_happy("aAb"));
            assertFalse(IS_HAPPY.is_happy("aAa"));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> IS_HAPPY.is_happy(null));
        }

    @Test
        public void test_cohere_0() {
            assertTrue(IS_HAPPY.is_happy("abcd"));
        }

    @Test
        public void test_cohere_1() {
            assertFalse(IS_HAPPY.is_happy("aabb"));
        }

    @Test
        public void test_cohere_2() {
            assertFalse(IS_HAPPY.is_happy("xyy"));
        }

    @Test
        public void test_cohere_3() {
            assertFalse(IS_HAPPY.is_happy("ab"));
        }

    @Test
        public void test_cohere_4() {
            assertFalse(IS_HAPPY.is_happy(""));
        }

    @Test
        public void test_cohere_6() {
            assertFalse(IS_HAPPY.is_happy("a"));
        }

    @Test
        public void test_cohere_7() {
            assertFalse(IS_HAPPY.is_happy("aa"));
        }
}

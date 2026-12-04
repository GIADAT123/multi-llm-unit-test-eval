package humaneval;

import humaneval.correct.HOW_MANY_TIMES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HOW_MANY_TIMESTest {
    @Test
        public void test_gemini_1() {
            // According to loop condition: 0 to string.length() - 0 + 1 => length + 1 times
            // string.substring(i, i) is always "" which equals ""
            assertEquals(4, HOW_MANY_TIMES.how_many_times("abc", ""));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(0, HOW_MANY_TIMES.how_many_times("", "a"));
        }

    @Test
        public void test_gemini_3() {
            assertEquals(0, HOW_MANY_TIMES.how_many_times("abcde", "x"));
            assertEquals(0, HOW_MANY_TIMES.how_many_times("abc", "abcd"));
        }

    @Test
        public void test_gemini_4() {
            assertEquals(1, HOW_MANY_TIMES.how_many_times("abcde", "cde"));
            assertEquals(1, HOW_MANY_TIMES.how_many_times("abcde", "abc"));
            assertEquals(1, HOW_MANY_TIMES.how_many_times("abcde", "bcd"));
        }

    @Test
        public void test_gemini_6() {
            // The implementation checks every starting index:
            // i=0: "aaa".substring(0,2) -> "aa" (match)
            // i=1: "aaa".substring(1,3) -> "aa" (match)
            assertEquals(2, HOW_MANY_TIMES.how_many_times("aaa", "aa"));
            assertEquals(3, HOW_MANY_TIMES.how_many_times("aaaa", "aa"));
        }

    @Test
        public void test_gemini_7() {
            assertEquals(1, HOW_MANY_TIMES.how_many_times("hello", "hello"));
        }

    @Test
        public void test_gemini_8() {
            assertEquals(0, HOW_MANY_TIMES.how_many_times("Hello", "hello"));
            assertEquals(1, HOW_MANY_TIMES.how_many_times("Hello hello", "hello"));
        }

    @Test
        void test_openai_2() {
            assertEquals(0, HOW_MANY_TIMES.how_many_times("hello", "xyz"));
            assertEquals(0, HOW_MANY_TIMES.how_many_times("hi", "hello"));
        }

    @Test
        void test_openai_3() {
            assertEquals(1, HOW_MANY_TIMES.how_many_times("same", "same"));
            assertEquals(0, HOW_MANY_TIMES.how_many_times("same", "sames"));
            assertEquals(1, HOW_MANY_TIMES.how_many_times("x", "x"));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class,
                    () -> HOW_MANY_TIMES.how_many_times(null, "a"));
            assertThrows(NullPointerException.class,
                    () -> HOW_MANY_TIMES.how_many_times("abc", null));
            assertThrows(NullPointerException.class,
                    () -> HOW_MANY_TIMES.how_many_times(null, null));
        }
}

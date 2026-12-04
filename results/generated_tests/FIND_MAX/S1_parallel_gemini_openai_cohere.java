package humaneval;

import humaneval.correct.FIND_MAX;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIND_MAXTest {
    @Test
        public void test_gemini_0() {
            String[] words = {"name", "of", "string"};
            assertEquals("string", FIND_MAX.find_max(words));
        }

    @Test
        public void test_gemini_1() {
            // "name", "enam", "game" all have 4 unique characters ('n', 'a', 'm', 'e' / 'g').
            // "enam" comes first lexicographically.
            String[] words = {"name", "enam", "game"};
            assertEquals("enam", FIND_MAX.find_max(words));
        }

    @Test
        public void test_gemini_2() {
            String[] words = {"aaaaaaa", "bb", "cc"};
            assertEquals("aaaaaaa", FIND_MAX.find_max(words));
        }

    @Test
        public void test_gemini_3() {
            String[] words = {"hello"};
            assertEquals("hello", FIND_MAX.find_max(words));
        }

    @Test
        public void test_gemini_4() {
            // "abc" has unique: a, b, c (3)
            // "cab" has unique: c, a, b (3)
            // Lexicographically "abc" comes before "cab".
            String[] words = {"cab", "abc"};
            assertEquals("abc", FIND_MAX.find_max(words));
        }

    @Test
        public void test_gemini_5() {
            // "apple" -> a, p, l, e (4)
            // "banana" -> b, a, n (3)
            // "maple" -> m, a, p, l, e (5) -> Maximum unique characters
            String[] words = {"apple", "banana", "maple"};
            assertEquals("maple", FIND_MAX.find_max(words));
        }

    @Test
        void test_openai_0() {
            assertEquals("string", FIND_MAX.find_max(new String[]{"name", "of", "string"}));
        }

    @Test
        void test_openai_1() {
            assertEquals("enam", FIND_MAX.find_max(new String[]{"name", "enam", "game"}));
        }

    @Test
        void test_openai_2() {
            assertEquals("aaaaaaa", FIND_MAX.find_max(new String[]{"aaaaaaa", "bb", "cc"}));
        }

    @Test
        void test_openai_3() {
            assertEquals("abracadabra", FIND_MAX.find_max(new String[]{"abracadabra"}));
        }

    @Test
        void test_openai_5() {
            assertEquals("abc", FIND_MAX.find_max(new String[]{"cba", "bca", "abc"}));
        }

    @Test
        void test_openai_6() {
            assertEquals("-ab", FIND_MAX.find_max(new String[]{"-ab", "a-b", "aa"}));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> FIND_MAX.find_max(null));
        }

    @Test
        void test_openai_8() {
            assertThrows(IndexOutOfBoundsException.class, () -> FIND_MAX.find_max(new String[0]));
        }

    @Test
        void test_openai_9() {
            assertThrows(NullPointerException.class, () -> FIND_MAX.find_max(new String[]{"a", null}));
        }

    @Test
        public void test_cohere_1() {
            String[] words = {"name", "enam", "game"};
            assertEquals("enam", FIND_MAX.find_max(words));
        }

    @Test
        public void test_cohere_4() {
            String[] words = null;
            assertThrows(NullPointerException.class, () -> FIND_MAX.find_max(words));
        }

    @Test
        public void test_cohere_6() {
            String[] words = {"!@#$%", "abc", "def"};
            assertEquals("!@#$%", FIND_MAX.find_max(words));
        }
}

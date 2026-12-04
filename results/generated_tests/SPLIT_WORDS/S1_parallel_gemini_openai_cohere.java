package humaneval;

import humaneval.correct.SPLIT_WORDS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SPLIT_WORDSTest {
    @Test
        public void test_gemini_0() {
            String[] result = SPLIT_WORDS.split_words("Hello world!");
            assertArrayEquals(new String[]{"Hello", "world!"}, result);
        }

    @Test
        public void test_gemini_1() {
            String[] result = SPLIT_WORDS.split_words("one two three");
            assertArrayEquals(new String[]{"one", "two", "three"}, result);
        }

    @Test
        public void test_gemini_2() {
            String[] result = SPLIT_WORDS.split_words("Hello,world!");
            assertArrayEquals(new String[]{"Hello", "world!"}, result);
        }

    @Test
        public void test_gemini_3() {
            String[] result = SPLIT_WORDS.split_words("apple,banana,cherry");
            assertArrayEquals(new String[]{"apple", "banana", "cherry"}, result);
        }

    @Test
        public void test_gemini_4() {
            // Contains both space and comma; should split on space first
            String[] result = SPLIT_WORDS.split_words("Hello world,this is a test");
            assertArrayEquals(new String[]{"Hello", "world,this", "is", "a", "test"}, result);
        }

    @Test
        public void test_gemini_5() {
            // "abcdef" -> 
            // a: 0 (even)
            // b: 1 (odd) -> count = 1
            // c: 2 (even)
            // d: 3 (odd) -> count = 2
            // e: 4 (even)
            // f: 5 (odd) -> count = 3
            String[] result = SPLIT_WORDS.split_words("abcdef");
            assertArrayEquals(new String[]{"3"}, result);
        }

    @Test
        public void test_gemini_6() {
            // Uppercase letters and even order lowercase letters should not be counted.
            // 'b' is 1 (odd) -> count = 1
            // 'B' is uppercase -> ignored
            // 'a' is 0 (even) -> ignored
            String[] result = SPLIT_WORDS.split_words("bBa");
            assertArrayEquals(new String[]{"1"}, result);
        }

    @Test
        public void test_gemini_7() {
            // 'a' = 0, 'c' = 2, 'e' = 4 -> all even order
            String[] result = SPLIT_WORDS.split_words("ace");
            assertArrayEquals(new String[]{"0"}, result);
        }

    @Test
        public void test_gemini_8() {
            // Empty string contains neither space nor comma.
            // Length 0 -> count = 0
            String[] result = SPLIT_WORDS.split_words("");
            assertArrayEquals(new String[]{"0"}, result);
        }

    @Test
        void test_openai_0() {
            assertArrayEquals(new String[]{"Hello", "world!"},
                    SPLIT_WORDS.split_words("Hello world!"));
            assertArrayEquals(new String[]{"one", "two,three"},
                    SPLIT_WORDS.split_words("one two,three"));
        }

    @Test
        void test_openai_1() {
            assertArrayEquals(new String[]{"Hello", "world!"},
                    SPLIT_WORDS.split_words("Hello,world!"));
            assertArrayEquals(new String[]{"a", "b", "c"},
                    SPLIT_WORDS.split_words("a,b,c"));
        }

    @Test
        void test_openai_2() {
            assertArrayEquals(new String[]{"a,b", "c"},
                    SPLIT_WORDS.split_words("a,b c"));
        }

    @Test
        void test_openai_3() {
            assertArrayEquals(new String[]{"3"}, SPLIT_WORDS.split_words("abcdef"));
            assertArrayEquals(new String[]{"0"}, SPLIT_WORDS.split_words("ace"));
            assertArrayEquals(new String[]{"13"}, SPLIT_WORDS.split_words("abcdefghijklmnopqrstuvwxyz"));
        }

    @Test
        void test_openai_5() {
            assertArrayEquals(new String[]{"0"}, SPLIT_WORDS.split_words(""));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> SPLIT_WORDS.split_words(null));
        }

    @Test
        void test_cohere_0() {
            String[] expected = {"Hello", "world!"};
            String[] actual = SPLIT_WORDS.split_words("Hello world!");
            assertArrayEquals(expected, actual);
        }

    @Test
        void test_cohere_1() {
            String[] expected = {"Hello", "world!"};
            String[] actual = SPLIT_WORDS.split_words("Hello,world!");
            assertArrayEquals(expected, actual);
        }
}

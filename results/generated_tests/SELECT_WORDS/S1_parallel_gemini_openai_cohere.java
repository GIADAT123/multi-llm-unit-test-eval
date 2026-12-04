package humaneval;

import humaneval.correct.SELECT_WORDS;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SELECT_WORDSTest {
    @Test
        public void test_gemini_0() {
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("little"));
            ArrayList<String> actual = SELECT_WORDS.select_words("Mary had a little lamb", 4);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Mary", "lamb"));
            ArrayList<String> actual = SELECT_WORDS.select_words("Mary had a little lamb", 3);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = SELECT_WORDS.select_words("simple white space", 2);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("world"));
            ArrayList<String> actual = SELECT_WORDS.select_words("Hello world", 4);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Uncle"));
            ArrayList<String> actual = SELECT_WORDS.select_words("Uncle sam", 3);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = SELECT_WORDS.select_words("", 2);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            // "a" has 0 consonants
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("a", "A"));
            ArrayList<String> actual = SELECT_WORDS.select_words("a A b", 0);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_7() {
            // Checking uppercase and lowercase vowels handling
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("AEIOU"));
            ArrayList<String> actual = SELECT_WORDS.select_words("AEIOU bcdfgh", 0);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_8() {
            // A natural number or negative count should simply result in empty list since counts are non-negative
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = SELECT_WORDS.select_words("test string", -1);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList("little"),
                    SELECT_WORDS.select_words("Mary had a little lamb", 4));
            assertEquals(Arrays.asList("Mary", "lamb"),
                    SELECT_WORDS.select_words("Mary had a little lamb", 3));
            assertEquals(Collections.emptyList(),
                    SELECT_WORDS.select_words("simple white space", 2));
            assertEquals(Arrays.asList("world"),
                    SELECT_WORDS.select_words("Hello world", 4));
            assertEquals(Arrays.asList("Uncle"),
                    SELECT_WORDS.select_words("Uncle sam", 3));
        }

    @Test
        void test_openai_1() {
            assertEquals(Arrays.asList("cat", "dog", "cat"),
                    SELECT_WORDS.select_words("cat dog cat", 2));
        }

    @Test
        void test_openai_2() {
            assertEquals(Arrays.asList("a", "E", "Iou"),
                    SELECT_WORDS.select_words("a E Iou", 0));
        }

    @Test
        void test_openai_3() {
            assertEquals(Arrays.asList("a", "I"),
                    SELECT_WORDS.select_words("a I", 0));
            assertEquals(Collections.emptyList(),
                    SELECT_WORDS.select_words("a cat", -1));
        }

    @Test
        void test_openai_5() {
            assertEquals(Arrays.asList("cat"),
                    SELECT_WORDS.select_words("  cat  ", 2));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> SELECT_WORDS.select_words(null, 0));
        }

    @Test
        public void test_cohere_0() {
            assertEquals(SELECT_WORDS.select_words("Mary had a little lamb", 4), new ArrayList<String>() {{ add("little"); }});
        }

    @Test
        public void test_cohere_1() {
            assertEquals(SELECT_WORDS.select_words("Mary had a little lamb", 3), new ArrayList<String>() {{ add("Mary"); add("lamb"); }});
        }

    @Test
        public void test_cohere_2() {
            assertEquals(SELECT_WORDS.select_words("simple white space", 2), new ArrayList<String>());
        }

    @Test
        public void test_cohere_3() {
            assertEquals(SELECT_WORDS.select_words("world", 4), new ArrayList<String>() {{ add("world"); }});
        }

    @Test
        public void test_cohere_4() {
            assertEquals(SELECT_WORDS.select_words("", 3), new ArrayList<String>());
        }

    @Test
        public void test_cohere_6() {
            assertEquals(SELECT_WORDS.select_words("Hello world", -1), new ArrayList<String>());
        }

    @Test
        public void test_cohere_7() {
            assertEquals(SELECT_WORDS.select_words("Uncle sam", 3), new ArrayList<String>() {{ add("Uncle"); }});
        }
}

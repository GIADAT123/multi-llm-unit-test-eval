package humaneval;

import humaneval.correct.WORDS_STRINGS;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WORDS_STRINGSTest {
    @Test
        public void test_gemini_0() {
            String input = "Hi, my name is John";
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Hi", "my", "name", "is", "John"));
            ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            String input = "One, two, three, four, five, six";
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("One", "two", "three", "four", "five", "six"));
            ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            ArrayList<String> actual = WORDS_STRINGS.words_strings(null);
            assertNotNull(actual);
            assertTrue(actual.isEmpty());
        }

    @Test
        public void test_gemini_5() {
            ArrayList<String> actual = WORDS_STRINGS.words_strings("");
            assertNotNull(actual);
            assertTrue(actual.isEmpty());
        }

    @Test
        public void test_gemini_6() {
            String input = "apple,  banana   cherry,date";
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("apple", "banana", "cherry", "date"));
            ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_7() {
            String input = "Hello";
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Hello"));
            ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(
                    Arrays.asList("Hi", "my", "name", "is", "John"),
                    WORDS_STRINGS.words_strings("Hi my name is John")
            );
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    Arrays.asList("One", "two", "three", "four", "five", "six"),
                    WORDS_STRINGS.words_strings("One, two, three, four, five, six")
            );
        }

    @Test
        void test_openai_2() {
            assertEquals(
                    Arrays.asList("red", "green", "blue"),
                    WORDS_STRINGS.words_strings("red, green blue")
            );
        }

    @Test
        void test_openai_3() {
            assertEquals(
                    Arrays.asList("alpha", "beta", "gamma"),
                    WORDS_STRINGS.words_strings("  alpha,,  beta   gamma, ")
            );
        }

    @Test
        void test_openai_4() {
            assertEquals(
                    Arrays.asList("don't", "well-known", "-12", "3.5"),
                    WORDS_STRINGS.words_strings("don't, well-known -12 3.5")
            );
        }

    @Test
        void test_openai_5() {
            assertEquals(
                    Collections.singletonList("word"),
                    WORDS_STRINGS.words_strings("word")
            );
        }

    @Test
        void test_openai_6() {
            assertEquals(new ArrayList<>(), WORDS_STRINGS.words_strings(""));
        }

    @Test
        void test_openai_7() {
            assertEquals(new ArrayList<>(), WORDS_STRINGS.words_strings(null));
        }
}

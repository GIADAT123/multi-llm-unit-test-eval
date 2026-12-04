package humaneval;

import humaneval.correct.SORTED_LIST_SUM;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SORTED_LIST_SUMTest {
    @Test
        public void test_gemini_0() {
            ArrayList<String> input = new ArrayList<>(Arrays.asList("aa", "a", "aaa"));
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("aa"));
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            ArrayList<String> input = new ArrayList<>(Arrays.asList("ab", "a", "aaa", "cd"));
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("ab", "cd"));
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            ArrayList<String> input = new ArrayList<>(Arrays.asList("a", "abc", "abcde"));
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            ArrayList<String> input = new ArrayList<>();
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            ArrayList<String> input = new ArrayList<>(Arrays.asList("dc", "ab", "ba"));
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("ab", "ba", "dc"));
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            ArrayList<String> input = new ArrayList<>(Arrays.asList("bb", "a", "aaaa", "cc", "aaa", "dd"));
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("bb", "cc", "dd", "aaaa"));
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            ArrayList<String> input = new ArrayList<>(Arrays.asList("ab", "ab", "cd", "a"));
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("ab", "ab", "cd"));
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            ArrayList<String> input = new ArrayList<>(
                    Arrays.asList("bbb", "zz", "a", "aa", "ab", "c", "b")
            );
    
            ArrayList<String> result = SORTED_LIST_SUM.sorted_list_sum(input);
    
            assertEquals(Arrays.asList("aa", "ab", "zz"), result);
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    Collections.singletonList("aa"),
                    SORTED_LIST_SUM.sorted_list_sum(
                            new ArrayList<>(Arrays.asList("aa", "a", "aaa"))
                    )
            );
            assertEquals(
                    Arrays.asList("ab", "cd"),
                    SORTED_LIST_SUM.sorted_list_sum(
                            new ArrayList<>(Arrays.asList("ab", "a", "aaa", "cd"))
                    )
            );
        }

    @Test
        void test_openai_2() {
            ArrayList<String> input = new ArrayList<>(
                    Arrays.asList("xy", "xy", "a", "zz", "xy")
            );
    
            assertEquals(
                    Arrays.asList("xy", "xy", "xy", "zz"),
                    SORTED_LIST_SUM.sorted_list_sum(input)
            );
        }

    @Test
        void test_openai_3() {
            ArrayList<String> input = new ArrayList<>(
                    Arrays.asList("bbbb", "zz", "aaaaaa", "aa", "cccc")
            );
    
            assertEquals(
                    Arrays.asList("aa", "zz", "bbbb", "cccc", "aaaaaa"),
                    SORTED_LIST_SUM.sorted_list_sum(input)
            );
        }

    @Test
        void test_openai_4() {
            assertEquals(
                    Collections.emptyList(),
                    SORTED_LIST_SUM.sorted_list_sum(new ArrayList<>())
            );
        }

    @Test
        void test_openai_5() {
            assertEquals(
                    Collections.emptyList(),
                    SORTED_LIST_SUM.sorted_list_sum(
                            new ArrayList<>(Arrays.asList("a", "abc", "hello"))
                    )
            );
        }

    @Test
        void test_openai_6() {
            ArrayList<String> input = new ArrayList<>(
                    Arrays.asList("bb", "", "a", "cc")
            );
    
            assertEquals(Arrays.asList("", "bb", "cc"),
                    SORTED_LIST_SUM.sorted_list_sum(input));
        }

    @Test
        void test_openai_7() {
            ArrayList<String> input = new ArrayList<>(
                    Arrays.asList("zz", "a", "bb")
            );
            ArrayList<String> original = new ArrayList<>(input);
    
            SORTED_LIST_SUM.sorted_list_sum(input);
    
            assertEquals(original, input);
        }

    @Test
        void test_openai_8() {
            assertThrows(
                    NullPointerException.class,
                    () -> SORTED_LIST_SUM.sorted_list_sum(null)
            );
        }

    @Test
        public void test_cohere_0() {
            // Normal case
            ArrayList<String> input = new ArrayList<>(Arrays.asList("aa", "a", "aaa"));
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("aa"));
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_1() {
            // Multiple words with odd and even lengths
            ArrayList<String> input = new ArrayList<>(Arrays.asList("ab", "a", "aaa", "cd"));
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("ab", "cd"));
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_2() {
            // Empty list
            ArrayList<String> input = new ArrayList<>();
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
            assertEquals(expected, actual);
        }
}

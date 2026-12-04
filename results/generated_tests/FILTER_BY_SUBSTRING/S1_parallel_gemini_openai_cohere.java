package humaneval;

import humaneval.correct.FILTER_BY_SUBSTRING;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FILTER_BY_SUBSTRINGTest {
    @Test
        public void test_gemini_0() {
            List<String> input = Arrays.asList("apple", "banana", "apricot", "grape");
            String substring = "ap";
            List<String> expected = Arrays.asList("apple", "apricot", "grape");
            
            List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
            
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_1() {
            List<String> input = Arrays.asList("dog", "cat", "bird");
            String substring = "fish";
            List<String> expected = Collections.emptyList();
            
            List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
            
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_2() {
            List<String> input = Collections.emptyList();
            String substring = "test";
            List<String> expected = Collections.emptyList();
            
            List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
            
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_3() {
            List<String> input = Arrays.asList("hello", "world", "");
            String substring = "";
            List<String> expected = Arrays.asList("hello", "world", "");
            
            List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
            
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_4() {
            List<String> input = Arrays.asList("exact", "exactly", "preexact");
            String substring = "exact";
            List<String> expected = Arrays.asList("exact", "exactly", "preexact");
            
            List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
            
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_5() {
            List<String> input = Arrays.asList("Apple", "apple", "APPLE");
            String substring = "apple";
            List<String> expected = Collections.singletonList("apple");
            
            List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
            
            assertEquals(expected, result);
        }

    @Test
        void test_openai_0() {
            List<String> input = Arrays.asList(
                    "apple", "banana", "pineapple", "grape", "apple pie"
            );
    
            assertEquals(
                    Arrays.asList("apple", "pineapple", "apple pie"),
                    FILTER_BY_SUBSTRING.filter_by_substring(input, "apple")
            );
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    Collections.emptyList(),
                    FILTER_BY_SUBSTRING.filter_by_substring(
                            Arrays.asList("cat", "dog", "bird"), "fish"
                    )
            );
        }

    @Test
        void test_openai_2() {
            assertEquals(
                    Arrays.asList("abc", "bca", "cab"),
                    FILTER_BY_SUBSTRING.filter_by_substring(
                            Arrays.asList("abc", "bca", "cab"), "a"
                    )
            );
        }

    @Test
        void test_openai_3() {
            assertEquals(
                    Collections.emptyList(),
                    FILTER_BY_SUBSTRING.filter_by_substring(
                            Collections.emptyList(), "anything"
                    )
            );
        }

    @Test
        void test_openai_4() {
            assertEquals(
                    Arrays.asList("", "cat", " "),
                    FILTER_BY_SUBSTRING.filter_by_substring(
                            Arrays.asList("", "cat", " "), ""
                    )
            );
        }

    @Test
        void test_openai_5() {
            assertEquals(
                    Collections.singletonList("Apple"),
                    FILTER_BY_SUBSTRING.filter_by_substring(
                            Arrays.asList("Apple", "apple", "Pineapple"), "Apple"
                    )
            );
        }

    @Test
        void test_openai_7() {
            List<String> input = Arrays.asList("red", "green", "blue");
            List<String> original = Arrays.asList("red", "green", "blue");
    
            FILTER_BY_SUBSTRING.filter_by_substring(input, "e");
    
            assertEquals(original, input);
        }

    @Test
        void test_openai_8() {
            assertThrows(
                    NullPointerException.class,
                    () -> FILTER_BY_SUBSTRING.filter_by_substring(null, "a")
            );
        }

    @Test
        void test_openai_9() {
            assertThrows(
                    NullPointerException.class,
                    () -> FILTER_BY_SUBSTRING.filter_by_substring(
                            Collections.singletonList("text"), null
                    )
            );
        }

    @Test
        void test_openai_10() {
            List<String> input = Arrays.asList("text", null);
    
            assertThrows(
                    NullPointerException.class,
                    () -> FILTER_BY_SUBSTRING.filter_by_substring(input, "t")
            );
        }

    @Test
        public void test_cohere_1() {
            // Edge case: Filter with an empty list of strings
            List<String> strings = new ArrayList<>();
            String substring = "x";
            List<String> expected = new ArrayList<>();
            List<String> actual = FILTER_BY_SUBSTRING.filter_by_substring(strings, substring);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_3() {
            // Boundary case: Filter with a substring that is not present in any string
            List<String> strings = new ArrayList<>();
            strings.add("apple");
            strings.add("banana");
            strings.add("cherry");
            strings.add("date");
            String substring = "z";
            List<String> expected = new ArrayList<>();
            List<String> actual = FILTER_BY_SUBSTRING.filter_by_substring(strings, substring);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_4() {
            // Boundary case: Filter with a substring that is at the boundary of a string
            List<String> strings = new ArrayList<>();
            strings.add("apple");
            strings.add("banana");
            strings.add("cherry");
            strings.add("date");
            String substring = "a";
            List<String> expected = new ArrayList<>();
            expected.add("apple");
            expected.add("banana");
            expected.add("date");
            List<String> actual = FILTER_BY_SUBSTRING.filter_by_substring(strings, substring);
            assertEquals(expected, actual);
        }
}

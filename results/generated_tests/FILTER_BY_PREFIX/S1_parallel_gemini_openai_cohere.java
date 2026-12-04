package humaneval;

import humaneval.correct.FILTER_BY_PREFIX;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FILTER_BY_PREFIXTest {
    @Test
        public void test_gemini_0() {
            List<String> input = Arrays.asList("abc", "bcd", "cde", "array", "apple");
            String prefix = "a";
            List<String> expected = Arrays.asList("abc", "array", "apple");
            
            List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
            
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            List<String> input = Arrays.asList("dog", "cat", "bird");
            String prefix = "z";
            List<String> expected = Collections.emptyList();
            
            List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
            
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            List<String> input = Arrays.asList("prefix_one", "prefix_two", "prefix_three");
            String prefix = "prefix";
            List<String> expected = Arrays.asList("prefix_one", "prefix_two", "prefix_three");
            
            List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
            
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            List<String> input = Collections.emptyList();
            String prefix = "test";
            List<String> expected = Collections.emptyList();
            
            List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
            
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            List<String> input = Arrays.asList("apple", "banana", "cherry");
            String prefix = "";
            List<String> expected = Arrays.asList("apple", "banana", "cherry");
            
            List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
            
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            List<String> input = Arrays.asList("test", "testing", "tester", "other");
            String prefix = "test";
            List<String> expected = Arrays.asList("test", "testing", "tester");
            
            List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
            
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            List<String> input = Arrays.asList("Apple", "apricot", "banana");
            String prefix = "a";
            List<String> expected = Arrays.asList("apricot");
            
            List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
            
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            List<String> strings = Arrays.asList("apple", "apricot", "banana", "application", "pear");
    
            assertEquals(
                    Arrays.asList("apple", "apricot", "application"),
                    FILTER_BY_PREFIX.filter_by_prefix(strings, "ap")
            );
        }

    @Test
        void test_openai_1() {
            List<String> strings = Arrays.asList("cat", "car", "cat", "cart", "dog");
    
            assertEquals(
                    Arrays.asList("cat", "car", "cat", "cart"),
                    FILTER_BY_PREFIX.filter_by_prefix(strings, "ca")
            );
        }

    @Test
        void test_openai_2() {
            List<String> strings = Arrays.asList("", "alpha", "beta");
    
            assertEquals(strings, FILTER_BY_PREFIX.filter_by_prefix(strings, ""));
        }

    @Test
        void test_openai_4() {
            assertEquals(
                    Collections.emptyList(),
                    FILTER_BY_PREFIX.filter_by_prefix(Arrays.asList("red", "green", "blue"), "z")
            );
        }

    @Test
        void test_openai_5() {
            assertEquals(
                    Collections.emptyList(),
                    FILTER_BY_PREFIX.filter_by_prefix(Collections.emptyList(), "prefix")
            );
        }

    @Test
        void test_openai_7() {
            List<String> strings = Arrays.asList("one", "only", "two");
            List<String> original = Arrays.asList("one", "only", "two");
    
            FILTER_BY_PREFIX.filter_by_prefix(strings, "on");
    
            assertEquals(original, strings);
        }

    @Test
        void test_openai_8() {
            assertThrows(
                    NullPointerException.class,
                    () -> FILTER_BY_PREFIX.filter_by_prefix(null, "prefix")
            );
        }

    @Test
        void test_openai_9() {
            assertThrows(
                    NullPointerException.class,
                    () -> FILTER_BY_PREFIX.filter_by_prefix(Collections.singletonList("value"), null)
            );
        }

    @Test
        void test_openai_10() {
            List<String> strings = Arrays.asList("value", null);
    
            assertThrows(
                    NullPointerException.class,
                    () -> FILTER_BY_PREFIX.filter_by_prefix(strings, "v")
            );
        }

    @Test
        public void test_cohere_1() {
            List<String> input = new ArrayList<>();
            input.add("a");
            input.add("aa");
            input.add("aaa");
    
            List<String> expected = new ArrayList<>();
            expected.add("a");
            expected.add("aa");
            expected.add("aaa");
    
            List<String> result = FILTER_BY_PREFIX.filter_by_prefix(input, "a");
            assertEquals(expected, result);
        }

    @Test
        public void test_cohere_2() {
            List<String> input = new ArrayList<>();
            input.add("123");
            input.add("456");
            input.add("789");
    
            List<String> expected = new ArrayList<>();
            expected.add("123");
    
            List<String> result = FILTER_BY_PREFIX.filter_by_prefix(input, "123");
            assertEquals(expected, result);
        }

    @Test
        public void test_cohere_3() {
            List<String> input = new ArrayList<>();
            List<String> expected = new ArrayList<>();
    
            List<String> result = FILTER_BY_PREFIX.filter_by_prefix(input, "any_prefix");
            assertEquals(expected, result);
        }

    @Test
        public void test_cohere_4() {
            assertThrows(NullPointerException.class, () -> {
                FILTER_BY_PREFIX.filter_by_prefix(null, "prefix");
            });
        }

    @Test
        public void test_cohere_5() {
            List<String> input = new ArrayList<>();
            input.add("apple");
            input.add("banana");
    
            assertThrows(NullPointerException.class, () -> {
                FILTER_BY_PREFIX.filter_by_prefix(input, null);
            });
        }
}

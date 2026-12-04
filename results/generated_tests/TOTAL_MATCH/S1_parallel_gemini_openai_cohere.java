package humaneval;

import humaneval.correct.TOTAL_MATCH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TOTAL_MATCHTest {
    @Test
        public void test_gemini_0() {
            List<String> list1 = Collections.emptyList();
            List<String> list2 = Collections.emptyList();
            List<String> result = TOTAL_MATCH.total_match(list1, list2);
            assertEquals(list1, result, "Both lists are empty, should return the first list.");
        }

    @Test
        public void test_gemini_1() {
            List<String> list1 = Arrays.asList("hi", "admin"); // length: 2 + 5 = 7
            List<String> list2 = Arrays.asList("hI", "Hi");    // length: 2 + 2 = 4
            List<String> result = TOTAL_MATCH.total_match(list1, list2);
            assertEquals(list2, result, "Second list has fewer total characters.");
        }

    @Test
        public void test_gemini_2() {
            List<String> list1 = Arrays.asList("hi", "admin");                  // length: 2 + 5 = 7
            List<String> list2 = Arrays.asList("hi", "hi", "admin", "project"); // length: 2 + 2 + 5 + 7 = 16
            List<String> result = TOTAL_MATCH.total_match(list1, list2);
            assertEquals(list1, result, "First list has fewer total characters.");
        }

    @Test
        public void test_gemini_3() {
            List<String> list1 = Arrays.asList("hi", "admin");      // length: 2 + 5 = 7
            List<String> list2 = Arrays.asList("hI", "hi", "hi");   // length: 2 + 2 + 2 = 6
            List<String> result = TOTAL_MATCH.total_match(list1, list2);
            assertEquals(list2, result, "Second list has fewer total characters.");
        }

    @Test
        public void test_gemini_4() {
            List<String> list1 = Arrays.asList("4");                     // length: 1
            List<String> list2 = Arrays.asList("1", "2", "3", "4", "5"); // length: 1 + 1 + 1 + 1 + 1 = 5
            List<String> result = TOTAL_MATCH.total_match(list1, list2);
            assertEquals(list1, result, "First list has fewer total characters.");
        }

    @Test
        public void test_gemini_5() {
            List<String> list1 = Arrays.asList("abc", "def"); // length: 3 + 3 = 6
            List<String> list2 = Arrays.asList("abcdef");     // length: 6
            List<String> result = TOTAL_MATCH.total_match(list1, list2);
            assertEquals(list1, result, "When both lists have the same total number of characters, the first list should be returned.");
        }

    @Test
        public void test_gemini_6() {
            List<String> list1 = Collections.emptyList();     // length: 0
            List<String> list2 = Arrays.asList("a", "b");     // length: 2
            List<String> result = TOTAL_MATCH.total_match(list1, list2);
            assertEquals(list1, result, "First list is empty (0 chars), so it should be returned.");
        }

    @Test
        void test_openai_0() {
            List<String> first = Collections.emptyList();
            List<String> second = Collections.emptyList();
    
            assertSame(first, TOTAL_MATCH.total_match(first, second));
        }

    @Test
        void test_openai_1() {
            List<String> first = Arrays.asList("hi", "admin");
            List<String> second = Arrays.asList("hi", "hi", "admin", "project");
    
            assertSame(first, TOTAL_MATCH.total_match(first, second));
        }

    @Test
        void test_openai_2() {
            List<String> first = Arrays.asList("hi", "admin");
            List<String> second = Arrays.asList("hI", "hi", "hi");
    
            assertSame(second, TOTAL_MATCH.total_match(first, second));
        }

    @Test
        void test_openai_4() {
            List<String> first = Collections.singletonList("4");
            List<String> second = Arrays.asList("1", "2", "3", "4", "5");
    
            assertSame(first, TOTAL_MATCH.total_match(first, second));
        }

    @Test
        void test_openai_5() {
            List<String> first = Arrays.asList("", "a");
            List<String> second = Collections.singletonList("b");
    
            assertSame(first, TOTAL_MATCH.total_match(first, second));
        }

    @Test
        void test_openai_6() {
            List<String> first = Arrays.asList("", "");
            List<String> second = Collections.singletonList("");
    
            assertSame(first, TOTAL_MATCH.total_match(first, second));
        }

    @Test
        void test_openai_7() {
            List<String> first = Collections.singletonList("😀");
            List<String> second = Arrays.asList("a", "b", "c");
    
            // Java String.length() counts UTF-16 code units; "😀" has length 2.
            assertSame(first, TOTAL_MATCH.total_match(first, second));
        }

    @Test
        void test_openai_8() {
            List<String> first = new ArrayList<>(Arrays.asList("a", "b"));
            List<String> second = new ArrayList<>(Collections.singletonList("long"));
    
            assertSame(first, TOTAL_MATCH.total_match(first, second));
        }

    @Test
        void test_openai_9() {
            assertThrows(NullPointerException.class,
                    () -> TOTAL_MATCH.total_match(null, Collections.emptyList()));
            assertThrows(NullPointerException.class,
                    () -> TOTAL_MATCH.total_match(Collections.emptyList(), null));
        }

    @Test
        void test_openai_10() {
            List<String> first = Collections.singletonList(null);
            List<String> second = Collections.emptyList();
    
            assertThrows(NullPointerException.class,
                    () -> TOTAL_MATCH.total_match(first, second));
        }

    @Test
        public void test_cohere_0() {
            List<String> list1 = Arrays.asList();
            List<String> list2 = Arrays.asList();
            List<String> expected = Arrays.asList();
            assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
        }

    @Test
        public void test_cohere_1() {
            List<String> list1 = Arrays.asList("hi", "admin");
            List<String> list2 = Arrays.asList("hI", "Hi");
            List<String> expected = Arrays.asList("hI", "Hi");
            assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
        }

    @Test
        public void test_cohere_2() {
            List<String> list1 = Arrays.asList("hi", "admin");
            List<String> list2 = Arrays.asList("hi", "hi", "admin", "project");
            List<String> expected = Arrays.asList("hi", "admin");
            assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
        }

    @Test
        public void test_cohere_3() {
            List<String> list1 = Arrays.asList("hi", "admin", "project");
            List<String> list2 = Arrays.asList("hI", "hi");
            List<String> expected = Arrays.asList("hI", "hi");
            assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
        }

    @Test
        public void test_cohere_4() {
            List<String> list1 = Arrays.asList("hi", "admin");
            List<String> list2 = Arrays.asList("hI", "hi", "admin", "project");
            List<String> expected = Arrays.asList("hi", "admin");
            assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
        }

    @Test
        public void test_cohere_5() {
            List<String> list1 = Arrays.asList("4");
            List<String> list2 = Arrays.asList("1", "2", "3", "5");
            List<String> expected = Arrays.asList("4");
            assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
        }
}

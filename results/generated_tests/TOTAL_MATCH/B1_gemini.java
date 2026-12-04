package humaneval;

import humaneval.correct.TOTAL_MATCH;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TOTAL_MATCHTest {

    @Test
    public void testBothEmptyLists() {
        List<String> list1 = Collections.emptyList();
        List<String> list2 = Collections.emptyList();
        List<String> result = TOTAL_MATCH.total_match(list1, list2);
        assertEquals(list1, result, "Both lists are empty, should return the first list.");
    }

    @Test
    public void testExample2() {
        List<String> list1 = Arrays.asList("hi", "admin"); // length: 2 + 5 = 7
        List<String> list2 = Arrays.asList("hI", "Hi");    // length: 2 + 2 = 4
        List<String> result = TOTAL_MATCH.total_match(list1, list2);
        assertEquals(list2, result, "Second list has fewer total characters.");
    }

    @Test
    public void testExample3() {
        List<String> list1 = Arrays.asList("hi", "admin");                  // length: 2 + 5 = 7
        List<String> list2 = Arrays.asList("hi", "hi", "admin", "project"); // length: 2 + 2 + 5 + 7 = 16
        List<String> result = TOTAL_MATCH.total_match(list1, list2);
        assertEquals(list1, result, "First list has fewer total characters.");
    }

    @Test
    public void testExample4() {
        List<String> list1 = Arrays.asList("hi", "admin");      // length: 2 + 5 = 7
        List<String> list2 = Arrays.asList("hI", "hi", "hi");   // length: 2 + 2 + 2 = 6
        List<String> result = TOTAL_MATCH.total_match(list1, list2);
        assertEquals(list2, result, "Second list has fewer total characters.");
    }

    @Test
    public void testExample5() {
        List<String> list1 = Arrays.asList("4");                     // length: 1
        List<String> list2 = Arrays.asList("1", "2", "3", "4", "5"); // length: 1 + 1 + 1 + 1 + 1 = 5
        List<String> result = TOTAL_MATCH.total_match(list1, list2);
        assertEquals(list1, result, "First list has fewer total characters.");
    }

    @Test
    public void testSameNumberOfCharsReturnsFirstList() {
        List<String> list1 = Arrays.asList("abc", "def"); // length: 3 + 3 = 6
        List<String> list2 = Arrays.asList("abcdef");     // length: 6
        List<String> result = TOTAL_MATCH.total_match(list1, list2);
        assertEquals(list1, result, "When both lists have the same total number of characters, the first list should be returned.");
    }

    @Test
    public void testOneEmptyList() {
        List<String> list1 = Collections.emptyList();     // length: 0
        List<String> list2 = Arrays.asList("a", "b");     // length: 2
        List<String> result = TOTAL_MATCH.total_match(list1, list2);
        assertEquals(list1, result, "First list is empty (0 chars), so it should be returned.");
    }
}
package humaneval;

import humaneval.correct.TOTAL_MATCH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

public class TOTAL_MATCHTest {

    @Test
    public void testTotalMatchWithEmptyLists() {
        List<String> list1 = Arrays.asList();
        List<String> list2 = Arrays.asList();
        List<String> expected = Arrays.asList();
        assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
    }

    @Test
    public void testTotalMatchWithEqualLengthLists() {
        // "hi" + "admin" = 2 + 5 = 7 chars
        // "hI" + "Hi" = 2 + 2 = 4 chars? Wait, prompt example:
        // total_match(['hi', 'admin'], ['hI', 'Hi']) ➞ ['hI', 'Hi']
        // Let's check lengths: "hi"(2) + "admin"(5) = 7. "hI"(2) + "Hi"(2) = 4.
        // Wait, why did the example return ['hI', 'Hi']? Because 4 < 7.
        // Let's test truly equal total character lengths to kill the ConditionalsBoundaryMutator (`l1 <= l2` vs `l1 < l2`).
        // If `l1 == l2`, the method should return `list1` because of `l1 <= l2`.
        List<String> list1 = Arrays.asList("abc"); // 3
        List<String> list2 = Arrays.asList("xyz"); // 3
        List<String> expected = Arrays.asList("abc"); // Should return the first list when equal
        assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
    }

    @Test
    public void testTotalMatchExampleFromPromptEqualOrFirst() {
        List<String> list1 = Arrays.asList("hi", "admin");
        List<String> list2 = Arrays.asList("hI", "Hi");
        // 'hi', 'admin' -> 7 chars; 'hI', 'Hi' -> 4 chars. Second list is smaller.
        List<String> expected = Arrays.asList("hI", "Hi");
        assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
    }

    @Test
    public void testTotalMatchWithUnequalLengthLists() {
        List<String> list1 = Arrays.asList("hi", "admin");
        List<String> list2 = Arrays.asList("hi", "hi", "admin", "project");
        List<String> expected = Arrays.asList("hi", "admin");
        assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
    }

    @Test
    public void testTotalMatchWithLongerFirstList() {
        List<String> list1 = Arrays.asList("hi", "admin", "project");
        List<String> list2 = Arrays.asList("hI", "hi");
        List<String> expected = Arrays.asList("hI", "hi");
        assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
    }

    @Test
    public void testTotalMatchWithLongerSecondList() {
        List<String> list1 = Arrays.asList("hi", "admin");
        List<String> list2 = Arrays.asList("hI", "hi", "admin", "project");
        List<String> expected = Arrays.asList("hi", "admin");
        assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
    }

    @Test
    public void testTotalMatchWithSingleElementLists() {
        List<String> list1 = Arrays.asList("4");
        List<String> list2 = Arrays.asList("1", "2", "3", "4", "5");
        List<String> expected = Arrays.asList("4");
        assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
    }
}
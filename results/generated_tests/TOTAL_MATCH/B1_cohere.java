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
        List<String> list1 = Arrays.asList("hi", "admin");
        List<String> list2 = Arrays.asList("hI", "Hi");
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
        List<String> list2 = Arrays.asList("1", "2", "3", "5");
        List<String> expected = Arrays.asList("4");
        assertEquals(expected, TOTAL_MATCH.total_match(list1, list2));
    }
}
package humaneval;

import humaneval.correct.SORTED_LIST_SUM;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class SORTED_LIST_SUMTest {

    @Test
    public void testExample1() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("aa", "a", "aaa"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("aa"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample2() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("ab", "a", "aaa", "cd"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("ab", "cd"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testAllOddLengths() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("a", "abc", "abcde"));
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyList() {
        ArrayList<String> input = new ArrayList<>();
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testAlphabeticalSortingForSameLength() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("dc", "ab", "ba"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("ab", "ba", "dc"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testMultipleLengthsAndAlphabetical() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("bb", "a", "aaaa", "cc", "aaa", "dd"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("bb", "cc", "dd", "aaaa"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testDuplicatesHandling() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("ab", "ab", "cd", "a"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("ab", "ab", "cd"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }
}
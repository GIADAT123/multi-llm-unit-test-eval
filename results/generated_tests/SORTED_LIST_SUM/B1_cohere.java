package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import humaneval.correct.SORTED_LIST_SUM;

public class SORTED_LIST_SUMTest {

    @Test
    public void testSortedListSum() {
        // Normal case
        ArrayList<String> input = new ArrayList<>(Arrays.asList("aa", "a", "aaa"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("aa"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testMultipleWords() {
        // Multiple words with odd and even lengths
        ArrayList<String> input = new ArrayList<>(Arrays.asList("ab", "a", "aaa", "cd"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("ab", "cd"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyList() {
        // Empty list
        ArrayList<String> input = new ArrayList<>();
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testNullList() {
        // Null list
        ArrayList<String> input = null;
        ArrayList<String> expected = null;
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleWord() {
        // Single word
        ArrayList<String> input = new ArrayList<>(Arrays.asList("abc"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("abc"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testDuplicateWords() {
        // Duplicate words
        ArrayList<String> input = new ArrayList<>(Arrays.asList("aa", "bb", "aa", "cc"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("aa", "bb", "cc"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }
}
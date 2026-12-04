package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        // Null list should throw NullPointerException based on implementation
        ArrayList<String> input = null;
        assertThrows(NullPointerException.class, () -> {
            SORTED_LIST_SUM.sorted_list_sum(input);
        });
    }

    @Test
    public void testSingleWord() {
        // Single word with odd length should be filtered out
        ArrayList<String> input = new ArrayList<>(Arrays.asList("abc"));
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testDuplicateWords() {
        // Duplicate words should be preserved (the method doesn't remove duplicates)
        ArrayList<String> input = new ArrayList<>(Arrays.asList("aa", "bb", "aa", "cc"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("aa", "aa", "bb", "cc"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testDifferentLengthsAndAlphabeticalSorting() {
        // Words of different lengths and same lengths sorted alphabetically
        ArrayList<String> input = new ArrayList<>(Arrays.asList("dd", "bb", "cc", "aaaa"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("bb", "cc", "dd", "aaaa"));
        ArrayList<String> actual = SORTED_LIST_SUM.sorted_list_sum(input);
        assertEquals(expected, actual);
    }
}
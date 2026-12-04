package humaneval;

import humaneval.correct.FILTER_BY_SUBSTRING;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FILTER_BY_SUBSTRINGTest {

    @Test
    public void testNormalCase() {
        List<String> input = Arrays.asList("apple", "banana", "apricot", "grape");
        String substring = "ap";
        List<String> expected = Arrays.asList("apple", "apricot", "grape");
        
        List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
        
        assertEquals(expected, result);
    }

    @Test
    public void testNoMatchesFound() {
        List<String> input = Arrays.asList("dog", "cat", "bird");
        String substring = "fish";
        List<String> expected = Collections.emptyList();
        
        List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
        
        assertEquals(expected, result);
    }

    @Test
    public void testEmptyInputList() {
        List<String> input = Collections.emptyList();
        String substring = "test";
        List<String> expected = Collections.emptyList();
        
        List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
        
        assertEquals(expected, result);
    }

    @Test
    public void testEmptySubstring() {
        List<String> input = Arrays.asList("hello", "world", "");
        String substring = "";
        List<String> expected = Arrays.asList("hello", "world", "");
        
        List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
        
        assertEquals(expected, result);
    }

    @Test
    public void testExactMatch() {
        List<String> input = Arrays.asList("exact", "exactly", "preexact");
        String substring = "exact";
        List<String> expected = Arrays.asList("exact", "exactly", "preexact");
        
        List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
        
        assertEquals(expected, result);
    }

    @Test
    public void testCaseSensitivity() {
        List<String> input = Arrays.asList("Apple", "apple", "APPLE");
        String substring = "apple";
        List<String> expected = Collections.singletonList("apple");
        
        List<String> result = FILTER_BY_SUBSTRING.filter_by_substring(input, substring);
        
        assertEquals(expected, result);
    }
}
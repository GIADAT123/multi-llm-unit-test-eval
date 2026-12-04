package humaneval;

import humaneval.correct.FILTER_BY_PREFIX;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FILTER_BY_PREFIXTest {

    @Test
    public void testNormalCase() {
        List<String> input = Arrays.asList("abc", "bcd", "cde", "array", "apple");
        String prefix = "a";
        List<String> expected = Arrays.asList("abc", "array", "apple");
        
        List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
        
        assertEquals(expected, actual);
    }

    @Test
    public void testNoMatches() {
        List<String> input = Arrays.asList("dog", "cat", "bird");
        String prefix = "z";
        List<String> expected = Collections.emptyList();
        
        List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
        
        assertEquals(expected, actual);
    }

    @Test
    public void testAllMatch() {
        List<String> input = Arrays.asList("prefix_one", "prefix_two", "prefix_three");
        String prefix = "prefix";
        List<String> expected = Arrays.asList("prefix_one", "prefix_two", "prefix_three");
        
        List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
        
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyListInput() {
        List<String> input = Collections.emptyList();
        String prefix = "test";
        List<String> expected = Collections.emptyList();
        
        List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
        
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyPrefix() {
        List<String> input = Arrays.asList("apple", "banana", "cherry");
        String prefix = "";
        List<String> expected = Arrays.asList("apple", "banana", "cherry");
        
        List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
        
        assertEquals(expected, actual);
    }

    @Test
    public void testExactMatchPrefix() {
        List<String> input = Arrays.asList("test", "testing", "tester", "other");
        String prefix = "test";
        List<String> expected = Arrays.asList("test", "testing", "tester");
        
        List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
        
        assertEquals(expected, actual);
    }

    @Test
    public void testCaseSensitivity() {
        List<String> input = Arrays.asList("Apple", "apricot", "banana");
        String prefix = "a";
        List<String> expected = Arrays.asList("apricot");
        
        List<String> actual = FILTER_BY_PREFIX.filter_by_prefix(input, prefix);
        
        assertEquals(expected, actual);
    }
}
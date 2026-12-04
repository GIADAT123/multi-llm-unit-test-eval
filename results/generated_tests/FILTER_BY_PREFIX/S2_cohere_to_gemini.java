package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.FILTER_BY_PREFIX;

public class FILTER_BY_PREFIXTest {

    @Test
    public void testFilterByPrefixNormalCase() {
        List<String> input = new ArrayList<>();
        input.add("apple");
        input.add("apricot");
        input.add("banana");
        input.add("cherry");
        input.add("date");

        List<String> expected = new ArrayList<>();
        expected.add("apple");
        expected.add("apricot");

        List<String> result = FILTER_BY_PREFIX.filter_by_prefix(input, "ap");
        assertEquals(expected, result);
    }

    @Test
    public void testFilterByPrefixBoundaryValues() {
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
    public void testFilterByPrefixEdgeCase() {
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
    public void testFilterByPrefixEmptyInput() {
        List<String> input = new ArrayList<>();
        List<String> expected = new ArrayList<>();

        List<String> result = FILTER_BY_PREFIX.filter_by_prefix(input, "any_prefix");
        assertEquals(expected, result);
    }

    @Test
    public void testFilterByPrefixNullInput() {
        assertThrows(NullPointerException.class, () -> {
            FILTER_BY_PREFIX.filter_by_prefix(null, "prefix");
        });
    }

    @Test
    public void testFilterByPrefixNullPrefix() {
        List<String> input = new ArrayList<>();
        input.add("apple");
        input.add("banana");

        assertThrows(NullPointerException.class, () -> {
            FILTER_BY_PREFIX.filter_by_prefix(input, null);
        });
    }
}
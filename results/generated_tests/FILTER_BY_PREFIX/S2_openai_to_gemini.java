package humaneval;

import humaneval.correct.FILTER_BY_PREFIX;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FILTER_BY_PREFIXTest {

    @Test
    void filtersStringsStartingWithPrefix() {
        List<String> strings = Arrays.asList("apple", "apricot", "banana", "application", "pear");

        assertEquals(
                Arrays.asList("apple", "apricot", "application"),
                FILTER_BY_PREFIX.filter_by_prefix(strings, "ap")
        );
    }

    @Test
    void preservesInputOrderAndDuplicateMatches() {
        List<String> strings = Arrays.asList("cat", "car", "cat", "cart", "dog");

        assertEquals(
                Arrays.asList("cat", "car", "cat", "cart"),
                FILTER_BY_PREFIX.filter_by_prefix(strings, "ca")
        );
    }

    @Test
    void emptyPrefixMatchesEveryString() {
        List<String> strings = Arrays.asList("", "alpha", "beta");

        assertEquals(strings, FILTER_BY_PREFIX.filter_by_prefix(strings, ""));
    }

    @Test
    void prefixMustMatchFromTheBeginningAndIsCaseSensitive() {
        List<String> strings = Arrays.asList("Alpha", "alphabet", "xAlpha", "alpha");

        assertEquals(
                Arrays.asList("alphabet", "alpha"),
                FILTER_BY_PREFIX.filter_by_prefix(strings, "alpha")
        );
    }

    @Test
    void returnsEmptyListWhenNoStringsMatch() {
        assertEquals(
                Collections.emptyList(),
                FILTER_BY_PREFIX.filter_by_prefix(Arrays.asList("red", "green", "blue"), "z")
        );
    }

    @Test
    void returnsEmptyListForEmptyInput() {
        assertEquals(
                Collections.emptyList(),
                FILTER_BY_PREFIX.filter_by_prefix(Collections.emptyList(), "prefix")
        );
    }

    @Test
    void matchesStringEqualToPrefix() {
        assertEquals(
                Arrays.asList("prefix", "prefixes"),
                FILTER_BY_PREFIX.filter_by_prefix(Arrays.asList("prefix", "prefixes", "pre"), "prefix")
        );
    }

    @Test
    void doesNotModifyInputList() {
        List<String> strings = Arrays.asList("one", "only", "two");
        List<String> original = Arrays.asList("one", "only", "two");

        FILTER_BY_PREFIX.filter_by_prefix(strings, "on");

        assertEquals(original, strings);
    }

    @Test
    void nullInputListThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> FILTER_BY_PREFIX.filter_by_prefix(null, "prefix")
        );
    }

    @Test
    void nullPrefixThrowsNullPointerExceptionForNonEmptyInput() {
        assertThrows(
                NullPointerException.class,
                () -> FILTER_BY_PREFIX.filter_by_prefix(Collections.singletonList("value"), null)
        );
    }

    @Test
    void nullElementThrowsNullPointerException() {
        List<String> strings = Arrays.asList("value", null);

        assertThrows(
                NullPointerException.class,
                () -> FILTER_BY_PREFIX.filter_by_prefix(strings, "v")
        );
    }
}
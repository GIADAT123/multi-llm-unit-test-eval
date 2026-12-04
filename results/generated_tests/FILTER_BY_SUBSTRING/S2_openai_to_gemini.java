package humaneval;

import humaneval.correct.FILTER_BY_SUBSTRING;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FILTER_BY_SUBSTRINGTest {

    @Test
    void filtersStringsContainingSubstringAndPreservesOrder() {
        List<String> input = Arrays.asList(
                "apple", "banana", "pineapple", "grape", "apple pie"
        );

        assertEquals(
                Arrays.asList("apple", "pineapple", "apple pie"),
                FILTER_BY_SUBSTRING.filter_by_substring(input, "apple")
        );
    }

    @Test
    void returnsEmptyListWhenNoStringsContainSubstring() {
        assertEquals(
                Collections.emptyList(),
                FILTER_BY_SUBSTRING.filter_by_substring(
                        Arrays.asList("cat", "dog", "bird"), "fish"
                )
        );
    }

    @Test
    void returnsAllStringsWhenAllContainSubstring() {
        assertEquals(
                Arrays.asList("abc", "bca", "cab"),
                FILTER_BY_SUBSTRING.filter_by_substring(
                        Arrays.asList("abc", "bca", "cab"), "a"
                )
        );
    }

    @Test
    void emptyInputReturnsEmptyList() {
        assertEquals(
                Collections.emptyList(),
                FILTER_BY_SUBSTRING.filter_by_substring(
                        Collections.emptyList(), "anything"
                )
        );
    }

    @Test
    void emptySubstringMatchesEveryNonNullString() {
        assertEquals(
                Arrays.asList("", "cat", " "),
                FILTER_BY_SUBSTRING.filter_by_substring(
                        Arrays.asList("", "cat", " "), ""
                )
        );
    }

    @Test
    void matchingIsCaseSensitive() {
        assertEquals(
                Collections.singletonList("Apple"),
                FILTER_BY_SUBSTRING.filter_by_substring(
                        Arrays.asList("Apple", "apple", "Pineapple"), "Apple"
                )
        );
    }

    @Test
    void substringMustMatchContiguously() {
        // "a-b-c-d" contains "b-c" contiguously ("a-[b-c]-d"), so it is expected to be matched.
        assertEquals(
                Arrays.asList("ab-cd", "a-b-c-d"),
                FILTER_BY_SUBSTRING.filter_by_substring(
                        Arrays.asList("abcd", "ab-cd", "a-b-c-d"), "b-c"
                )
        );
    }

    @Test
    void doesNotModifyInputList() {
        List<String> input = Arrays.asList("red", "green", "blue");
        List<String> original = Arrays.asList("red", "green", "blue");

        FILTER_BY_SUBSTRING.filter_by_substring(input, "e");

        assertEquals(original, input);
    }

    @Test
    void nullInputListThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> FILTER_BY_SUBSTRING.filter_by_substring(null, "a")
        );
    }

    @Test
    void nullSubstringThrowsNullPointerExceptionWhenInputContainsString() {
        assertThrows(
                NullPointerException.class,
                () -> FILTER_BY_SUBSTRING.filter_by_substring(
                        Collections.singletonList("text"), null
                )
        );
    }

    @Test
    void nullElementThrowsNullPointerException() {
        List<String> input = Arrays.asList("text", null);

        assertThrows(
                NullPointerException.class,
                () -> FILTER_BY_SUBSTRING.filter_by_substring(input, "t")
        );
    }
}
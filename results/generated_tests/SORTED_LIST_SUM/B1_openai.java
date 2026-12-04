package humaneval;

import humaneval.correct.SORTED_LIST_SUM;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class SORTED_LIST_SUMTest {

    @Test
    void removesOddLengthStringsAndSortsByLengthThenAlphabetically() {
        ArrayList<String> input = new ArrayList<>(
                Arrays.asList("bbb", "zz", "a", "aa", "ab", "c", "b")
        );

        ArrayList<String> result = SORTED_LIST_SUM.sorted_list_sum(input);

        assertEquals(Arrays.asList("aa", "ab", "zz"), result);
    }

    @Test
    void handlesExampleCases() {
        assertEquals(
                Collections.singletonList("aa"),
                SORTED_LIST_SUM.sorted_list_sum(
                        new ArrayList<>(Arrays.asList("aa", "a", "aaa"))
                )
        );
        assertEquals(
                Arrays.asList("ab", "cd"),
                SORTED_LIST_SUM.sorted_list_sum(
                        new ArrayList<>(Arrays.asList("ab", "a", "aaa", "cd"))
                )
        );
    }

    @Test
    void keepsEvenLengthDuplicates() {
        ArrayList<String> input = new ArrayList<>(
                Arrays.asList("xy", "xy", "a", "zz", "xy")
        );

        assertEquals(
                Arrays.asList("xy", "xy", "xy", "zz"),
                SORTED_LIST_SUM.sorted_list_sum(input)
        );
    }

    @Test
    void sortsDifferentEvenLengthsByLengthFirst() {
        ArrayList<String> input = new ArrayList<>(
                Arrays.asList("bbbb", "zz", "aaaaaa", "aa", "cccc")
        );

        assertEquals(
                Arrays.asList("aa", "zz", "bbbb", "cccc", "aaaaaa"),
                SORTED_LIST_SUM.sorted_list_sum(input)
        );
    }

    @Test
    void returnsEmptyListForEmptyInput() {
        assertEquals(
                Collections.emptyList(),
                SORTED_LIST_SUM.sorted_list_sum(new ArrayList<>())
        );
    }

    @Test
    void returnsEmptyListWhenAllStringsHaveOddLengths() {
        assertEquals(
                Collections.emptyList(),
                SORTED_LIST_SUM.sorted_list_sum(
                        new ArrayList<>(Arrays.asList("a", "abc", "hello"))
                )
        );
    }

    @Test
    void handlesEmptyStringsAndEvenLengthStrings() {
        ArrayList<String> input = new ArrayList<>(
                Arrays.asList("bb", "", "a", "cc")
        );

        assertEquals(Arrays.asList("", "bb", "cc"),
                SORTED_LIST_SUM.sorted_list_sum(input));
    }

    @Test
    void doesNotModifyInputList() {
        ArrayList<String> input = new ArrayList<>(
                Arrays.asList("zz", "a", "bb")
        );
        ArrayList<String> original = new ArrayList<>(input);

        SORTED_LIST_SUM.sorted_list_sum(input);

        assertEquals(original, input);
    }

    @Test
    void nullInputIsNotSupported() {
        assertThrows(
                NullPointerException.class,
                () -> SORTED_LIST_SUM.sorted_list_sum(null)
        );
    }
}
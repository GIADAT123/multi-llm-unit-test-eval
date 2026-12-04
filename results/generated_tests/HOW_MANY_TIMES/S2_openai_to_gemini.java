package humaneval;

import humaneval.correct.HOW_MANY_TIMES;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HOW_MANY_TIMESTest {

    @Test
    void countsSingleAndMultipleOccurrences() {
        assertEquals(1, HOW_MANY_TIMES.how_many_times("hello", "ell"));
        // "ababab" contains "ab" at indices 0, 2, 4 -> 3 occurrences
        assertEquals(3, HOW_MANY_TIMES.how_many_times("ababab", "ab"));
    }

    @Test
    void countsOverlappingOccurrences() {
        // "aaaa" contains "aa" at indices 0, 1, 2 -> 3 occurrences
        assertEquals(3, HOW_MANY_TIMES.how_many_times("aaaa", "aa"));
        assertEquals(3, HOW_MANY_TIMES.how_many_times("banana", "ana"));
    }

    @Test
    void returnsZeroWhenSubstringIsAbsentOrTooLong() {
        assertEquals(0, HOW_MANY_TIMES.how_many_times("hello", "xyz"));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("hi", "hello"));
    }

    @Test
    void handlesBoundaryLengths() {
        assertEquals(1, HOW_MANY_TIMES.how_many_times("same", "same"));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("same", "sames"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("x", "x"));
    }

    @Test
    void handlesEmptyStrings() {
        // Based on the source implementation:
        // string.length() - substring.length() + 1 when string="" and substring="a" gives 0 - 1 + 1 = 0 iterations -> returns 0.
        // However, when string="abc" and substring="" -> 3 - 0 + 1 = 4 iterations, checking equals("") which is true each time -> returns 4.
        // When string="" and substring="" -> 0 - 0 + 1 = 1 iteration, checking equals("") -> returns 1.
        assertEquals(0, HOW_MANY_TIMES.how_many_times("", "a"));
        assertEquals(4, HOW_MANY_TIMES.how_many_times("abc", ""));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("", ""));
    }

    @Test
    void handlesNullInputsByThrowingNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> HOW_MANY_TIMES.how_many_times(null, "a"));
        assertThrows(NullPointerException.class,
                () -> HOW_MANY_TIMES.how_many_times("abc", null));
        assertThrows(NullPointerException.class,
                () -> HOW_MANY_TIMES.how_many_times(null, null));
    }
}
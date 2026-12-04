package humaneval;

import humaneval.correct.HOW_MANY_TIMES;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HOW_MANY_TIMESTest {

    @Test
    void countsSingleAndMultipleOccurrences() {
        assertEquals(1, HOW_MANY_TIMES.how_many_times("hello", "ell"));
        assertEquals(2, HOW_MANY_TIMES.how_many_times("ababab", "ab"));
    }

    @Test
    void countsOverlappingOccurrences() {
        assertEquals(2, HOW_MANY_TIMES.how_many_times("aaaa", "aa"));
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
        assertEquals(0, HOW_MANY_TIMES.how_many_times("", "a"));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("abc", ""));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("", ""));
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
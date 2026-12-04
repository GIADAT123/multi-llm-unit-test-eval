package humaneval;

import humaneval.correct.HOW_MANY_TIMES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HOW_MANY_TIMESTest {

    @Test
    public void testEmptyStringAndEmptySubstring() {
        // For string="" and substring="", loop runs for i=0: "".substring(0,0) equals "", so times = 1
        assertEquals(1, HOW_MANY_TIMES.how_many_times("", ""));
    }

    @Test
    public void testNonEmptyStringAndEmptySubstring() {
        // string.length() (3) - substring.length() (0) + 1 = 4 iterations, each matches ""
        assertEquals(4, HOW_MANY_TIMES.how_many_times("abc", ""));
    }

    @Test
    public void testEmptyStringAndNonEmptySubstring() {
        assertEquals(0, HOW_MANY_TIMES.how_many_times("", "a"));
    }

    @Test
    public void testNoOccurrences() {
        assertEquals(0, HOW_MANY_TIMES.how_many_times("abcde", "x"));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("abc", "abcd"));
    }

    @Test
    public void testSingleOccurrence() {
        assertEquals(1, HOW_MANY_TIMES.how_many_times("abcde", "cde"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("abcde", "abc"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("abcde", "bcd"));
    }

    @Test
    public void testMultipleOccurrencesNonOverlapping() {
        // For "ababab" and "ab", the loop checks:
        // i=0: "ab" (match, 1)
        // i=1: "ba" (no match)
        // i=2: "ab" (match, 2)
        // i=3: "ba" (no match)
        // i=4: "ab" (match, 3)
        // Total expected by this specific implementation is 3 because it checks every starting index (overlapping behavior).
        assertEquals(3, HOW_MANY_TIMES.how_many_times("ababab", "ab"));
        assertEquals(3, HOW_MANY_TIMES.how_many_times("testtesttest", "test"));
    }

    @Test
    public void testMultipleOccurrencesOverlapping() {
        // The implementation checks every starting index:
        // i=0: "aaa".substring(0,2) -> "aa" (match)
        // i=1: "aaa".substring(1,3) -> "aa" (match)
        assertEquals(2, HOW_MANY_TIMES.how_many_times("aaa", "aa"));
        assertEquals(3, HOW_MANY_TIMES.how_many_times("aaaa", "aa"));
    }

    @Test
    public void testExactMatch() {
        assertEquals(1, HOW_MANY_TIMES.how_many_times("hello", "hello"));
    }

    @Test
    public void testCaseSensitivity() {
        assertEquals(0, HOW_MANY_TIMES.how_many_times("Hello", "hello"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("Hello hello", "hello"));
    }
}
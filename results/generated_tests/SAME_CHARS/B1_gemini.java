package humaneval;

import humaneval.correct.SAME_CHARS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SAME_CHARSTest {

    @Test
    public void testSameCharsExample1() {
        assertTrue(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddeddabc"));
    }

    @Test
    public void testSameCharsExample2() {
        assertTrue(SAME_CHARS.same_chars("abcd", "dddddddabc"));
    }

    @Test
    public void testSameCharsExample3() {
        assertTrue(SAME_CHARS.same_chars("dddddddabc", "abcd"));
    }

    @Test
    public void testSameCharsExample4() {
        assertFalse(SAME_CHARS.same_chars("eabcd", "dddddddabc"));
    }

    @Test
    public void testSameCharsExample5() {
        assertFalse(SAME_CHARS.same_chars("abcd", "dddddddabce"));
    }

    @Test
    public void testSameCharsEmptyStrings() {
        assertTrue(SAME_CHARS.same_chars("", ""));
    }

    @Test
    public void testSameCharsOneEmptyString() {
        assertFalse(SAME_CHARS.same_chars("abc", ""));
        assertFalse(SAME_CHARS.same_chars("", "abc"));
    }

    @Test
    public void testSameCharsIdenticalStrings() {
        assertTrue(SAME_CHARS.same_chars("hello", "hello"));
        assertTrue(SAME_CHARS.same_chars("hello", "hhheeellllooo"));
    }

    @Test
    public void testSameCharsDisjointSets() {
        assertFalse(SAME_CHARS.same_chars("abc", "xyz"));
    }
}
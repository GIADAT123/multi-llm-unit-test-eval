package humaneval;

import humaneval.correct.SAME_CHARS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SAME_CHARSTest {

    @Test
    void matchesDocumentedExamples() {
        assertTrue(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddeddabc"));
        assertTrue(SAME_CHARS.same_chars("abcd", "dddddddabc"));
        assertTrue(SAME_CHARS.same_chars("dddddddabc", "abcd"));
        assertFalse(SAME_CHARS.same_chars("eabcd", "dddddddabc"));
        assertFalse(SAME_CHARS.same_chars("abcd", "dddddddabce"));
        assertFalse(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddddabc"));
    }

    @Test
    void ignoresCharacterCountsAndOrder() {
        assertTrue(SAME_CHARS.same_chars("aabcc", "cbac"));
        assertTrue(SAME_CHARS.same_chars("xyz", "zyxxyz"));
        assertFalse(SAME_CHARS.same_chars("aab", "abbc"));
    }

    @Test
    void handlesEmptyStrings() {
        assertTrue(SAME_CHARS.same_chars("", ""));
        assertFalse(SAME_CHARS.same_chars("", "a"));
        assertFalse(SAME_CHARS.same_chars("a", ""));
    }

    @Test
    void treatsWhitespaceAndCaseAsCharacters() {
        assertTrue(SAME_CHARS.same_chars("a b", " ba "));
        assertFalse(SAME_CHARS.same_chars("A", "a"));
        assertTrue(SAME_CHARS.same_chars(" \t", "\t "));
    }

    @Test
    void handlesDigitsAndPunctuationAsCharacters() {
        assertTrue(SAME_CHARS.same_chars("a1!?", "?!1a"));
        assertFalse(SAME_CHARS.same_chars("a1", "a2"));
    }

    @Test
    void nullInputsAreNotSupported() {
        assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars(null, ""));
        assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars("", null));
        assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars(null, null));
    }
}
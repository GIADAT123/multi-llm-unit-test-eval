package humaneval;

import humaneval.correct.STRLEN;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class STRLENTest {

    @Test
    void returnsLengthForTypicalStrings() {
        assertEquals(5, STRLEN.strlen("hello"));
        assertEquals(11, STRLEN.strlen("hello world"));
    }

    @Test
    void returnsZeroForEmptyString() {
        assertEquals(0, STRLEN.strlen(""));
    }

    @Test
    void countsWhitespaceAndPunctuation() {
        assertEquals(4, STRLEN.strlen(" a! "));
    }

    @Test
    void countsUnicodeByJavaStringLength() {
        assertEquals(2, STRLEN.strlen("é🙂"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> STRLEN.strlen(null));
    }
}
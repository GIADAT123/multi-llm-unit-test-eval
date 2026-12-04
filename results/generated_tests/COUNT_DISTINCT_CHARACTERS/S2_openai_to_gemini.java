package humaneval;

import humaneval.correct.COUNT_DISTINCT_CHARACTERS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class COUNT_DISTINCT_CHARACTERSTest {

    @Test
    void countsDistinctCharactersCaseInsensitively() {
        assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("AaBbCc"));
        assertEquals(4, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("Hello"));
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aAaA"));
    }

    @Test
    void countsRepeatedAndMixedCharacters() {
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("xxxxx"));
        assertEquals(5, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("abcde"));
        assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a!A?"));
    }

    @Test
    void handlesEmptyAndWhitespaceStrings() {
        assertEquals(0, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(""));
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(" "));
        assertEquals(2, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(" \t "));
    }

    @Test
    void handlesPunctuationAndUnicodeCharacters() {
        // "!?!!" contains two distinct characters: '!' and '?'
        assertEquals(2, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("!?!!"));
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("Éé"));
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("🙂🙂"));
    }

    @Test
    void handlesNullInputByThrowingNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> COUNT_DISTINCT_CHARACTERS.count_distinct_characters(null));
    }
}
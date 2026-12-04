package humaneval;

import humaneval.correct.ANTI_SHUFFLE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ANTI_SHUFFLETest {

    @Test
    void sortsCharactersWithinSingleWord() {
        assertEquals("Hi", ANTI_SHUFFLE.anti_shuffle("Hi"));
        assertEquals("ehllo", ANTI_SHUFFLE.anti_shuffle("hello"));
        assertEquals("aabc", ANTI_SHUFFLE.anti_shuffle("caba"));
    }

    @Test
    void preservesWordOrderAndSortsEachWordByAsciiValue() {
        assertEquals("Hello !!!Wdlor",
                ANTI_SHUFFLE.anti_shuffle("Hello World!!!"));
        assertEquals("aet bcd",
                ANTI_SHUFFLE.anti_shuffle("tea dcb"));
    }

    @Test
    void preservesPunctuationAndSortsItAlongsideLetters() {
        assertEquals("!a?b", ANTI_SHUFFLE.anti_shuffle("b?a!"));
        assertEquals("!!!Wdlor", ANTI_SHUFFLE.anti_shuffle("World!!!"));
    }

    @Test
    void handlesSingleCharacterAndEmptyWords() {
        assertEquals("x", ANTI_SHUFFLE.anti_shuffle("x"));
        assertEquals("a  b", ANTI_SHUFFLE.anti_shuffle("b  a"));
        assertEquals("", ANTI_SHUFFLE.anti_shuffle(""));
    }

    @Test
    void preservesLeadingAndTrailingSpaces() {
        assertEquals(" a", ANTI_SHUFFLE.anti_shuffle(" a"));
        assertEquals("a ", ANTI_SHUFFLE.anti_shuffle("a "));
        assertEquals("  ", ANTI_SHUFFLE.anti_shuffle("  "));
    }

    @Test
    void handlesDigitsAndSymbolsAccordingToAsciiOrder() {
        assertEquals("!19abc", ANTI_SHUFFLE.anti_shuffle("c9!1ba"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> ANTI_SHUFFLE.anti_shuffle(null));
    }
}
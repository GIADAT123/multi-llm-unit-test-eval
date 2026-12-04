package humaneval;

import humaneval.correct.ENCODE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ENCODETest {

    @Test
    void swapsCaseAndAdvancesVowelsAsInExamples() {
        assertEquals("TGST", ENCODE.encode("test"));
        assertEquals("tHKS KS C MGSSCGG", ENCODE.encode("This is a message"));
    }

    @Test
    void transformsEveryVowelInBothCases() {
        assertEquals("cEfIoU", ENCODE.encode("aAeEiI"));
        assertEquals("uU", ENCODE.encode("oO"));
    }

    @Test
    void swapsCaseOfConsonants() {
        assertEquals("bCdFgHjKlMnPqRsTvWxYz", ENCODE.encode("BcDfGhJkLmNpQrStVwXyZ"));
    }

    @Test
    void handlesSingleCharactersAndAlphabetBoundaries() {
        assertEquals("c", ENCODE.encode("a"));
        assertEquals("C", ENCODE.encode("A"));
        assertEquals("z", ENCODE.encode("Z"));
        assertEquals("Z", ENCODE.encode("z"));
    }

    @Test
    void preservesSpacesAndOtherNonLetterCharacters() {
        assertEquals("tHKS KS C MGSSCGG!", ENCODE.encode("This is a message!"));
        assertEquals("  ", ENCODE.encode("  "));
    }

    @Test
    void handlesEmptyString() {
        assertEquals("", ENCODE.encode(""));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> ENCODE.encode(null));
    }
}
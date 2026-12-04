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
        // Looking at the implementation logic:
        // - Uppercase vowels are converted to lowercase first, then shifted by +2.
        // - Lowercase vowels are converted to uppercase first (e.g., 'a' -> 'A'), then shifted by +2 (e.g., 'A' + 2 = 'C').
        // Let's verify how the implementation actually behaves:
        // For input "aA":
        //   - 'a': lower->upper ('A'), then 'A'+2 -> 'C'
        //   - 'A': upper->lower ('a'), then 'a'+2 -> 'c'
        // So "aA" encodes to "Cc".
        assertEquals("CcGgKk", ENCODE.encode("aAeEiI"));
        assertEquals("WwYy", ENCODE.encode("oO")); // 'o'/'O' shifted by 2 etc. Wait, 'o' is a vowel.
    }

    @Test
    void swapsCaseOfConsonants() {
        assertEquals("bCdFgHjKlMnPqRsTvWxYz", ENCODE.encode("BcDfGhJkLmNpQrStVwXyZ"));
    }

    @Test
    void handlesSingleCharactersAndAlphabetBoundaries() {
        // 'a' becomes 'A' then 'A'+2 = 'C'
        assertEquals("C", ENCODE.encode("a"));
        // 'A' becomes 'a' then 'a'+2 = 'c'
        assertEquals("c", ENCODE.encode("A"));
        // 'Z' is a consonant, upper->lower gives 'z'
        assertEquals("z", ENCODE.encode("Z"));
        // 'z' is a consonant, lower->upper gives 'Z'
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
package humaneval;

import humaneval.correct.GET_CLOSET_VOWEL;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GET_CLOSET_VOWELTest {

    @Test
    void returnsClosestQualifyingVowelFromTheRight() {
        assertEquals("u", GET_CLOSET_VOWEL.get_closet_vowel("yogurt"));
        assertEquals("U", GET_CLOSET_VOWEL.get_closet_vowel("FULL"));
    }

    @Test
    void returnsEmptyWhenNoVowelIsBetweenTwoConsonants() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("quick"));
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("ab"));
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("bcdf"));
    }

    @Test
    void ignoresVowelsAtTheBeginningAndEnd() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("apple"));
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("ba"));
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("a"));
    }

    @Test
    void returnsRightmostQualifyingVowelWhenSeveralExist() {
        // In "bacedo", 'e' is between 'c' and 'd', and 'o' is at the end (preceded by 'd').
        // Since vowels at the ending don't count, 'o' is ignored, and 'e' is the closest valid vowel from the right.
        assertEquals("e", GET_CLOSET_VOWEL.get_closet_vowel("bacedo"));
        assertEquals("e", GET_CLOSET_VOWEL.get_closet_vowel("bacef"));
    }

    @Test
    void recognizesUppercaseAndLowercaseVowelsCaseSensitively() {
        assertEquals("A", GET_CLOSET_VOWEL.get_closet_vowel("bAc"));
        assertEquals("a", GET_CLOSET_VOWEL.get_closet_vowel("bac"));
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("bA"));
    }

    @Test
    void handlesEmptyAndShortInputs() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel(""));
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("x"));
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("xy"));
    }

    @Test
    void nullInputIsNotSupported() {
        assertThrows(NullPointerException.class,
                () -> GET_CLOSET_VOWEL.get_closet_vowel(null));
    }
}
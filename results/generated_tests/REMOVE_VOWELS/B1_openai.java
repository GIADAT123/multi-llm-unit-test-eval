package humaneval;

import humaneval.correct.REMOVE_VOWELS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class REMOVE_VOWELSTest {

    @Test
    void removesLowercaseVowels() {
        assertEquals("bcdf", REMOVE_VOWELS.remove_vowels("abcdef"));
        assertEquals("", REMOVE_VOWELS.remove_vowels("aaaaa"));
        assertEquals("zbcd", REMOVE_VOWELS.remove_vowels("zbcd"));
    }

    @Test
    void removesUppercaseAndMixedCaseVowels() {
        assertEquals("B", REMOVE_VOWELS.remove_vowels("aaBAA"));
        assertEquals("Hll, Wrld!", REMOVE_VOWELS.remove_vowels("Hello, World!"));
    }

    @Test
    void preservesNonVowelCharactersAndWhitespace() {
        assertEquals("bcdf\nghjklm", REMOVE_VOWELS.remove_vowels("abcdef\nghijklm"));
        assertEquals("123 !@#\t\n", REMOVE_VOWELS.remove_vowels("123 !@#\t\n"));
    }

    @Test
    void handlesEmptyString() {
        assertEquals("", REMOVE_VOWELS.remove_vowels(""));
    }

    @Test
    void handlesStringsWithNoVowelsOrOnlyVowels() {
        assertEquals("rhythm", REMOVE_VOWELS.remove_vowels("rhythm"));
        assertEquals("", REMOVE_VOWELS.remove_vowels("AEIOUaeiou"));
    }

    @Test
    void handlesNullInput() {
        assertThrows(NullPointerException.class, () -> REMOVE_VOWELS.remove_vowels(null));
    }
}
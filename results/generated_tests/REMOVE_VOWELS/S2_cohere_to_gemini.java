package humaneval;

import humaneval.correct.REMOVE_VOWELS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class REMOVE_VOWELSTest {

    @Test
    public void testRemoveVowels() {
        assertEquals("", REMOVE_VOWELS.remove_vowels(""));
        assertEquals("bcdf\nghjklm", REMOVE_VOWELS.remove_vowels("abcdef\nghijklm"));
        assertEquals("bcdf", REMOVE_VOWELS.remove_vowels("abcdef"));
        assertEquals("", REMOVE_VOWELS.remove_vowels("aaaaa"));
        assertEquals("B", REMOVE_VOWELS.remove_vowels("aaBAA"));
        assertEquals("zbcd", REMOVE_VOWELS.remove_vowels("zbcd"));
    }
}
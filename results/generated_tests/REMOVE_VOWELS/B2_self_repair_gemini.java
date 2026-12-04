package humaneval;

import humaneval.correct.REMOVE_VOWELS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class REMOVE_VOWELSTest {

    @Test
    public void testEmptyString() {
        assertEquals("", REMOVE_VOWELS.remove_vowels(""));
    }

    @Test
    public void testStandardStringWithNewline() {
        assertEquals("bcdf\nghjklm", REMOVE_VOWELS.remove_vowels("abcdef\nghijklm"));
    }

    @Test
    public void testStandardString() {
        assertEquals("bcdf", REMOVE_VOWELS.remove_vowels("abcdef"));
    }

    @Test
    public void testAllVowelsLowercase() {
        assertEquals("", REMOVE_VOWELS.remove_vowels("aaaaa"));
    }

    @Test
    public void testMixedCaseVowels() {
        assertEquals("B", REMOVE_VOWELS.remove_vowels("aaBAA"));
    }

    @Test
    public void testNoVowels() {
        assertEquals("zbcd", REMOVE_VOWELS.remove_vowels("zbcd"));
    }

    @Test
    public void testAllVowelsMixedCase() {
        assertEquals("", REMOVE_VOWELS.remove_vowels("aEiOuAEIoU"));
    }
}
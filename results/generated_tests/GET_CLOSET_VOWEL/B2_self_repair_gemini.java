package humaneval;

import humaneval.correct.GET_CLOSET_VOWEL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GET_CLOSET_VOWELTest {

    @Test
    public void testExampleYogurt() {
        assertEquals("u", GET_CLOSET_VOWEL.get_closet_vowel("yogurt"));
    }

    @Test
    public void testExampleFull() {
        assertEquals("U", GET_CLOSET_VOWEL.get_closet_vowel("FULL"));
    }

    @Test
    public void testExampleQuick() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("quick"));
    }

    @Test
    public void testExampleAb() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("ab"));
    }

    @Test
    public void testShortString() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("a"));
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel(""));
        // Specifically targeting boundary length condition (length < 3, and testing length 2 and 3)
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("ab"));
        // Minimum length 3 where middle is vowel between consonants (e.g. "bab")
        assertEquals("a", GET_CLOSET_VOWEL.get_closet_vowel("bab"));
    }

    @Test
    public void testVowelAtStartAndEnd() {
        assertEquals("a", GET_CLOSET_VOWEL.get_closet_vowel("bacab"));
    }

    @Test
    public void testMultipleVowelsBetweenConsonantsRightSidePriority() {
        assertEquals("i", GET_CLOSET_VOWEL.get_closet_vowel("abecid"));
    }

    @Test
    public void testVowelAdjacentToAnotherVowel() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("aeiou"));
        assertEquals("e", GET_CLOSET_VOWEL.get_closet_vowel("breathes"));
    }

    @Test
    public void testCaseSensitivity() {
        assertEquals("E", GET_CLOSET_VOWEL.get_closet_vowel("bEt"));
    }
}
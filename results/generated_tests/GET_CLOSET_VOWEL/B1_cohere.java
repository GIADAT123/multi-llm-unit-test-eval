package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.GET_CLOSET_VOWEL;

public class GET_CLOSET_VOWELTest {

    @Test
    public void testGetClosestVowel_VowelBetweenConsonants() {
        assertEquals("u", GET_CLOSET_VOWEL.get_closet_vowel("yogurt"));
    }

    @Test
    public void testGetClosestVowel_CapitalizedVowel() {
        assertEquals("U", GET_CLOSET_VOWEL.get_closet_vowel("FULL"));
    }

    @Test
    public void testGetClosestVowel_NoVowelBetweenConsonants() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("quick"));
    }

    @Test
    public void testGetClosestVowel_ShortWord() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("ab"));
    }

    @Test
    public void testGetClosestVowel_VowelAtBeginning() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("apple"));
    }

    @Test
    public void testGetClosestVowel_VowelAtEnd() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("banana"));
    }

    @Test
    public void testGetClosestVowel_EmptyWord() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel(""));
    }

    @Test
    public void testGetClosestVowel_NullWord() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel(null));
    }
}
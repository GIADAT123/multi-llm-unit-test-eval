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
        // "banana" ends with 'a', which is a vowel at the end. 
        // According to the specification, vowels at the ending don't count, 
        // but 'a' at index 4 is preceded by 'n' and followed by 'a' (the last character).
        // Wait, let's analyze "banana": b(0) a(1) n(2) a(3) n(4) a(5).
        // Indices from right to left (length - 2 down to 1):
        // i = 4 ('n' - consonant)
        // i = 3 ('a'): preceded by n(2) [consonant] and followed by n(4) [consonant]. 
        // Therefore, 'a' at index 3 is between two consonants! It should return "a".
        // Let's test a word where the last vowel truly has no valid surrounding consonants or is at the end without proper framing:
        // "cba" -> ends with 'a', but length < 3 -> "".
        // "cbaa" -> ends with vowel.
        assertEquals("a", GET_CLOSET_VOWEL.get_closet_vowel("banana"));
    }

    @Test
    public void testGetClosestVowel_TrueVowelAtEndNotBetweenConsonants() {
        // "cab" -> length 3, c(0) a(1) b(2). 'a' is at index 1, preceded by 'c' (consonant) and followed by 'b' (consonant) -> returns "a".
        // What about a word where the last vowel is strictly at the end or has no consonant after it?
        // Like "cabo" -> 'o' is at the end, so i = length - 2 = 2 ('b', consonant), i = 1 ('a', vowel) -> preceded by 'c', followed by 'b' -> returns "a".
        // Let's test "acb" -> 'c' is at 1, 'b' at 2. No vowel.
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("acb"));
    }

    @Test
    public void testGetClosestVowel_EmptyWord() {
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel(""));
    }

    @Test
    public void testGetClosestVowel_MultipleVowelsFromRight() {
        // "abceefg" -> a(0) b(1) c(2) e(3) e(4) f(5) g(6).
        // i = 5 ('f', consonant)
        // i = 4 ('e'): preceded by e(3) [vowel] -> not between two consonants.
        // i = 3 ('e'): preceded by c(2) [consonant] and followed by e(4) [vowel] -> not between two consonants.
        // Let's test "abcefig" -> a b c e f i g -> e is between c and f (returns "e"), but we want closest from the right.
        // i = 5 ('i'): preceded by f and followed by g -> 'i' is at index 5, but loop starts at length-2 = 5? length=7, length-2=5.
        // Wait, word.length() - 2 for "abcefig": length = 7, i starts at 5 ('f' - consonant, so skipped).
        // i = 4 ('i' - vowel): preceded by 'f' (consonant) and followed by 'g' (consonant). Both are consonants! So it returns "i".
        assertEquals("i", GET_CLOSET_VOWEL.get_closet_vowel("abcefig"));
    }
}
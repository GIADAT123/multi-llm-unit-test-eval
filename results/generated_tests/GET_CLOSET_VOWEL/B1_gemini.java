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
    }

    @Test
    public void testVowelAtStartAndEnd() {
        // "apple" -> a (start, ignored), e (end, ignored), p p l are consonants
        // Let's check "abacaba" - vowels at index 1('a'), 3('a'), 5('a')
        // 'b' 'a' 'c' -> 'a' is between 'b' and 'c'
        assertEquals("a", GET_CLOSET_VOWEL.get_closet_vowel("bacab"));
    }

    @Test
    public void testMultipleVowelsBetweenConsonantsRightSidePriority() {
        // "abacaba" from right:
        // index 5: 'a' between 'b' and 'a' (wait, 'a' is a vowel)
        // Let's trace "rteiotr" -> 'e', 'i', 'o'
        // "rteiotr" -> length 7
        // i=5: 't' (cons), i=4: 'o' (vowel), i=3: 'i' (vowel) -> 'o' is between 't' and 'r' (both consonants)
        // Let's test a simpler one: "abecid" -> 'e' is between 'b' and 'c', 'i' is between 'c' and 'd'
        // From right: index 4 is 'i', between 'c' and 'd' (both consonants).
        assertEquals("i", GET_CLOSET_VOWEL.get_closet_vowel("abecid"));
    }

    @Test
    public void testVowelAdjacentToAnotherVowel() {
        // "aeiou" -> all vowels, none between two consonants
        assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("aeiou"));
        // "breathes" -> 'a' is between 'r' and 'e' (vowel, so invalid), 'e' is between 't' and 'h' (both consonants)
        assertEquals("e", GET_CLOSET_VOWEL.get_closet_vowel("breathes"));
    }

    @Test
    public void testCaseSensitivity() {
        // Uppercase and lowercase vowels
        assertEquals("E", GET_CLOSET_VOWEL.get_closet_vowel("bEt"));
    }
}
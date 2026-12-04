package humaneval;

import humaneval.correct.VOWELS_COUNT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VOWELS_COUNTTest {

    @Test
    public void testExample1() {
        // "abcde" -> 'a', 'e' are vowels = 2
        assertEquals(2, VOWELS_COUNT.vowels_count("abcde"));
    }

    @Test
    public void testExample2() {
        // "ACEDY" -> 'A', 'E' are vowels, and 'Y' is at the end = 3
        assertEquals(3, VOWELS_COUNT.vowels_count("ACEDY"));
    }

    @Test
    public void testLowercaseVowelsOnly() {
        assertEquals(5, VOWELS_COUNT.vowels_count("aeiou"));
    }

    @Test
    public void testUppercaseVowelsOnly() {
        assertEquals(5, VOWELS_COUNT.vowels_count("AEIOU"));
    }

    @Test
    public void testYAtEndLowercase() {
        // 'y' at the end counts as a vowel, 'a' counts as a vowel -> total 2
        assertEquals(2, VOWELS_COUNT.vowels_count("aby"));
    }

    @Test
    public void testYAtEndUppercase() {
        // 'Y' at the end counts as a vowel, 'A' counts as a vowel -> total 2
        assertEquals(2, VOWELS_COUNT.vowels_count("ABY"));
    }

    @Test
    public void testYInMiddleDoesNotCount() {
        // 'y' is in the middle, so it should not be counted as a vowel
        assertEquals(1, VOWELS_COUNT.vowels_count("ayb"));
    }

    @Test
    public void testNoVowels() {
        assertEquals(0, VOWELS_COUNT.vowels_count("bcdfgh"));
    }

    @Test
    public void testSingleVowel() {
        assertEquals(1, VOWELS_COUNT.vowels_count("a"));
    }

    @Test
    public void testSingleYAtEnd() {
        assertEquals(1, VOWELS_COUNT.vowels_count("y"));
    }

    @Test
    public void testSingleNonVowel() {
        assertEquals(0, VOWELS_COUNT.vowels_count("b"));
    }
}
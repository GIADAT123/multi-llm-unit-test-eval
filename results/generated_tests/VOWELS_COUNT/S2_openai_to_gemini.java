package humaneval;

import humaneval.correct.VOWELS_COUNT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VOWELS_COUNTTest {

    @Test
    void countsLowercaseVowels() {
        assertEquals(2, VOWELS_COUNT.vowels_count("abcde"));
        assertEquals(5, VOWELS_COUNT.vowels_count("aeiou"));
        assertEquals(0, VOWELS_COUNT.vowels_count("bcdfg"));
    }

    @Test
    void countsUppercaseVowels() {
        assertEquals(3, VOWELS_COUNT.vowels_count("ACEDY"));
        assertEquals(5, VOWELS_COUNT.vowels_count("AEIOU"));
    }

    @Test
    void countsYOnlyAtTheEnd() {
        assertEquals(1, VOWELS_COUNT.vowels_count("y"));
        assertEquals(1, VOWELS_COUNT.vowels_count("Y"));
        assertEquals(1, VOWELS_COUNT.vowels_count("by"));
        assertEquals(0, VOWELS_COUNT.vowels_count("yb"));
        assertEquals(2, VOWELS_COUNT.vowels_count("ay"));
        assertEquals(1, VOWELS_COUNT.vowels_count("Ya"));
    }

    @Test
    void countsRepeatedVowelsAndIgnoresConsonants() {
        // "aaaBBB" ends with 'B', so no terminal 'y' or 'Y'. Vowels are 'a', 'a', 'a' -> count is 3.
        assertEquals(3, VOWELS_COUNT.vowels_count("aaaBBB"));
        // "aaaBBBy" ends with 'y', so it counts 'a', 'a', 'a', and 'y' -> count is 4.
        assertEquals(4, VOWELS_COUNT.vowels_count("aaaBBBy"));
        assertEquals(3, VOWELS_COUNT.vowels_count("aeiXYZ"));
        assertEquals(0, VOWELS_COUNT.vowels_count("rhythm"));
    }

    @Test
    void countsVowelsInSingleCharacterInputs() {
        assertEquals(1, VOWELS_COUNT.vowels_count("a"));
        assertEquals(1, VOWELS_COUNT.vowels_count("U"));
        assertEquals(0, VOWELS_COUNT.vowels_count("b"));
    }

    @Test
    void emptyStringIsOutsideTheSupportedInputDomain() {
        // The implementation accesses the final character, so an empty string throws.
        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> VOWELS_COUNT.vowels_count(""));
    }

    @Test
    void nullInputIsOutsideTheSupportedInputDomain() {
        assertThrows(NullPointerException.class,
                () -> VOWELS_COUNT.vowels_count(null));
    }
}
package humaneval;

import humaneval.correct.VOWELS_COUNT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VOWELS_COUNTTest {

    @Test
    void testVowelsCountNormalCase() {
        assertEquals(2, VOWELS_COUNT.vowels_count("abcde"));
    }

    @Test
    void testVowelsCountWithY() {
        assertEquals(3, VOWELS_COUNT.vowels_count("ACEDY"));
    }

    @Test
    void testVowelsCountBoundaryValues() {
        assertEquals(5, VOWELS_COUNT.vowels_count("aeiou"));
        assertEquals(5, VOWELS_COUNT.vowels_count("AEIOU"));
    }

    @Test
    void testVowelsCountEdgeCases() {
        assertEquals(0, VOWELS_COUNT.vowels_count(""));
        assertEquals(0, VOWELS_COUNT.vowels_count("bcdfghjklmnpqrstvwxyz"));
        assertEquals(1, VOWELS_COUNT.vowels_count("y"));
        assertEquals(1, VOWELS_COUNT.vowels_count("Y"));
    }

    @Test
    void testVowelsCountNullInput() {
        assertThrows(NullPointerException.class, () -> VOWELS_COUNT.vowels_count(null));
    }
}
package humaneval;

import humaneval.correct.COUNT_UPPER;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class COUNT_UPPERTest {

    @Test
    void countsUppercaseVowelsAtEvenIndices() {
        assertEquals(1, COUNT_UPPER.count_upper("aBCdEf"));
        assertEquals(0, COUNT_UPPER.count_upper("abcdefg"));
        assertEquals(0, COUNT_UPPER.count_upper("dBBE"));
        // String "AExIOu":
        // index 0: 'A' (uppercase vowel) -> count 1
        // index 2: 'x'
        // index 4: 'I' (uppercase vowel) -> count 2
        assertEquals(2, COUNT_UPPER.count_upper("AExIOu"));
    }

    @Test
    void ignoresUppercaseVowelsAtOddIndices() {
        assertEquals(0, COUNT_UPPER.count_upper("aE"));
        assertEquals(1, COUNT_UPPER.count_upper("AE"));
        assertEquals(1, COUNT_UPPER.count_upper("xAxxE"));
    }

    @Test
    void countsEachUppercaseVowelAndRepeatedOccurrences() {
        // String "AEIOU":
        // index 0: 'A' (+1)
        // index 1: 'E' (odd, ignored)
        // index 2: 'I' (+1)
        // index 3: 'O' (odd, ignored)
        // index 4: 'U' (+1)
        // Total should be 3, not 5.
        assertEquals(3, COUNT_UPPER.count_upper("AEIOU"));
        assertEquals(3, COUNT_UPPER.count_upper("A-A-A"));
        assertEquals(0, COUNT_UPPER.count_upper("aeiou"));
    }

    @Test
    void handlesEmptyAndShortStrings() {
        assertEquals(0, COUNT_UPPER.count_upper(""));
        assertEquals(1, COUNT_UPPER.count_upper("A"));
        assertEquals(0, COUNT_UPPER.count_upper("a"));
    }

    @Test
    void handlesStringsWithNoVowelsOrNonLetters() {
        assertEquals(0, COUNT_UPPER.count_upper("BCDFG"));
        assertEquals(0, COUNT_UPPER.count_upper("12345"));
        assertEquals(2, COUNT_UPPER.count_upper("A1E2"));
    }

    @Test
    void doesNotTreatLowercaseOrOtherCharactersAsUppercaseVowels() {
        assertEquals(0, COUNT_UPPER.count_upper("aeiou"));
        assertEquals(0, COUNT_UPPER.count_upper("ÄÉÍÓÚ"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> COUNT_UPPER.count_upper(null));
    }
}
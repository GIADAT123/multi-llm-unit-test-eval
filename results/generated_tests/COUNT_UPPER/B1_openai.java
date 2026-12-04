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
        assertEquals(3, COUNT_UPPER.count_upper("AExIOu"));
    }

    @Test
    void ignoresUppercaseVowelsAtOddIndices() {
        assertEquals(0, COUNT_UPPER.count_upper("aE"));
        assertEquals(1, COUNT_UPPER.count_upper("AE"));
        assertEquals(1, COUNT_UPPER.count_upper("xAxxE"));
    }

    @Test
    void countsEachUppercaseVowelAndRepeatedOccurrences() {
        assertEquals(5, COUNT_UPPER.count_upper("AEIOU"));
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
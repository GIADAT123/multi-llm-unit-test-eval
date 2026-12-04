package humaneval;

import humaneval.correct.HISTOGRAM;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class HISTOGRAMTest {

    private HashMap<Character, Integer> expected(Object... entries) {
        HashMap<Character, Integer> result = new HashMap<>();
        for (int i = 0; i < entries.length; i += 2) {
            result.put((Character) entries[i], (Integer) entries[i + 1]);
        }
        return result;
    }

    @Test
    void emptyStringReturnsEmptyMap() {
        assertEquals(new HashMap<Character, Integer>(), HISTOGRAM.histogram(""));
    }

    @Test
    void singleLetterReturnsCountOne() {
        assertEquals(expected('a', 1), HISTOGRAM.histogram("a"));
    }

    @Test
    void allLettersTiedAreReturned() {
        assertEquals(expected('a', 1, 'b', 1, 'c', 1),
                HISTOGRAM.histogram("a b c"));
    }

    @Test
    void tiedMostFrequentLettersAreReturned() {
        assertEquals(expected('a', 2, 'b', 2),
                HISTOGRAM.histogram("a b b a"));
        assertEquals(expected('a', 2, 'b', 2),
                HISTOGRAM.histogram("a b c a b"));
    }

    @Test
    void uniqueMostFrequentLetterIsReturned() {
        assertEquals(expected('b', 4), HISTOGRAM.histogram("b b b b a"));
    }

    @Test
    void lowerFrequencyLettersAreExcluded() {
        assertEquals(expected('c', 3), HISTOGRAM.histogram("a b c c c"));
    }

    @Test
    void handlesFirstAndLastLowercaseLetters() {
        assertEquals(expected('a', 2), HISTOGRAM.histogram("a z a"));
        assertEquals(expected('z', 3), HISTOGRAM.histogram("z z a z"));
    }

    @Test
    void handlesLargeCounts() {
        String input = String.join(" ", java.util.Collections.nCopies(100, "x"));
        assertEquals(expected('x', 100), HISTOGRAM.histogram(input));
    }

    @Test
    void blankOrWhitespaceOnlyStringTriggersMostCountZeroBranch() {
        // This exercises the `if(most_count == 0) res.clear();` branch where `res` might have state or need clearing
        assertEquals(new HashMap<Character, Integer>(), HISTOGRAM.histogram(" "));
        assertEquals(new HashMap<Character, Integer>(), HISTOGRAM.histogram("   "));
    }

    @Test
    void nullInputIsOutsideTheSpecifiedInputDomain() {
        assertThrows(NullPointerException.class, () -> HISTOGRAM.histogram(null));
    }
}
package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.COUNT_UPPER;

public class COUNT_UPPERTest {

    @Test
    public void testCountUpper() {
        assertEquals(1, COUNT_UPPER.count_upper("aBCdEf"));
        assertEquals(0, COUNT_UPPER.count_upper("abcdefg"));
        assertEquals(0, COUNT_UPPER.count_upper("dBBE"));
        assertEquals(0, COUNT_UPPER.count_upper(""));
        assertEquals(2, COUNT_UPPER.count_upper("AABB"));
        assertEquals(1, COUNT_UPPER.count_upper("aAbBcCdDeE"));
        assertEquals(0, COUNT_UPPER.count_upper("1234567890"));
        
        // Additional coverage for specific positions and vowels
        // Index 0: 'A' (uppercase vowel), Index 2: 'E' (uppercase vowel)
        assertEquals(2, COUNT_UPPER.count_upper("AE"));
        // Index 0: 'I', Index 2: 'O', Index 4: 'U'
        assertEquals(3, COUNT_UPPER.count_upper("IOU"));
        // Lowercase vowels at even indices should not be counted
        assertEquals(0, COUNT_UPPER.count_upper("aeiou"));
        // Uppercase consonants at even indices should not be counted
        assertEquals(0, COUNT_UPPER.count_upper("BCDFG"));
    }
}
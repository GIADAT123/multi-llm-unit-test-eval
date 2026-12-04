package humaneval;

import humaneval.correct.COUNT_DISTINCT_CHARACTERS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class COUNT_DISTINCT_CHARACTERSTest {

    @Test
    public void testCountDistinctCharacters() {
        // Normal case: Distinct characters in a string
        assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("abc"));

        // Boundary value: Single character string
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a"));

        // Edge case: Empty string
        assertEquals(0, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(""));

        // Edge case: String with only one distinct character
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aaaa"));

        // Edge case: String with all uppercase characters
        assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("ABC"));

        // Edge case: String with special characters
        assertEquals(4, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("!@#$"));

        // Negative case: Null input
        assertEquals(0, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(null));
    }
}
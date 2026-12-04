package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.SORT_NUMBERS;

public class SORT_NUMBERSTest {

    @Test
    public void testSortNumbers() {
        // Normal cases
        assertEquals("one two three four five six seven eight nine", SORT_NUMBERS.sort_numbers("nine one two three four five six seven eight"));
        assertEquals("zero one two three four five six seven eight nine", SORT_NUMBERS.sort_numbers("nine eight seven six five four three two one zero"));
        
        // Boundary values
        assertEquals("zero", SORT_NUMBERS.sort_numbers("zero"));
        assertEquals("nine", SORT_NUMBERS.sort_numbers("nine"));
        
        // Edge cases - empty input
        assertEquals("", SORT_NUMBERS.sort_numbers(""));
        
        // Duplicate values (matches the implementation behavior: all words are preserved and sorted)
        assertEquals("zero zero one two three four five six seven eight nine", SORT_NUMBERS.sort_numbers("nine eight seven six five four three two one zero zero"));
        
        // Additional sorting permutations
        assertEquals("three three three", SORT_NUMBERS.sort_numbers("three three three"));
        assertEquals("one five nine", SORT_NUMBERS.sort_numbers("five one nine"));
    }
}
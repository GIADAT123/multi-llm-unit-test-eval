package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.SORT_NUMBERS;

public class SORT_NUMBERSTest {

    @Test
    public void testSortNumbers() {
        SORT_NUMBERS sorter = new SORT_NUMBERS();
        
        // Normal cases
        assertEquals("one two three four five six seven eight nine", sorter.sort_numbers("nine one two three four five six seven eight"));
        assertEquals("zero one two three four five six seven eight nine", sorter.sort_numbers("nine eight seven six five four three two one zero"));
        
        // Boundary values
        assertEquals("zero", sorter.sort_numbers("zero"));
        assertEquals("nine", sorter.sort_numbers("nine"));
        
        // Edge cases
        assertEquals("", sorter.sort_numbers(""));
        assertEquals("zero one two three four five six seven eight nine", sorter.sort_numbers("nine eight seven six five four three two one zero zero"));
        
        // Negative numbers
        assertEquals("zero one two three four five six seven eight nine", sorter.sort_numbers("nine eight seven six five four three two one zero -one -two -three -four -five -six -seven -eight -nine"));
    }
}
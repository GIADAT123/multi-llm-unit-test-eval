package humaneval;

import humaneval.correct.LONGEST;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

public class LONGESTTest {

    @Test
    public void testLongest() {
        // Normal case: List with multiple strings, should return the longest string
        List<String> strings = Arrays.asList("apple", "banana", "cherry");
        assertEquals("banana", LONGEST.longest(strings));

        // Boundary value: List with a single string, should return that string
        strings = Arrays.asList("grape");
        assertEquals("grape", LONGEST.longest(strings));

        // Edge case: List with an empty string and longer strings, should return the longest string
        strings = Arrays.asList("", "orange", "pear");
        assertEquals("orange", LONGEST.longest(strings));

        // Edge case: List with multiple strings of equal length, should return the first one encountered
        strings = Arrays.asList("kiwi", "mango", "pear");
        assertEquals("kiwi", LONGEST.longest(strings));

        // Edge case: List with empty list, should return null
        strings = Arrays.asList();
        assertNull(LONGEST.longest(strings));
    }
}
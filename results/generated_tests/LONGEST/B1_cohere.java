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

        // Edge case: List with an empty string, should return the empty string
        strings = Arrays.asList("", "orange", "pear");
        assertEquals("", LONGEST.longest(strings));

        // Edge case: List with multiple strings of equal length, should return any of them
        strings = Arrays.asList("kiwi", "mango", "pineapple");
        assertTrue(LONGEST.longest(strings).equals("kiwi") || LONGEST.longest(strings).equals("mango") || LONGEST.longest(strings).equals("pineapple"));

        // Edge case: List with null input, should return null
        strings = null;
        assertNull(LONGEST.longest(strings));

        // Edge case: List with empty list, should return null
        strings = Arrays.asList();
        assertNull(LONGEST.longest(strings));
    }
}
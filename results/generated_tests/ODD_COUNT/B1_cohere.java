package humaneval;

import humaneval.correct.ODD_COUNT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class ODD_COUNTTest {

    @Test
    public void testOddCount() {
        ArrayList<String> input = new ArrayList<>();
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = new ArrayList<>();

        // Normal case
        input.add("1234567");
        expected.add("the number of odd elements 4n the str4ng 4 of the 4nput.");
        actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);

        // Boundary value
        input.clear();
        input.add("11111111");
        expected.clear();
        expected.add("the number of odd elements 8n the str8ng 8 of the 8nput.");
        actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);

        // Edge case: empty string
        input.clear();
        input.add("");
        expected.clear();
        expected.add("the number of odd elements 0n the str0ng 0 of the 0nput.");
        actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);

        // Edge case: string with only even digits
        input.clear();
        input.add("24680");
        expected.clear();
        expected.add("the number of odd elements 0n the str0ng 0 of the 0nput.");
        actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);

        // Negative number
        input.clear();
        input.add("-1234567");
        expected.clear();
        expected.add("the number of odd elements 4n the str4ng 4 of the 4nput.");
        actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);

        // Multiple inputs
        input.clear();
        input.add("3");
        input.add("11111111");
        expected.clear();
        expected.add("the number of odd elements 1n the str1ng 1 of the 1nput.");
        expected.add("the number of odd elements 8n the str8ng 8 of the 8nput.");
        actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);

        // Null input
        input.clear();
        input.add(null);
        expected.clear();
        expected.add("the number of odd elements 0n the str0ng 0 of the 0nput.");
        actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);
    }
}
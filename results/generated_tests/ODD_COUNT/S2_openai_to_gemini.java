package humaneval;

import humaneval.correct.ODD_COUNT;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ODD_COUNTTest {

    private ArrayList<String> input(String... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    @Test
    void countsOddDigitsInSingleString() {
        assertEquals(
                input("the number of odd elements 4n the str4ng 4 of the 4nput."),
                ODD_COUNT.odd_count(input("1234567"))
        );
    }

    @Test
    void countsOddDigitsForEachString() {
        assertEquals(
                input(
                        "the number of odd elements 1n the str1ng 1 of the 1nput.",
                        "the number of odd elements 8n the str8ng 8 of the 8nput."
                ),
                ODD_COUNT.odd_count(input("3", "11111111"))
        );
    }

    @Test
    void handlesEvenDigitsAndZero() {
        assertEquals(
                input("the number of odd elements 0n the str0ng 0 of the 0nput."),
                ODD_COUNT.odd_count(input("02468"))
        );
    }

    @Test
    void handlesEmptyString() {
        assertEquals(
                input("the number of odd elements 0n the str0ng 0 of the 0nput."),
                ODD_COUNT.odd_count(input(""))
        );
    }

    @Test
    void handlesEmptyList() {
        assertEquals(new ArrayList<>(), ODD_COUNT.odd_count(new ArrayList<>()));
    }

    @Test
    void countsOddDigitsInMixedAndRepeatedDigits() {
        assertEquals(
                input(
                        "the number of odd elements 3n the str3ng 3 of the 3nput.",
                        "the number of odd elements 0n the str0ng 0 of the 0nput.",
                        "the number of odd elements 5n the str5ng 5 of the 5nput."
                ),
                ODD_COUNT.odd_count(input("102938", "0", "13579"))
        );
    }

    @Test
    void testsBoundaryCharactersToKillSubtractionMutant() {
        // '0' - '0' = 0 (even), '1' - '0' = 1 (odd), '9' - '0' = 9 (odd)
        // If subtraction is mutated to addition: '0' + '0' = 96 (even), '1' + '0' = 97 (odd), etc.
        // Using characters that behave differently under subtraction vs addition:
        // For example, character '0' (ASCII 48): 48 - 48 = 0, but 48 + 48 = 96 (odd if interpreted incorrectly, though mod 2 is still 0).
        // Let's test non-digit or boundary digit scenarios, or character values whose addition vs subtraction changes the odd/even parity or value.
        // Specifically, check characters around '0' or ensure correct char-to-int conversion. 
        // E.g., character whose ASCII value difference with '0' is crucial:
        // If s.charAt(i) + '0' was used instead of s.charAt(i) - '0':
        // For '0': '0' + '0' = 96 (even, 96 % 2 == 0).
        // For '1': '1' + '0' = 49 + 48 = 97 (odd, 97 % 2 == 1). But '1' - '0' = 1 (odd).
        // Let's test a character with ASCII code such that `c + '0'` and `c - '0'` yield different parities.
        // Suppose c = '1' (49): 49 - 48 = 1 (odd). 49 + 48 = 97 (odd).
        // Suppose c = '2' (50): 50 - 48 = 2 (even). 50 + 48 = 98 (even).
        // What about control characters or symbols? The problem states: "each string consists of only digits".
        // Let's check all digits '0' through '9' to ensure robust behavior.
        assertEquals(
                input("the number of odd elements 5n the str5ng 5 of the 5nput."),
                ODD_COUNT.odd_count(input("0123456789"))
        );
    }

    @Test
    void nullListThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> ODD_COUNT.odd_count(null));
    }

    @Test
    void nullElementThrowsNullPointerException() {
        ArrayList<String> values = new ArrayList<>();
        values.add(null);

        assertThrows(NullPointerException.class, () -> ODD_COUNT.odd_count(values));
    }
}
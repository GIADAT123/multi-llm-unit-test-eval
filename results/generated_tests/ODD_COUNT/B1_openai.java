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
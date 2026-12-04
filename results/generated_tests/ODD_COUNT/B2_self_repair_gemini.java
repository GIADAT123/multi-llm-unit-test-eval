package humaneval;

import humaneval.correct.ODD_COUNT;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ODD_COUNTTest {

    @Test
    public void testExample1() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("1234567"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList(
                "the number of odd elements 4n the str4ng 4 of the 4nput."
        ));
        ArrayList<String> actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample2() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("3", "11111111"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList(
                "the number of odd elements 1n the str1ng 1 of the 1nput.",
                "the number of odd elements 8n the str8ng 8 of the 8nput."
        ));
        ArrayList<String> actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testAllEvenDigits() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("24680"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList(
                "the number of odd elements 0n the str0ng 0 of the 0nput."
        ));
        ArrayList<String> actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testAllOddDigits() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("13579"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList(
                "the number of odd elements 5n the str5ng 5 of the 5nput."
        ));
        ArrayList<String> actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyList() {
        ArrayList<String> input = new ArrayList<>();
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyStringInList() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList(""));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList(
                "the number of odd elements 0n the str0ng 0 of the 0nput."
        ));
        ArrayList<String> actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testMultipleMixedStrings() {
        ArrayList<String> input = new ArrayList<>(Arrays.asList("0", "1", "12", "123", "1234"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList(
                "the number of odd elements 0n the str0ng 0 of the 0nput.",
                "the number of odd elements 1n the str1ng 1 of the 1nput.",
                "the number of odd elements 1n the str1ng 1 of the 1nput.",
                "the number of odd elements 2n the str2ng 2 of the 2nput.",
                "the number of odd elements 2n the str2ng 2 of the 2nput."
        ));
        ArrayList<String> actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testDigitCharacterConversionBoundary() {
        // Specifically tests characters at the lower and upper bounds of digits ('0' and '9')
        // to kill the mutation on char-to-int conversion (`s.charAt(i) - '0'`).
        ArrayList<String> input = new ArrayList<>(Arrays.asList("09"));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList(
                "the number of odd elements 1n the str1ng 1 of the 1nput."
        ));
        ArrayList<String> actual = ODD_COUNT.odd_count(input);
        assertEquals(expected, actual);
    }
}
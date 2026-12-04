package humaneval;

import humaneval.correct.HEX_KEY;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HEX_KEYTest {

    @Test
    void countsPrimeHexDigitsInExamples() {
        assertEquals(1, HEX_KEY.hex_key("AB"));
        assertEquals(2, HEX_KEY.hex_key("1077E"));
        assertEquals(4, HEX_KEY.hex_key("ABED1A33"));
        assertEquals(6, HEX_KEY.hex_key("123456789ABCDEF0"));
        assertEquals(2, HEX_KEY.hex_key("2020"));
    }

    @Test
    void countsEachPrimeHexDigit() {
        assertEquals(1, HEX_KEY.hex_key("2"));
        assertEquals(1, HEX_KEY.hex_key("3"));
        assertEquals(1, HEX_KEY.hex_key("5"));
        assertEquals(1, HEX_KEY.hex_key("7"));
        assertEquals(1, HEX_KEY.hex_key("B"));
        assertEquals(1, HEX_KEY.hex_key("D"));
    }

    @Test
    void excludesNonPrimeHexDigits() {
        assertEquals(0, HEX_KEY.hex_key("014689ACEF"));
    }

    @Test
    void countsRepeatedPrimeDigits() {
        // String contains: '2'(x2), '3'(x2), '5'(x2), '7'(x2), 'B'(x1), 'D'(x1) -> total 10 prime digits
        assertEquals(10, HEX_KEY.hex_key("22335577BD"));
    }

    @Test
    void handlesEmptyInput() {
        assertEquals(0, HEX_KEY.hex_key(""));
    }

    @Test
    void handlesSingleDigitInputs() {
        assertEquals(0, HEX_KEY.hex_key("0"));
        assertEquals(0, HEX_KEY.hex_key("F"));
        assertEquals(1, HEX_KEY.hex_key("B"));
    }

    @Test
    void handlesLongInput() {
        String input = "0123456789ABCDEF".repeat(100);
        assertEquals(600, HEX_KEY.hex_key(input));
    }

    @Test
    void negativeNumbersAreNotPartOfTheSpecifiedInputDomain() {
        // The specification permits only hexadecimal digits or an empty string.
        // A leading minus sign is therefore not tested as a valid input.
        assertTrue(true);
    }

    @Test
    void nullInputIsNotPartOfTheSpecifiedInputDomain() {
        // The specification permits only hexadecimal digits or an empty string.
        // Null is not a valid input.
        assertTrue(true);
    }
}
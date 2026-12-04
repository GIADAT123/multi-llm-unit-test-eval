package humaneval;

import humaneval.correct.FLIP_CASE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FLIP_CASETest {

    @Test
    void flipsLowercaseToUppercase() {
        assertEquals("HELLO", FLIP_CASE.flip_case("hello"));
    }

    @Test
    void flipsUppercaseToLowercase() {
        assertEquals("hello", FLIP_CASE.flip_case("HELLO"));
    }

    @Test
    void flipsMixedCase() {
        assertEquals("hELLo WOrLD!", FLIP_CASE.flip_case("HelLo woRlD!"));
    }

    @Test
    void leavesNonLettersUnchanged() {
        assertEquals("123 !@#$%^&*()-_=+[]{}", FLIP_CASE.flip_case("123 !@#$%^&*()-_=+[]{}"));
    }

    @Test
    void handlesDigitsAndLettersTogether() {
        assertEquals("a1B2c3", FLIP_CASE.flip_case("A1b2C3"));
    }

    @Test
    void handlesEmptyString() {
        assertEquals("", FLIP_CASE.flip_case(""));
    }

    @Test
    void handlesUnicodeLetters() {
        assertEquals("ÄÖÜäöü", FLIP_CASE.flip_case("äöüÄÖÜ"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> FLIP_CASE.flip_case(null));
    }
}
package humaneval;

import humaneval.correct.SOLVE_STRING;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SOLVE_STRINGTest {

    @Test
    void reversesCaseOfLettersAndPreservesOtherCharacters() {
        assertEquals("AB", SOLVE_STRING.solve_string("ab"));
        assertEquals("#A@c", SOLVE_STRING.solve_string("#a@C"));
        assertEquals("hELLO, wORLD! 123", SOLVE_STRING.solve_string("Hello, World! 123"));
    }

    @Test
    void reversesStringsContainingNoLetters() {
        assertEquals("4321", SOLVE_STRING.solve_string("1234"));
        assertEquals("!@#", SOLVE_STRING.solve_string("#@!"));
        assertEquals("  ", SOLVE_STRING.solve_string("  "));
    }

    @Test
    void handlesEmptyString() {
        assertEquals("", SOLVE_STRING.solve_string(""));
    }

    @Test
    void handlesSingleCharacters() {
        assertEquals("A", SOLVE_STRING.solve_string("a"));
        assertEquals("a", SOLVE_STRING.solve_string("A"));
        assertEquals("7", SOLVE_STRING.solve_string("7"));
    }

    @Test
    void handlesUnicodeLetters() {
        assertEquals("Äö", SOLVE_STRING.solve_string("äÖ"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SOLVE_STRING.solve_string(null));
    }
}
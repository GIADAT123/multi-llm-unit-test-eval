package humaneval;

import humaneval.correct.PRIME_LENGTH;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PRIME_LENGTHTest {

    @Test
    void returnsTrueForPrimeLengthStrings() {
        assertTrue(PRIME_LENGTH.prime_length("Hello"));       // length 5
        assertTrue(PRIME_LENGTH.prime_length("abcdcba"));     // length 7
        assertTrue(PRIME_LENGTH.prime_length("kittens"));     // length 7
        assertTrue(PRIME_LENGTH.prime_length("a"));           // length 1? See boundary test
        assertTrue(PRIME_LENGTH.prime_length("abc"));         // length 3
        assertTrue(PRIME_LENGTH.prime_length("abcdefghijK")); // length 11
    }

    @Test
    void returnsFalseForNonPrimeLengthStrings() {
        assertFalse(PRIME_LENGTH.prime_length("orange")); // length 6
        assertFalse(PRIME_LENGTH.prime_length(""));       // length 0
        assertFalse(PRIME_LENGTH.prime_length("a"));      // length 1
        assertFalse(PRIME_LENGTH.prime_length("ab"));     // length 2 is prime? See below
        assertFalse(PRIME_LENGTH.prime_length("abcd"));   // length 4
        assertFalse(PRIME_LENGTH.prime_length("abcdef")); // length 6
        assertFalse(PRIME_LENGTH.prime_length("abcdefgh")); // length 8
    }

    @Test
    void handlesPrimeAndCompositeBoundaryLengths() {
        assertFalse(PRIME_LENGTH.prime_length(""));
        assertFalse(PRIME_LENGTH.prime_length("a"));
        assertTrue(PRIME_LENGTH.prime_length("ab"));       // length 2
        assertTrue(PRIME_LENGTH.prime_length("abc"));      // length 3
        assertFalse(PRIME_LENGTH.prime_length("abcd"));    // length 4
        assertTrue(PRIME_LENGTH.prime_length("abcde"));    // length 5
        assertFalse(PRIME_LENGTH.prime_length("abcdef"));  // length 6
    }

    @Test
    void handlesNullInput() {
        assertThrows(NullPointerException.class, () -> PRIME_LENGTH.prime_length(null));
    }
}
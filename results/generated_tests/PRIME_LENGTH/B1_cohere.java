package humaneval;

import humaneval.correct.PRIME_LENGTH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PRIME_LENGTHTest {

    @Test
    void testPrimeLength() {
        // Normal cases
        assertTrue(PRIME_LENGTH.prime_length("Hello"));
        assertTrue(PRIME_LENGTH.prime_length("abcdcba"));
        assertTrue(PRIME_LENGTH.prime_length("kittens"));

        // Boundary values
        assertTrue(PRIME_LENGTH.prime_length("a"));
        assertFalse(PRIME_LENGTH.prime_length(""));

        // Edge cases
        assertFalse(PRIME_LENGTH.prime_length("orange"));
        assertFalse(PRIME_LENGTH.prime_length("1234567890"));

        // Empty/null inputs
        assertFalse(PRIME_LENGTH.prime_length(null));
        assertFalse(PRIME_LENGTH.prime_length(""));

        // Negative numbers
        assertFalse(PRIME_LENGTH.prime_length("-123"));
    }
}
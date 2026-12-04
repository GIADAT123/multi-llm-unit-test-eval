package humaneval;

import humaneval.correct.PRIME_LENGTH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PRIME_LENGTHTest {

    @Test
    public void testExamplesFromSpecification() {
        // Examples given in problem description
        assertTrue(PRIME_LENGTH.prime_length("Hello"));     // length 5 (prime)
        assertTrue(PRIME_LENGTH.prime_length("abcdcba"));   // length 7 (prime)
        assertTrue(PRIME_LENGTH.prime_length("kittens"));   // length 7 (prime)
        assertFalse(PRIME_LENGTH.prime_length("orange"));   // length 6 (not prime)
    }

    @Test
    public void testEdgeCasesLengthZeroAndOne() {
        // Length 0 and 1 are not prime numbers
        assertFalse(PRIME_LENGTH.prime_length(""));         // length 0
        assertFalse(PRIME_LENGTH.prime_length("a"));        // length 1
    }

    @Test
    public void testSmallPrimeLengths() {
        // Length 2 and 3 are prime numbers
        assertTrue(PRIME_LENGTH.prime_length("ab"));        // length 2
        assertTrue(PRIME_LENGTH.prime_length("abc"));       // length 3
    }

    @Test
    public void testCompositeLengths() {
        // Length 4, 8, 9, 10 are composite numbers
        assertFalse(PRIME_LENGTH.prime_length("abcd"));     // length 4
        assertFalse(PRIME_LENGTH.prime_length("abcdefgh")); // length 8
        assertFalse(PRIME_LENGTH.prime_length("abcdefghi")); // length 9
        assertFalse(PRIME_LENGTH.prime_length("abcdefghij")); // length 10
    }

    @Test
    public void testLargerPrimeLengths() {
        // Length 11 and 13 are prime numbers
        assertTrue(PRIME_LENGTH.prime_length("abcdefghijk")); // length 11
        assertTrue(PRIME_LENGTH.prime_length("abcdefghijklm")); // length 13
    }
}
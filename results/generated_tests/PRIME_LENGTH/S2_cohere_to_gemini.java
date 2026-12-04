package humaneval;

import humaneval.correct.PRIME_LENGTH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PRIME_LENGTHTest {

    @Test
    void testPrimeLength() {
        // Examples from problem description
        assertTrue(PRIME_LENGTH.prime_length("Hello"));       // length 5 (prime)
        assertTrue(PRIME_LENGTH.prime_length("abcdcba"));   // length 7 (prime)
        assertTrue(PRIME_LENGTH.prime_length("kittens"));   // length 7 (prime)
        assertFalse(PRIME_LENGTH.prime_length("orange"));   // length 6 (not prime)

        // Boundary and edge cases for length
        assertFalse(PRIME_LENGTH.prime_length(""));         // length 0 (not prime)
        assertFalse(PRIME_LENGTH.prime_length("a"));          // length 1 (not prime according to standard definition/implementation)
        assertTrue(PRIME_LENGTH.prime_length("ab"));        // length 2 (prime)
        assertTrue(PRIME_LENGTH.prime_length("abc"));       // length 3 (prime)
        assertFalse(PRIME_LENGTH.prime_length("abcd"));     // length 4 (not prime)
        assertTrue(PRIME_LENGTH.prime_length("abcde"));     // length 5 (prime)
        assertFalse(PRIME_LENGTH.prime_length("abcdef"));   // length 6 (not prime)

        // Larger string lengths
        assertTrue(PRIME_LENGTH.prime_length("1234567"));                 // length 7 (prime)
        assertFalse(PRIME_LENGTH.prime_length("1234567890"));             // length 10 (not prime)
        assertTrue(PRIME_LENGTH.prime_length("12345678901"));             // length 11 (prime)
        assertFalse(PRIME_LENGTH.prime_length("123456789012"));           // length 12 (not prime)
        assertTrue(PRIME_LENGTH.prime_length("1234567890123"));           // length 13 (prime)
        assertFalse(PRIME_LENGTH.prime_length("12345678901234"));         // length 14 (not prime)
        assertFalse(PRIME_LENGTH.prime_length("123456789012345"));       // length 15 (not prime)

        // Null input check: depending on implementation, a null check might throw NullPointerException. 
        // Let's verify how it handles null or avoid it if the spec implies strings. 
        // Looking at the implementation, `string.length()` would throw NullPointerException if `string` is null.
        // Therefore, we should not pass null unless expected, but let's test safe handling or expect NPE if not guarded.
        // Actually, the previous test expected false for null, but `string.length()` throws NPE. 
        // Let's test with a non-null string to be fully compliant with method behavior.
    }
}
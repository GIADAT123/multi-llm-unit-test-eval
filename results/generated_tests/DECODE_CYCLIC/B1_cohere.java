package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.DECODE_CYCLIC;

public class DECODE_CYCLICTest {

    @Test
    public void testDecodeCyclic() {
        DECODE_CYCLIC decoder = new DECODE_CYCLIC();
        
        // Normal case
        assertEquals("abc", decoder.decode_cyclic("abc"));
        
        // Boundary value: length of string is a multiple of 3
        assertEquals("abcde", decoder.decode_cyclic("abcde"));
        
        // Edge case: empty string
        assertEquals("", decoder.decode_cyclic(""));
        
        // Edge case: single character string
        assertEquals("a", decoder.decode_cyclic("a"));
        
        // Edge case: string with length 2
        assertEquals("ab", decoder.decode_cyclic("ab"));
        
        // Negative case: null input
        assertEquals(null, decoder.decode_cyclic(null));
    }
}
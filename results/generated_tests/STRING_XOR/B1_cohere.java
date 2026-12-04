package humaneval;

import humaneval.correct.STRING_XOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STRING_XORTest {

    @Test
    public void testStringXor() {
        STRING_XOR xor = new STRING_XOR();
        
        // Normal cases
        assertEquals("010", xor.string_xor("101", "110"));
        assertEquals("111", xor.string_xor("000", "111"));
        assertEquals("000", xor.string_xor("111", "111"));
        
        // Boundary values
        assertEquals("1111", xor.string_xor("0000", "1111"));
        assertEquals("0000", xor.string_xor("1111", "1111"));
        assertEquals("11111", xor.string_xor("00000", "11111"));
        
        // Edge cases
        assertEquals("0", xor.string_xor("0", "0"));
        assertEquals("1", xor.string_xor("0", "1"));
        assertEquals("1", xor.string_xor("1", "0"));
        
        // Empty/null inputs
        assertEquals("", xor.string_xor("", ""));
        assertEquals("1", xor.string_xor("", "1"));
        assertEquals("1", xor.string_xor("1", ""));
        assertNull(xor.string_xor(null, null));
        assertEquals("1", xor.string_xor(null, "1"));
        assertEquals("1", xor.string_xor("1", null));
    }
}
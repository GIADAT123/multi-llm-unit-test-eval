package humaneval;

import humaneval.correct.STRING_XOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STRING_XORTest {

    @Test
    public void testStringXor() {
        // Normal cases
        // "101" XOR "110":
        // 1 vs 1 -> '0'
        // 0 vs 1 -> '1'
        // 1 vs 0 -> '1'
        // Result should be "011"
        assertEquals("011", STRING_XOR.string_xor("101", "110"));
        assertEquals("111", STRING_XOR.string_xor("000", "111"));
        assertEquals("000", STRING_XOR.string_xor("111", "111"));
        
        // Boundary values
        assertEquals("1111", STRING_XOR.string_xor("0000", "1111"));
        assertEquals("0000", STRING_XOR.string_xor("1111", "1111"));
        assertEquals("11111", STRING_XOR.string_xor("00000", "11111"));
        
        // Edge cases
        assertEquals("0", STRING_XOR.string_xor("0", "0"));
        assertEquals("1", STRING_XOR.string_xor("0", "1"));
        assertEquals("1", STRING_XOR.string_xor("1", "0"));
        
        // Empty inputs
        assertEquals("", STRING_XOR.string_xor("", ""));
    }
}
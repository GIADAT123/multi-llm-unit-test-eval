package humaneval;

import humaneval.correct.STRING_XOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STRING_XORTest {

    @Test
    public void testNormalCases() {
        // Example from typical string xor behavior
        assertEquals("0", STRING_XOR.string_xor("0", "0"));
        assertEquals("1", STRING_XOR.string_xor("0", "1"));
        assertEquals("1", STRING_XOR.string_xor("1", "0"));
        assertEquals("0", STRING_XOR.string_xor("1", "1"));
        
        assertEquals("010", STRING_XOR.string_xor("010", "000"));
        assertEquals("00000", STRING_XOR.string_xor("11111", "11111"));
        assertEquals("11111", STRING_XOR.string_xor("11111", "00000"));
    }

    @Test
    public void testAlternatingAndMixedCases() {
        assertEquals("111", STRING_XOR.string_xor("010", "101"));
        assertEquals("0101", STRING_XOR.string_xor("1100", "1001"));
    }

    @Test
    public void testEmptyStrings() {
        assertEquals("", STRING_XOR.string_xor("", ""));
    }
}
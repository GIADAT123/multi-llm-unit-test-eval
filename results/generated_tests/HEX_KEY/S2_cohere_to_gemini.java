package humaneval;

import humaneval.correct.HEX_KEY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HEX_KEYTest {

    @Test
    void testHexKey() {
        // Examples from problem description
        assertEquals(1, HEX_KEY.hex_key("AB"));
        assertEquals(2, HEX_KEY.hex_key("1077E"));
        assertEquals(4, HEX_KEY.hex_key("ABED1A33"));
        assertEquals(6, HEX_KEY.hex_key("123456789ABCDEF0"));
        assertEquals(2, HEX_KEY.hex_key("2020"));

        // Edge case: empty string
        assertEquals(0, HEX_KEY.hex_key(""));

        // Individual non-prime digits
        assertEquals(0, HEX_KEY.hex_key("0"));
        assertEquals(0, HEX_KEY.hex_key("1"));
        assertEquals(0, HEX_KEY.hex_key("4"));
        assertEquals(0, HEX_KEY.hex_key("6"));
        assertEquals(0, HEX_KEY.hex_key("8"));
        assertEquals(0, HEX_KEY.hex_key("9"));
        assertEquals(0, HEX_KEY.hex_key("A"));
        assertEquals(0, HEX_KEY.hex_key("C"));
        assertEquals(0, HEX_KEY.hex_key("E"));
        assertEquals(0, HEX_KEY.hex_key("F"));

        // Individual prime digits (2, 3, 5, 7, B, D)
        assertEquals(1, HEX_KEY.hex_key("2"));
        assertEquals(1, HEX_KEY.hex_key("3"));
        assertEquals(1, HEX_KEY.hex_key("5"));
        assertEquals(1, HEX_KEY.hex_key("7"));
        assertEquals(1, HEX_KEY.hex_key("B"));
        assertEquals(1, HEX_KEY.hex_key("D"));

        // Combinations of prime digits
        assertEquals(2, HEX_KEY.hex_key("23"));
        assertEquals(2, HEX_KEY.hex_key("57"));
        assertEquals(2, HEX_KEY.hex_key("BD"));
        assertEquals(3, HEX_KEY.hex_key("2357"));
        assertEquals(3, HEX_KEY.hex_key("57BD"));
        assertEquals(4, HEX_KEY.hex_key("2357BD"));
    }
}
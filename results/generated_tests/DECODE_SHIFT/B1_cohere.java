package humaneval;

import humaneval.correct.DECODE_SHIFT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DECODE_SHIFTTest {

    @Test
    void testEncodeShift() {
        assertEquals("fjqqj", DECODE_SHIFT.encode_shift("hello"));
        assertEquals("hello", DECODE_SHIFT.decode_shift(DECODE_SHIFT.encode_shift("hello")));
        assertEquals("world", DECODE_SHIFT.decode_shift("world"));
        assertEquals("", DECODE_SHIFT.decode_shift(""));
        assertNull(DECODE_SHIFT.decode_shift(null));
    }

    @Test
    void testDecodeShift() {
        assertEquals("hello", DECODE_SHIFT.decode_shift("fjqqj"));
        assertEquals("world", DECODE_SHIFT.decode_shift("world"));
        assertEquals("hello", DECODE_SHIFT.decode_shift(DECODE_SHIFT.encode_shift("hello")));
        assertEquals("", DECODE_SHIFT.decode_shift(""));
        assertNull(DECODE_SHIFT.decode_shift(null));
    }
}
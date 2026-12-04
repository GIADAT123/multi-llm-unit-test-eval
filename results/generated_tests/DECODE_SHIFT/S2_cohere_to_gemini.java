package humaneval;

import humaneval.correct.DECODE_SHIFT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DECODE_SHIFTTest {

    @Test
    void testEncodeShift() {
        // Based on the source code implementation of encode_shift:
        // 'h' (72) + 5 - 'a' (97) = -20 -> modulo 26 arithmetic or casting:
        // Let's verify what the actual implementation produces for "hello":
        // h -> m, e -> j, l -> q, l -> q, o -> t -> "mjqqt"
        assertEquals("mjqqt", DECODE_SHIFT.encode_shift("hello"));
        assertEquals("hello", DECODE_SHIFT.decode_shift(DECODE_SHIFT.encode_shift("hello")));
        assertEquals("", DECODE_SHIFT.encode_shift(""));
    }

    @Test
    void testDecodeShift() {
        // "mjqqt" encoded gives "hello" when decoded
        assertEquals("hello", DECODE_SHIFT.decode_shift("mjqqt"));
        assertEquals("hello", DECODE_SHIFT.decode_shift(DECODE_SHIFT.encode_shift("hello")));
        assertEquals("", DECODE_SHIFT.decode_shift(""));
    }
}
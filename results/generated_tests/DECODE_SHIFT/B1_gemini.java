package humaneval;

import humaneval.correct.DECODE_SHIFT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DECODE_SHIFTTest {

    @Test
    public void testEncodeAndDecodeBasic() {
        String original = "hello";
        String encoded = DECODE_SHIFT.encode_shift(original);
        String decoded = DECODE_SHIFT.decode_shift(encoded);

        assertEquals("mjqqt", encoded);
        assertEquals(original, decoded);
    }

    @Test
    public void testAlphabetWrapAround() {
        // 'v' + 5 -> 'a', 'w' + 5 -> 'b', 'x' + 5 -> 'c', 'y' + 5 -> 'd', 'z' + 5 -> 'e'
        String original = "vwxyz";
        String encoded = DECODE_SHIFT.encode_shift(original);
        String decoded = DECODE_SHIFT.decode_shift(encoded);

        assertEquals("bcdef", encoded);
        assertEquals(original, decoded);
    }

    @Test
    public void testBoundaryValues() {
        // 'a' is the lower bound assumption in the implementation
        String original = "a";
        String encoded = DECODE_SHIFT.encode_shift(original);
        String decoded = DECODE_SHIFT.decode_shift(encoded);

        assertEquals("f", encoded);
        assertEquals(original, decoded);
    }

    @Test
    public void testFullAlphabetRoundTrip() {
        String original = "abcdefghijklmnopqrstuvwxyz";
        String encoded = DECODE_SHIFT.encode_shift(original);
        String decoded = DECODE_SHIFT.decode_shift(encoded);

        assertEquals(original, decoded);
    }

    @Test
    public void testEmptyString() {
        String original = "";
        String encoded = DECODE_SHIFT.encode_shift(original);
        String decoded = DECODE_SHIFT.decode_shift(encoded);

        assertEquals("", encoded);
        assertEquals("", decoded);
    }
}
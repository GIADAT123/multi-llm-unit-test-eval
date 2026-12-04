package humaneval;

import humaneval.correct.DECODE_SHIFT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DECODE_SHIFTTest {

    @Test
    void encodeShiftShiftsLowercaseLettersByFive() {
        assertEquals("fghijklmnopqrstuvwxyzabcde", DECODE_SHIFT.encode_shift("abcdefghijklmnopqrstuvwxyz"));
        assertEquals("mjqqt", DECODE_SHIFT.encode_shift("hello"));
        assertEquals("f", DECODE_SHIFT.encode_shift("a"));
        assertEquals("e", DECODE_SHIFT.encode_shift("z"));
    }

    @Test
    void decodeShiftShiftsEncodedLowercaseLettersBackByFive() {
        assertEquals("abcdefghijklmnopqrstuvwxyz",
                DECODE_SHIFT.decode_shift("fghijklmnopqrstuvwxyzabcde"));
        assertEquals("hello", DECODE_SHIFT.decode_shift("mjqqt"));
        assertEquals("a", DECODE_SHIFT.decode_shift("f"));
        assertEquals("z", DECODE_SHIFT.decode_shift("e"));
    }

    @Test
    void encodeAndDecodeAreInversesForLowercaseInput() {
        String[] inputs = {
                "",
                "a",
                "z",
                "abcdefghijklmnopqrstuvwxyz",
                "the quick brown fox"
        };

        for (String input : inputs) {
            assertEquals(input, DECODE_SHIFT.decode_shift(DECODE_SHIFT.encode_shift(input)));
        }
    }

    @Test
    void emptyStringsRemainEmpty() {
        assertEquals("", DECODE_SHIFT.encode_shift(""));
        assertEquals("", DECODE_SHIFT.decode_shift(""));
    }

    @Test
    void nullInputsThrowNullPointerException() {
        assertThrows(NullPointerException.class, () -> DECODE_SHIFT.encode_shift(null));
        assertThrows(NullPointerException.class, () -> DECODE_SHIFT.decode_shift(null));
    }
}
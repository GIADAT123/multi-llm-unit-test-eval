package humaneval;

import humaneval.correct.DECIMAL_TO_BINARY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DECIMAL_TO_BINARYTest {

    @Test
    public void testDecimalToBinary() {
        // Examples from problem description
        assertEquals("db1111db", DECIMAL_TO_BINARY.decimal_to_binary(15));
        assertEquals("db100000db", DECIMAL_TO_BINARY.decimal_to_binary(32));

        // Edge case: zero
        assertEquals("db0db", DECIMAL_TO_BINARY.decimal_to_binary(0));

        // Small positive numbers
        assertEquals("db1db", DECIMAL_TO_BINARY.decimal_to_binary(1));
        assertEquals("db10db", DECIMAL_TO_BINARY.decimal_to_binary(2));

        // Maximum positive value for signed 32-bit integer (Integer.MAX_VALUE = 2^31 - 1, which is 31 ones in binary)
        assertEquals("db1111111111111111111111111111111db", DECIMAL_TO_BINARY.decimal_to_binary(Integer.MAX_VALUE));

        // Negative numbers (Integer.toBinaryString handles these as unsigned 32-bit representations)
        assertEquals("db-1db", DECIMAL_TO_BINARY.decimal_to_binary(-1));
    }
}
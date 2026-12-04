package humaneval;

import humaneval.correct.DECIMAL_TO_BINARY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DECIMAL_TO_BINARYTest {

    @Test
    public void testDecimalToBinary() {
        assertEquals("db1111db", DECIMAL_TO_BINARY.decimal_to_binary(15));
        assertEquals("db100000db", DECIMAL_TO_BINARY.decimal_to_binary(32));
        assertEquals("db0db", DECIMAL_TO_BINARY.decimal_to_binary(0));
        assertEquals("db10000000000000000000000000000000db", DECIMAL_TO_BINARY.decimal_to_binary(Integer.MAX_VALUE));
        assertEquals("db-10000000000000000000000000000000db", DECIMAL_TO_BINARY.decimal_to_binary(Integer.MIN_VALUE));
        assertEquals("db-1db", DECIMAL_TO_BINARY.decimal_to_binary(-1));
    }
}
package humaneval;

import humaneval.correct.DECIMAL_TO_BINARY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DECIMAL_TO_BINARYTest {

    @Test
    public void testExample1() {
        assertEquals("db1111db", DECIMAL_TO_BINARY.decimal_to_binary(15));
    }

    @Test
    public void testExample2() {
        assertEquals("db100000db", DECIMAL_TO_BINARY.decimal_to_binary(32));
    }

    @Test
    public void testZero() {
        // Integer.toBinaryString(0) returns "0"
        assertEquals("db0db", DECIMAL_TO_BINARY.decimal_to_binary(0));
    }

    @Test
    public void testOne() {
        assertEquals("db1db", DECIMAL_TO_BINARY.decimal_to_binary(1));
    }

    @Test
    public void testPowerOfTwoMinusOne() {
        // 7 in binary is 111
        assertEquals("db111db", DECIMAL_TO_BINARY.decimal_to_binary(7));
    }

    @Test
    public void testNegativeNumber() {
        // Integer.toBinaryString for negative numbers in Java uses two's complement 32-bit representation
        // For -1, it's 32 ones.
        String expectedNegativeOne = "db" + Integer.toBinaryString(-1) + "db";
        assertEquals(expectedNegativeOne, DECIMAL_TO_BINARY.decimal_to_binary(-1));
    }
}
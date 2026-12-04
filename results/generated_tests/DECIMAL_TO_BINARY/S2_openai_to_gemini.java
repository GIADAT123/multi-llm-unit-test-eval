package humaneval;

import humaneval.correct.DECIMAL_TO_BINARY;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DECIMAL_TO_BINARYTest {

    @Test
    void convertsPositiveNumbersToBinaryWithDbDelimiters() {
        assertEquals("db1111db", DECIMAL_TO_BINARY.decimal_to_binary(15));
        assertEquals("db100000db", DECIMAL_TO_BINARY.decimal_to_binary(32));
        assertEquals("db1db", DECIMAL_TO_BINARY.decimal_to_binary(1));
        assertEquals("db101db", DECIMAL_TO_BINARY.decimal_to_binary(5));
    }

    @Test
    void convertsZero() {
        assertEquals("db0db", DECIMAL_TO_BINARY.decimal_to_binary(0));
    }

    @Test
    void convertsBoundaryValues() {
        // Integer.MAX_VALUE produces unsigned binary string via Integer.toBinaryString
        assertEquals("db1111111111111111111111111111111db",
                DECIMAL_TO_BINARY.decimal_to_binary(Integer.MAX_VALUE));
        // Integer.MIN_VALUE produces unsigned binary string via Integer.toBinaryString
        assertEquals("db10000000000000000000000000000000db",
                DECIMAL_TO_BINARY.decimal_to_binary(Integer.MIN_VALUE));
    }

    @Test
    void convertsNegativeNumbers() {
        // Integer.toBinaryString treats numbers as unsigned (32-bit two's complement)
        assertEquals("db11111111111111111111111111111111db", DECIMAL_TO_BINARY.decimal_to_binary(-1));
        assertEquals("db11111111111111111111111111111011db", DECIMAL_TO_BINARY.decimal_to_binary(-5));
        assertEquals("db11111111111111111111111111110001db", DECIMAL_TO_BINARY.decimal_to_binary(-15));
    }
}
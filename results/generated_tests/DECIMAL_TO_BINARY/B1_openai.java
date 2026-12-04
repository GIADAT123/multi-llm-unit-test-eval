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
        assertEquals("db1111111111111111111111111111111db",
                DECIMAL_TO_BINARY.decimal_to_binary(Integer.MAX_VALUE));
        assertEquals("db-10000000000000000000000000000000db",
                DECIMAL_TO_BINARY.decimal_to_binary(Integer.MIN_VALUE));
    }

    @Test
    void convertsNegativeNumbers() {
        assertEquals("db-1db", DECIMAL_TO_BINARY.decimal_to_binary(-1));
        assertEquals("db-101db", DECIMAL_TO_BINARY.decimal_to_binary(-5));
        assertEquals("db-1111db", DECIMAL_TO_BINARY.decimal_to_binary(-15));
    }
}
package humaneval;

import humaneval.correct.DECIMAL_TO_BINARY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DECIMAL_TO_BINARYTest {
    @Test
        public void test_gemini_0() {
            assertEquals("db1111db", DECIMAL_TO_BINARY.decimal_to_binary(15));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("db100000db", DECIMAL_TO_BINARY.decimal_to_binary(32));
        }

    @Test
        public void test_gemini_2() {
            // Integer.toBinaryString(0) returns "0"
            assertEquals("db0db", DECIMAL_TO_BINARY.decimal_to_binary(0));
        }

    @Test
        public void test_gemini_3() {
            assertEquals("db1db", DECIMAL_TO_BINARY.decimal_to_binary(1));
        }

    @Test
        public void test_gemini_4() {
            // 7 in binary is 111
            assertEquals("db111db", DECIMAL_TO_BINARY.decimal_to_binary(7));
        }

    @Test
        public void test_gemini_5() {
            // Integer.toBinaryString for negative numbers in Java uses two's complement 32-bit representation
            // For -1, it's 32 ones.
            String expectedNegativeOne = "db" + Integer.toBinaryString(-1) + "db";
            assertEquals(expectedNegativeOne, DECIMAL_TO_BINARY.decimal_to_binary(-1));
        }

    @Test
        void test_openai_0() {
            assertEquals("db1111db", DECIMAL_TO_BINARY.decimal_to_binary(15));
            assertEquals("db100000db", DECIMAL_TO_BINARY.decimal_to_binary(32));
            assertEquals("db1db", DECIMAL_TO_BINARY.decimal_to_binary(1));
            assertEquals("db101db", DECIMAL_TO_BINARY.decimal_to_binary(5));
        }

    @Test
        void test_openai_1() {
            assertEquals("db0db", DECIMAL_TO_BINARY.decimal_to_binary(0));
        }
}

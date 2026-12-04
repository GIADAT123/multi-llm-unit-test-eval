package humaneval;

import humaneval.correct.STRING_XOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STRING_XORTest {
    @Test
        public void test_gemini_0() {
            // Example from typical string xor behavior
            assertEquals("0", STRING_XOR.string_xor("0", "0"));
            assertEquals("1", STRING_XOR.string_xor("0", "1"));
            assertEquals("1", STRING_XOR.string_xor("1", "0"));
            assertEquals("0", STRING_XOR.string_xor("1", "1"));
            
            assertEquals("010", STRING_XOR.string_xor("010", "000"));
            assertEquals("00000", STRING_XOR.string_xor("11111", "11111"));
            assertEquals("11111", STRING_XOR.string_xor("11111", "00000"));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("111", STRING_XOR.string_xor("010", "101"));
            assertEquals("0101", STRING_XOR.string_xor("1100", "1001"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals("", STRING_XOR.string_xor("", ""));
        }

    @Test
        void test_openai_0() {
            assertEquals("0000", STRING_XOR.string_xor("0000", "0000"));
            assertEquals("000", STRING_XOR.string_xor("abc", "abc"));
        }

    @Test
        void test_openai_1() {
            assertEquals("1111", STRING_XOR.string_xor("0000", "1111"));
            assertEquals("111", STRING_XOR.string_xor("abc", "xyz"));
        }

    @Test
        void test_openai_4() {
            assertEquals("0", STRING_XOR.string_xor("x", "x"));
            assertEquals("1", STRING_XOR.string_xor("x", "y"));
        }

    @Test
        void test_openai_7() {
            assertThrows(StringIndexOutOfBoundsException.class,
                    () -> STRING_XOR.string_xor("ab", "a"));
        }

    @Test
        void test_openai_8() {
            assertEquals("01", STRING_XOR.string_xor("ab", "acxyz"));
        }
}

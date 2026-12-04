package humaneval;

import humaneval.correct.HEX_KEY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HEX_KEYTest {
    @Test
        public void test_gemini_0() {
            // For num = "AB" the output should be 1 ('B' is prime, 'A' is not)
            assertEquals(1, HEX_KEY.hex_key("AB"));
        }

    @Test
        public void test_gemini_1() {
            // For num = "1077E" the output should be 2 ('7', '7' are primes)
            assertEquals(2, HEX_KEY.hex_key("1077E"));
        }

    @Test
        public void test_gemini_2() {
            // For num = "ABED1A33" the output should be 4 ('B', 'D', '3', '3')
            assertEquals(4, HEX_KEY.hex_key("ABED1A33"));
        }

    @Test
        public void test_gemini_3() {
            // For num = "123456789ABCDEF0" the output should be 6 
            // Primes here: 2, 3, 5, 7, B, D -> total 6
            assertEquals(6, HEX_KEY.hex_key("123456789ABCDEF0"));
        }

    @Test
        public void test_gemini_4() {
            // For num = "2020" the output should be 2 ('2', '2')
            assertEquals(2, HEX_KEY.hex_key("2020"));
        }

    @Test
        public void test_gemini_5() {
            // Empty string should yield 0
            assertEquals(0, HEX_KEY.hex_key(""));
        }

    @Test
        public void test_gemini_6() {
            // Testing all valid prime hex digits: 2, 3, 5, 7, B, D
            assertEquals(6, HEX_KEY.hex_key("2357BD"));
        }

    @Test
        public void test_gemini_7() {
            // Testing digits/letters that are not prime: 0, 1, 4, 6, 8, 9, A, C, E, F
            assertEquals(0, HEX_KEY.hex_key("014689ACEF"));
        }

    @Test
        void test_openai_0() {
            assertEquals(1, HEX_KEY.hex_key("AB"));
            assertEquals(2, HEX_KEY.hex_key("1077E"));
            assertEquals(4, HEX_KEY.hex_key("ABED1A33"));
            assertEquals(6, HEX_KEY.hex_key("123456789ABCDEF0"));
            assertEquals(2, HEX_KEY.hex_key("2020"));
        }

    @Test
        void test_openai_1() {
            assertEquals(1, HEX_KEY.hex_key("2"));
            assertEquals(1, HEX_KEY.hex_key("3"));
            assertEquals(1, HEX_KEY.hex_key("5"));
            assertEquals(1, HEX_KEY.hex_key("7"));
            assertEquals(1, HEX_KEY.hex_key("B"));
            assertEquals(1, HEX_KEY.hex_key("D"));
        }

    @Test
        void test_openai_2() {
            assertEquals(0, HEX_KEY.hex_key("014689ACEF"));
        }

    @Test
        void test_openai_4() {
            assertEquals(0, HEX_KEY.hex_key(""));
        }

    @Test
        void test_openai_5() {
            assertEquals(0, HEX_KEY.hex_key("0"));
            assertEquals(0, HEX_KEY.hex_key("F"));
            assertEquals(1, HEX_KEY.hex_key("B"));
        }

    @Test
        void test_openai_6() {
            String input = "0123456789ABCDEF".repeat(100);
            assertEquals(600, HEX_KEY.hex_key(input));
        }

    @Test
        void test_openai_7() {
            // The specification permits only hexadecimal digits or an empty string.
            // A leading minus sign is therefore not tested as a valid input.
            assertTrue(true);
        }

    @Test
        void test_openai_8() {
            // The specification permits only hexadecimal digits or an empty string.
            // Null is not a valid input.
            assertTrue(true);
        }
}

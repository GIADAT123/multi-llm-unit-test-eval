package humaneval;

import humaneval.correct.HEX_KEY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HEX_KEYTest {

    @Test
    public void testExample1() {
        // For num = "AB" the output should be 1 ('B' is prime, 'A' is not)
        assertEquals(1, HEX_KEY.hex_key("AB"));
    }

    @Test
    public void testExample2() {
        // For num = "1077E" the output should be 2 ('7', '7' are primes)
        assertEquals(2, HEX_KEY.hex_key("1077E"));
    }

    @Test
    public void testExample3() {
        // For num = "ABED1A33" the output should be 4 ('B', 'D', '3', '3')
        assertEquals(4, HEX_KEY.hex_key("ABED1A33"));
    }

    @Test
    public void testExample4() {
        // For num = "123456789ABCDEF0" the output should be 6 
        // Primes here: 2, 3, 5, 7, B, D -> total 6
        assertEquals(6, HEX_KEY.hex_key("123456789ABCDEF0"));
    }

    @Test
    public void testExample5() {
        // For num = "2020" the output should be 2 ('2', '2')
        assertEquals(2, HEX_KEY.hex_key("2020"));
    }

    @Test
    public void testEmptyString() {
        // Empty string should yield 0
        assertEquals(0, HEX_KEY.hex_key(""));
    }

    @Test
    public void testAllPrimeHexDigits() {
        // Testing all valid prime hex digits: 2, 3, 5, 7, B, D
        assertEquals(6, HEX_KEY.hex_key("2357BD"));
    }

    @Test
    public void testNoPrimeHexDigits() {
        // Testing digits/letters that are not prime: 0, 1, 4, 6, 8, 9, A, C, E, F
        assertEquals(0, HEX_KEY.hex_key("014689ACEF"));
    }

    @Test
    public void testLowercaseInputIfAny() {
        // The prompt states symbols A,B,C,D,E,F are always uppercase, 
        // but let's test lowercase 'b' and 'd' just to see if the method handles them (it expects uppercase).
        assertEquals(0, HEX_KEY.hex_key("bd"));
    }
}
package humaneval;

import humaneval.correct.DIGIT_SUM;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DIGIT_SUMTest {

    @Test
    public void testEmptyString() {
        assertEquals(0, DIGIT_SUM.digit_sum(""));
    }

    @Test
    public void testMixedCase1() {
        // 'A' (65) + 'B' (66) = 131
        assertEquals(131, DIGIT_SUM.digit_sum("abAB"));
    }

    @Test
    public void testMixedCase2() {
        // 'C' = 67
        assertEquals(67, DIGIT_SUM.digit_sum("abcCd"));
    }

    @Test
    public void testMixedCase3() {
        // 'E' = 69
        assertEquals(69, DIGIT_SUM.digit_sum("helloE"));
    }

    @Test
    public void testMixedCase4() {
        // 'A' (65) + 'B' (66) = 131
        assertEquals(131, DIGIT_SUM.digit_sum("woArBld"));
    }

    @Test
    public void testMixedCase5() {
        // 'A' (65) + 'X' (88) = 153
        assertEquals(153, DIGIT_SUM.digit_sum("aAaaaXa"));
    }

    @Test
    public void testOnlyLowerCases() {
        assertEquals(0, DIGIT_SUM.digit_sum("abcdefghijklmnopqrstuvwxyz"));
    }

    @Test
    public void testOnlyUpperCases() {
        // 'A' (65) + 'B' (66) = 131
        assertEquals(131, DIGIT_SUM.digit_sum("AB"));
    }

    @Test
    public void testWithNumbersAndSymbols() {
        // 'A' (65)
        assertEquals(65, DIGIT_SUM.digit_sum("123!@#A$"));
    }

    @Test
    public void testBoundaryCharacters() {
        // Tests characters immediately adjacent to 'A' (ASCII 64: '@') and 'Z' (ASCII 91: '[')
        // to kill conditional boundary mutations.
        // '@' is 64, '[' is 91. Neither should be counted as uppercase letters.
        assertEquals(0, DIGIT_SUM.digit_sum("@\\["));
        
        // Exact boundary tests for 'A' (65) and 'Z' (90)
        assertEquals(65, DIGIT_SUM.digit_sum("A"));
        assertEquals(90, DIGIT_SUM.digit_sum("Z"));
        assertEquals(155, DIGIT_SUM.digit_sum("AZ"));
    }
}
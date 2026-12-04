package humaneval;

import humaneval.correct.DIGIT_SUM;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DIGIT_SUMTest {

    @Test
    public void testDigitSum() {
        assertEquals(0, DIGIT_SUM.digit_sum(""), "Empty string should return 0");
        assertEquals(131, DIGIT_SUM.digit_sum("abAB"), "Mixed case string should return sum of upper case ASCII codes");
        assertEquals(67, DIGIT_SUM.digit_sum("abcCd"), "String with upper and lower case should return sum of upper case only");
        assertEquals(69, DIGIT_SUM.digit_sum("helloE"), "String with one upper case character should return its ASCII code");
        assertEquals(131, DIGIT_SUM.digit_sum("woArBld"), "String with multiple upper case characters should return their sum");
        assertEquals(153, DIGIT_SUM.digit_sum("aAaaaXa"), "String with repeated upper case characters should return their sum");
        
        // Additional tests for non-alphabetic characters and edge cases
        assertEquals(0, DIGIT_SUM.digit_sum("12345!@#$"), "String with only numbers and symbols should return 0");
        assertEquals(195, DIGIT_SUM.digit_sum("ABC"), "String with only upper case characters should return their exact sum ('A'=65, 'B'=66, 'C'=67)");
        assertEquals(0, DIGIT_SUM.digit_sum("abcdefghijklmnopqrstuvwxyz"), "String with only lower case characters should return 0");
    }
}
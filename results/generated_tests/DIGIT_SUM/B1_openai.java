package humaneval;

import humaneval.correct.DIGIT_SUM;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DIGIT_SUMTest {

    @Test
    void returnsZeroForEmptyString() {
        assertEquals(0, DIGIT_SUM.digit_sum(""));
    }

    @Test
    void sumsOnlyUppercaseAsciiLetters() {
        assertEquals(131, DIGIT_SUM.digit_sum("abAB"));
        assertEquals(67, DIGIT_SUM.digit_sum("abcCd"));
        assertEquals(69, DIGIT_SUM.digit_sum("helloE"));
        assertEquals(131, DIGIT_SUM.digit_sum("woArBld"));
        assertEquals(153, DIGIT_SUM.digit_sum("aAaaaXa"));
    }

    @Test
    void handlesUppercaseAsciiBoundaries() {
        assertEquals((int) 'A', DIGIT_SUM.digit_sum("A"));
        assertEquals((int) 'Z', DIGIT_SUM.digit_sum("Z"));
        assertEquals((int) 'A' + (int) 'Z', DIGIT_SUM.digit_sum("AZ"));
    }

    @Test
    void ignoresLowercaseDigitsPunctuationAndNonAsciiCharacters() {
        assertEquals(0, DIGIT_SUM.digit_sum("abcdefghijklmnopqrstuvwxyz"));
        assertEquals(0, DIGIT_SUM.digit_sum("0123456789 !@#$%^&*()"));
        assertEquals(0, DIGIT_SUM.digit_sum("éΩ中"));
        assertEquals((int) 'B' + (int) 'Y', DIGIT_SUM.digit_sum("aB-éΩYz"));
    }

    @Test
    void handlesRepeatedUppercaseLettersAndMixedInput() {
        assertEquals(3 * (int) 'M', DIGIT_SUM.digit_sum("MMM"));
        assertEquals((int) 'C' + (int) 'D' + (int) 'E',
                DIGIT_SUM.digit_sum("cC!dD3eE"));
    }

    @Test
    void returnsZeroWhenInputContainsNoUppercaseAsciiLetters() {
        assertEquals(0, DIGIT_SUM.digit_sum("lowercase only"));
    }
}
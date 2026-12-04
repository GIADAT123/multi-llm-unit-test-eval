package humaneval;

import humaneval.correct.FLIP_CASE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FLIP_CASETest {

    @Test
    public void testStandardMixedCaseString() {
        String input = "Hello World";
        String expected = "hELLO wORLD";
        assertEquals(expected, FLIP_CASE.flip_case(input));
    }

    @Test
    public void testAllLowercaseString() {
        String input = "java";
        String expected = "JAVA";
        assertEquals(expected, FLIP_CASE.flip_case(input));
    }

    @Test
    public void testAllUppercaseString() {
        String input = "JAVA";
        String expected = "java";
        assertEquals(expected, FLIP_CASE.flip_case(input));
    }

    @Test
    public void testEmptyString() {
        String input = "";
        String expected = "";
        assertEquals(expected, FLIP_CASE.flip_case(input));
    }

    @Test
    public void testStringWithNumbersAndSymbols() {
        String input = "Hello 123!@#";
        String expected = "hELLO 123!@#";
        assertEquals(expected, FLIP_CASE.flip_case(input));
    }

    @Test
    public void testSingleCharacterLowercase() {
        String input = "a";
        String expected = "A";
        assertEquals(expected, FLIP_CASE.flip_case(input));
    }

    @Test
    public void testSingleCharacterUppercase() {
        String input = "Z";
        String expected = "z";
        assertEquals(expected, FLIP_CASE.flip_case(input));
    }
}
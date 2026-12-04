package humaneval;

import humaneval.correct.SOLVE_STRING;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SOLVE_STRINGTest {

    @Test
    public void testExample1() {
        // Example from prompt: solve("1234") = "4321" (contains no letters, reverse the string)
        assertEquals("4321", SOLVE_STRING.solve_string("1234"));
    }

    @Test
    public void testExample2() {
        // Example from prompt: solve("ab") = "AB"
        assertEquals("AB", SOLVE_STRING.solve_string("ab"));
    }

    @Test
    public void testExample3() {
        // Example from prompt: solve("#a@C") = "#A@c"
        assertEquals("#A@c", SOLVE_STRING.solve_string("#a@C"));
    }

    @Test
    public void testAllUpperCaseLetters() {
        assertEquals("abc", SOLVE_STRING.solve_string("ABC"));
    }

    @Test
    public void testMixedLettersAndNumbersWithLetters() {
        assertEquals("hELLO123", SOLVE_STRING.solve_string("Hello123"));
    }

    @Test
    public void testOnlySpecialCharactersAndNumbers() {
        // Contains no letters, should reverse the entire string
        assertEquals("!987654321#", SOLVE_STRING.solve_string("#123456789!"));
    }

    @Test
    public void testSingleLetterLowerCase() {
        assertEquals("Z", SOLVE_STRING.solve_string("z"));
    }

    @Test
    public void testSingleLetterUpperCase() {
        assertEquals("z", SOLVE_STRING.solve_string("Z"));
    }

    @Test
    public void testSingleNonLetterCharacter() {
        assertEquals("9", SOLVE_STRING.solve_string("9"));
    }

    @Test
    public void testEmptyString() {
        assertEquals("", SOLVE_STRING.solve_string(""));
    }
}
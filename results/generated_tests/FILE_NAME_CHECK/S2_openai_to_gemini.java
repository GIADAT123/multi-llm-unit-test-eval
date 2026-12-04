package humaneval;

import humaneval.correct.FILE_NAME_CHECK;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FILE_NAME_CHECKTest {

    @Test
    void acceptsValidNames() {
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("example.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Example.exe"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a.dll"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("file123.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("A1b2C3.dll"));
    }

    @Test
    void acceptsExactlyThreeDigits() {
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("file123.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a1b2c3.exe"));
    }

    @Test
    void rejectsMoreThanThreeDigits() {
        assertEquals("No", FILE_NAME_CHECK.file_name_check("file1234.txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("a1b2c3d4.dll"));
        // Additional tests targeting boundary condition mutants for digit count (> 3)
        // Testing exactly 4 digits
        assertEquals("No", FILE_NAME_CHECK.file_name_check("abc1234.txt"));
    }

    @Test
    void testsExactDigitCountBoundaries() {
        // Testing 3 digits vs 4 digits to kill conditionals boundary mutants around digit_cnt > 3
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("abc123.txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("abc1234.txt"));
    }

    @Test
    void testsLatinAlphabetBoundaries() {
        // Testing characters just outside 'a'-'z' and 'A'-'Z' to kill boundary mutants (Lines 26 & 30)
        // ASCII before 'A' (65) is '@' (64)
        assertEquals("No", FILE_NAME_CHECK.file_name_check("@bc.txt"));
        // ASCII after 'Z' (90) is '[' (91)
        assertEquals("No", FILE_NAME_CHECK.file_name_check("[bc.txt"));
        // ASCII before 'a' (97) is '`' (96)
        assertEquals("No", FILE_NAME_CHECK.file_name_check("`bc.txt"));
        // ASCII after 'z' (122) is '{' (123)
        assertEquals("No", FILE_NAME_CHECK.file_name_check("{bc.txt"));

        // Confirming boundaries themselves ('A', 'Z', 'a', 'z') work correctly
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Abc.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Zbc.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("abc.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("zbc.txt"));
    }

    @Test
    void rejectsInvalidOrMissingExtensions() {
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example.pdf"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example.TXT"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example."));
    }

    @Test
    void rejectsInvalidDotCounts() {
        assertEquals("No", FILE_NAME_CHECK.file_name_check(".txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example..txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example.txt.bak"));
    }

    @Test
    void rejectsEmptyNamesAndNamesNotStartingWithLatinLetters() {
        assertEquals("No", FILE_NAME_CHECK.file_name_check(""));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("1example.dll"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("_example.txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("-example.exe"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("éxample.txt"));
    }

    @Test
    void handlesOtherCharactersInTheBaseNameAccordingToTheSpecifiedRules() {
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a-b_c!.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a .exe"));
    }

    @Test
    void rejectsNullInput() {
        assertThrows(NullPointerException.class,
                () -> FILE_NAME_CHECK.file_name_check(null));
    }
}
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
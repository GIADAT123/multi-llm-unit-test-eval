package humaneval;

import humaneval.correct.FILE_NAME_CHECK;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FILE_NAME_CHECKTest {

    @Test
    public void testValidFileNames() {
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("example.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Example.exe"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a1b2c3.dll"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("test123file.txt"));
    }

    @Test
    public void testInvalidStartCharacter() {
        // Does not start with a latin alphabet letter
        assertEquals("No", FILE_NAME_CHECK.file_name_check("1example.dll"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("_example.txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check(".txt"));
    }

    @Test
    public void testInvalidDotCount() {
        // Must contain exactly one dot
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example.txt.bak"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("exampletxt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("ex..ample.txt"));
    }

    @Test
    public void testInvalidExtension() {
        // Extension must be one of ['txt', 'exe', 'dll']
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example.doc"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example.TXT"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example."));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example"));
    }

    @Test
    public void testDigitCountLimit() {
        // Maximum of three digits allowed in the entire file name
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("abc123d.txt")); // exactly 3 digits
        assertEquals("No", FILE_NAME_CHECK.file_name_check("abc1234d.txt"));  // 4 digits
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a1b2c3d.dll")); // 3 digits
        assertEquals("No", FILE_NAME_CHECK.file_name_check("a1b2c3d4.dll")); // 4 digits
    }

    @Test
    public void testEmptySubstringBeforeDot() {
        assertEquals("No", FILE_NAME_CHECK.file_name_check(".txt"));
    }

    @Test
    public void testNullInput() {
        assertThrows(NullPointerException.class, () -> {
            FILE_NAME_CHECK.file_name_check(null);
        });
    }
}
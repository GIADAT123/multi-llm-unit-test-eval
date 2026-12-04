package humaneval;

import humaneval.correct.FILE_NAME_CHECK;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FILE_NAME_CHECKTest {

    @Test
    void testValidFileName() {
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("example.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("A123.exe"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Z.dll"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("z.exe"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Z.dll"));
    }

    @Test
    void testInvalidFileName() {
        assertEquals("No", FILE_NAME_CHECK.file_name_check("123.txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example..txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example.pdf"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("1example.dll"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("example.txt1"));
    }

    @Test
    void testBoundaryValues() {
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("A000.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Z999.exe"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("A0000.txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("Z9999.exe"));
    }

    @Test
    void testEdgeCases() {
        assertEquals("No", FILE_NAME_CHECK.file_name_check(""));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("."));
        assertEquals("No", FILE_NAME_CHECK.file_name_check(".txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("txt."));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("txt.txt.txt"));
    }

    @Test
    void testAlphabetBoundariesAndMutants() {
        // Test characters just outside 'a'..'z' and 'A'..'Z' to kill ConditionalsBoundaryMutator
        // ASCII '`' is 'a' - 1, '{' is 'z' + 1
        assertEquals("No", FILE_NAME_CHECK.file_name_check("`example.txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("{example.txt"));

        // ASCII '@' is 'A' - 1, '[' is 'Z' + 1
        assertEquals("No", FILE_NAME_CHECK.file_name_check("@example.txt"));
        assertEquals("No", FILE_NAME_CHECK.file_name_check("[example.txt"));
        
        // Exact boundary checks for 'a', 'z', 'A', 'Z'
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("z.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("A.txt"));
        assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Z.txt"));
    }
}
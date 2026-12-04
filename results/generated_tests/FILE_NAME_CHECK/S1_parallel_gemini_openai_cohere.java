package humaneval;

import humaneval.correct.FILE_NAME_CHECK;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FILE_NAME_CHECKTest {
    @Test
        public void test_gemini_0() {
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("example.txt"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Example.exe"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a1b2c3.dll"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("test123file.txt"));
        }

    @Test
        public void test_gemini_1() {
            // Does not start with a latin alphabet letter
            assertEquals("No", FILE_NAME_CHECK.file_name_check("1example.dll"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("_example.txt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check(".txt"));
        }

    @Test
        public void test_gemini_2() {
            // Must contain exactly one dot
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example.txt.bak"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("exampletxt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("ex..ample.txt"));
        }

    @Test
        public void test_gemini_3() {
            // Extension must be one of ['txt', 'exe', 'dll']
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example.doc"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example.TXT"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example."));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example"));
        }

    @Test
        public void test_gemini_4() {
            // Maximum of three digits allowed in the entire file name
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("abc123d.txt")); // exactly 3 digits
            assertEquals("No", FILE_NAME_CHECK.file_name_check("abc1234d.txt"));  // 4 digits
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a1b2c3d.dll")); // 3 digits
            assertEquals("No", FILE_NAME_CHECK.file_name_check("a1b2c3d4.dll")); // 4 digits
        }

    @Test
        public void test_gemini_5() {
            assertEquals("No", FILE_NAME_CHECK.file_name_check(".txt"));
        }

    @Test
        public void test_gemini_6() {
            assertThrows(NullPointerException.class, () -> {
                FILE_NAME_CHECK.file_name_check(null);
            });
        }

    @Test
        void test_openai_0() {
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("example.txt"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Example.exe"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a.dll"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("file123.txt"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("A1b2C3.dll"));
        }

    @Test
        void test_openai_1() {
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("file123.txt"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a1b2c3.exe"));
        }

    @Test
        void test_openai_2() {
            assertEquals("No", FILE_NAME_CHECK.file_name_check("file1234.txt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("a1b2c3d4.dll"));
        }

    @Test
        void test_openai_3() {
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example.pdf"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example.TXT"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example."));
        }

    @Test
        void test_openai_4() {
            assertEquals("No", FILE_NAME_CHECK.file_name_check(".txt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example..txt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example.txt.bak"));
        }

    @Test
        void test_openai_5() {
            assertEquals("No", FILE_NAME_CHECK.file_name_check(""));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("1example.dll"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("_example.txt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("-example.exe"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("éxample.txt"));
        }

    @Test
        void test_openai_6() {
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a-b_c!.txt"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("a .exe"));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class,
                    () -> FILE_NAME_CHECK.file_name_check(null));
        }

    @Test
        void test_cohere_0() {
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("example.txt"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("A123.exe"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Z.dll"));
        }

    @Test
        void test_cohere_1() {
            assertEquals("No", FILE_NAME_CHECK.file_name_check("123.txt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example..txt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example.pdf"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("1example.dll"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("example.txt1"));
        }

    @Test
        void test_cohere_2() {
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("A000.txt"));
            assertEquals("Yes", FILE_NAME_CHECK.file_name_check("Z999.exe"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("A0000.txt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("Z9999.exe"));
        }

    @Test
        void test_cohere_3() {
            assertEquals("No", FILE_NAME_CHECK.file_name_check(""));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("."));
            assertEquals("No", FILE_NAME_CHECK.file_name_check(".txt"));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("txt."));
            assertEquals("No", FILE_NAME_CHECK.file_name_check("txt.txt.txt"));
        }
}

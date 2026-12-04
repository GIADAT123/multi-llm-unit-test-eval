package humaneval;

import humaneval.correct.SOLVE_STRING;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SOLVE_STRINGTest {
    @Test
        public void test_gemini_0() {
            // Example from prompt: solve("1234") = "4321" (contains no letters, reverse the string)
            assertEquals("4321", SOLVE_STRING.solve_string("1234"));
        }

    @Test
        public void test_gemini_1() {
            // Example from prompt: solve("ab") = "AB"
            assertEquals("AB", SOLVE_STRING.solve_string("ab"));
        }

    @Test
        public void test_gemini_2() {
            // Example from prompt: solve("#a@C") = "#A@c"
            assertEquals("#A@c", SOLVE_STRING.solve_string("#a@C"));
        }

    @Test
        public void test_gemini_3() {
            assertEquals("abc", SOLVE_STRING.solve_string("ABC"));
        }

    @Test
        public void test_gemini_4() {
            assertEquals("hELLO123", SOLVE_STRING.solve_string("Hello123"));
        }

    @Test
        public void test_gemini_5() {
            // Contains no letters, should reverse the entire string
            assertEquals("!987654321#", SOLVE_STRING.solve_string("#123456789!"));
        }

    @Test
        public void test_gemini_6() {
            assertEquals("Z", SOLVE_STRING.solve_string("z"));
        }

    @Test
        public void test_gemini_7() {
            assertEquals("z", SOLVE_STRING.solve_string("Z"));
        }

    @Test
        public void test_gemini_8() {
            assertEquals("9", SOLVE_STRING.solve_string("9"));
        }

    @Test
        public void test_gemini_9() {
            assertEquals("", SOLVE_STRING.solve_string(""));
        }

    @Test
        void test_openai_0() {
            assertEquals("AB", SOLVE_STRING.solve_string("ab"));
            assertEquals("#A@c", SOLVE_STRING.solve_string("#a@C"));
            assertEquals("hELLO, wORLD! 123", SOLVE_STRING.solve_string("Hello, World! 123"));
        }

    @Test
        void test_openai_1() {
            assertEquals("4321", SOLVE_STRING.solve_string("1234"));
            assertEquals("!@#", SOLVE_STRING.solve_string("#@!"));
            assertEquals("  ", SOLVE_STRING.solve_string("  "));
        }

    @Test
        void test_openai_3() {
            assertEquals("A", SOLVE_STRING.solve_string("a"));
            assertEquals("a", SOLVE_STRING.solve_string("A"));
            assertEquals("7", SOLVE_STRING.solve_string("7"));
        }

    @Test
        void test_openai_4() {
            assertEquals("Äö", SOLVE_STRING.solve_string("äÖ"));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> SOLVE_STRING.solve_string(null));
        }
}

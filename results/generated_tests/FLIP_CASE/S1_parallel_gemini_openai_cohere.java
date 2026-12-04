package humaneval;

import humaneval.correct.FLIP_CASE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FLIP_CASETest {
    @Test
        public void test_gemini_0() {
            String input = "Hello World";
            String expected = "hELLO wORLD";
            assertEquals(expected, FLIP_CASE.flip_case(input));
        }

    @Test
        public void test_gemini_1() {
            String input = "java";
            String expected = "JAVA";
            assertEquals(expected, FLIP_CASE.flip_case(input));
        }

    @Test
        public void test_gemini_2() {
            String input = "JAVA";
            String expected = "java";
            assertEquals(expected, FLIP_CASE.flip_case(input));
        }

    @Test
        public void test_gemini_3() {
            String input = "";
            String expected = "";
            assertEquals(expected, FLIP_CASE.flip_case(input));
        }

    @Test
        public void test_gemini_4() {
            String input = "Hello 123!@#";
            String expected = "hELLO 123!@#";
            assertEquals(expected, FLIP_CASE.flip_case(input));
        }

    @Test
        public void test_gemini_5() {
            String input = "a";
            String expected = "A";
            assertEquals(expected, FLIP_CASE.flip_case(input));
        }

    @Test
        public void test_gemini_6() {
            String input = "Z";
            String expected = "z";
            assertEquals(expected, FLIP_CASE.flip_case(input));
        }

    @Test
        void test_openai_0() {
            assertEquals("HELLO", FLIP_CASE.flip_case("hello"));
        }

    @Test
        void test_openai_1() {
            assertEquals("hello", FLIP_CASE.flip_case("HELLO"));
        }

    @Test
        void test_openai_3() {
            assertEquals("123 !@#$%^&*()-_=+[]{}", FLIP_CASE.flip_case("123 !@#$%^&*()-_=+[]{}"));
        }

    @Test
        void test_openai_4() {
            assertEquals("a1B2c3", FLIP_CASE.flip_case("A1b2C3"));
        }

    @Test
        void test_openai_5() {
            assertEquals("", FLIP_CASE.flip_case(""));
        }

    @Test
        void test_openai_6() {
            assertEquals("ÄÖÜäöü", FLIP_CASE.flip_case("äöüÄÖÜ"));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> FLIP_CASE.flip_case(null));
        }

    @Test
        public void test_cohere_2() {
            assertEquals("", FLIP_CASE.flip_case(""));
            assertEquals(" ", FLIP_CASE.flip_case(" "));
            assertEquals("!@#$%", FLIP_CASE.flip_case("!@#$%"));
        }
}

package humaneval;

import humaneval.correct.INT_TO_MINI_ROMAN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class INT_TO_MINI_ROMANTest {
    @Test
        public void test_gemini_0() {
            assertEquals("xix", INT_TO_MINI_ROMAN.int_to_mini_roman(19));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("clii", INT_TO_MINI_ROMAN.int_to_mini_roman(152));
        }

    @Test
        public void test_gemini_2() {
            assertEquals("cdxxvi", INT_TO_MINI_ROMAN.int_to_mini_roman(426));
        }

    @Test
        public void test_gemini_3() {
            assertEquals("i", INT_TO_MINI_ROMAN.int_to_mini_roman(1));
        }

    @Test
        public void test_gemini_4() {
            assertEquals("m", INT_TO_MINI_ROMAN.int_to_mini_roman(1000));
        }

    @Test
        public void test_gemini_5() {
            assertEquals("iv", INT_TO_MINI_ROMAN.int_to_mini_roman(4));
            assertEquals("ix", INT_TO_MINI_ROMAN.int_to_mini_roman(9));
            assertEquals("xl", INT_TO_MINI_ROMAN.int_to_mini_roman(40));
            assertEquals("xc", INT_TO_MINI_ROMAN.int_to_mini_roman(90));
            assertEquals("cd", INT_TO_MINI_ROMAN.int_to_mini_roman(400));
            assertEquals("cm", INT_TO_MINI_ROMAN.int_to_mini_roman(900));
        }

    @Test
        void test_openai_0() {
            assertEquals("xix", INT_TO_MINI_ROMAN.int_to_mini_roman(19));
            assertEquals("clii", INT_TO_MINI_ROMAN.int_to_mini_roman(152));
            assertEquals("cdxxvi", INT_TO_MINI_ROMAN.int_to_mini_roman(426));
        }

    @Test
        void test_openai_1() {
            assertEquals("i", INT_TO_MINI_ROMAN.int_to_mini_roman(1));
            assertEquals("m", INT_TO_MINI_ROMAN.int_to_mini_roman(1000));
        }

    @Test
        void test_openai_3() {
            assertEquals("iii", INT_TO_MINI_ROMAN.int_to_mini_roman(3));
            assertEquals("xxxix", INT_TO_MINI_ROMAN.int_to_mini_roman(39));
            assertEquals("mcmxciv", INT_TO_MINI_ROMAN.int_to_mini_roman(1994));
        }

    @Test
        void test_openai_4() {
            int[] values = {1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000};
            String[] expected = {"i", "iv", "v", "ix", "x", "xl", "l", "xc", "c", "cd", "d", "cm", "m"};
    
            for (int i = 0; i < values.length; i++) {
                assertEquals(expected[i], INT_TO_MINI_ROMAN.int_to_mini_roman(values[i]));
            }
        }
}

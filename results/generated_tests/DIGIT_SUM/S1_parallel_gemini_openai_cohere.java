package humaneval;

import humaneval.correct.DIGIT_SUM;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DIGIT_SUMTest {
    @Test
        public void test_gemini_0() {
            assertEquals(0, DIGIT_SUM.digit_sum(""));
        }

    @Test
        public void test_gemini_1() {
            // 'A' (65) + 'B' (66) = 131
            assertEquals(131, DIGIT_SUM.digit_sum("abAB"));
        }

    @Test
        public void test_gemini_2() {
            // 'C' = 67
            assertEquals(67, DIGIT_SUM.digit_sum("abcCd"));
        }

    @Test
        public void test_gemini_3() {
            // 'E' = 69
            assertEquals(69, DIGIT_SUM.digit_sum("helloE"));
        }

    @Test
        public void test_gemini_4() {
            // 'A' (65) + 'B' (66) = 131
            assertEquals(131, DIGIT_SUM.digit_sum("woArBld"));
        }

    @Test
        public void test_gemini_5() {
            // 'A' (65) + 'X' (88) = 153
            assertEquals(153, DIGIT_SUM.digit_sum("aAaaaXa"));
        }

    @Test
        public void test_gemini_6() {
            assertEquals(0, DIGIT_SUM.digit_sum("abcdefghijklmnopqrstuvwxyz"));
        }

    @Test
        public void test_gemini_7() {
            // 'A' (65) + 'B' (66) = 131
            assertEquals(131, DIGIT_SUM.digit_sum("AB"));
        }

    @Test
        public void test_gemini_8() {
            // 'A' (65)
            assertEquals(65, DIGIT_SUM.digit_sum("123!@#A$"));
        }

    @Test
        void test_openai_1() {
            assertEquals(131, DIGIT_SUM.digit_sum("abAB"));
            assertEquals(67, DIGIT_SUM.digit_sum("abcCd"));
            assertEquals(69, DIGIT_SUM.digit_sum("helloE"));
            assertEquals(131, DIGIT_SUM.digit_sum("woArBld"));
            assertEquals(153, DIGIT_SUM.digit_sum("aAaaaXa"));
        }

    @Test
        void test_openai_2() {
            assertEquals((int) 'A', DIGIT_SUM.digit_sum("A"));
            assertEquals((int) 'Z', DIGIT_SUM.digit_sum("Z"));
            assertEquals((int) 'A' + (int) 'Z', DIGIT_SUM.digit_sum("AZ"));
        }

    @Test
        void test_openai_3() {
            assertEquals(0, DIGIT_SUM.digit_sum("abcdefghijklmnopqrstuvwxyz"));
            assertEquals(0, DIGIT_SUM.digit_sum("0123456789 !@#$%^&*()"));
            assertEquals(0, DIGIT_SUM.digit_sum("éΩ中"));
            assertEquals((int) 'B' + (int) 'Y', DIGIT_SUM.digit_sum("aB-éΩYz"));
        }

    @Test
        void test_openai_4() {
            assertEquals(3 * (int) 'M', DIGIT_SUM.digit_sum("MMM"));
            assertEquals((int) 'C' + (int) 'D' + (int) 'E',
                    DIGIT_SUM.digit_sum("cC!dD3eE"));
        }

    @Test
        void test_openai_5() {
            assertEquals(0, DIGIT_SUM.digit_sum("lowercase only"));
        }
}

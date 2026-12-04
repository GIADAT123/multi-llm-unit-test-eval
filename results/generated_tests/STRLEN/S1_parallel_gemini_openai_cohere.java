package humaneval;

import humaneval.correct.STRLEN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STRLENTest {
    @Test
        public void test_gemini_0() {
            assertEquals(0, STRLEN.strlen(""));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(5, STRLEN.strlen("hello"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(11, STRLEN.strlen("hello world"));
        }

    @Test
        public void test_gemini_3() {
            assertEquals(4, STRLEN.strlen("a@#$"));
        }

    @Test
        public void test_gemini_4() {
            assertThrows(NullPointerException.class, () -> {
                STRLEN.strlen(null);
            });
        }

    @Test
        void test_openai_0() {
            assertEquals(5, STRLEN.strlen("hello"));
            assertEquals(11, STRLEN.strlen("hello world"));
        }

    @Test
        void test_openai_2() {
            assertEquals(4, STRLEN.strlen(" a! "));
        }

    @Test
        void test_openai_4() {
            assertThrows(NullPointerException.class, () -> STRLEN.strlen(null));
        }

    @Test
        public void test_cohere_3() {
            assertEquals(1, STRLEN.strlen("a"));
        }

    @Test
        public void test_cohere_4() {
            assertEquals(1000, STRLEN.strlen("a".repeat(1000)));
        }

    @Test
        public void test_cohere_5() {
            assertThrows(IllegalArgumentException.class, () -> STRLEN.strlen("a".repeat(-1)));
        }
}

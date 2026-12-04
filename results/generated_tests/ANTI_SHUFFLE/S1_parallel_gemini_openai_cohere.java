package humaneval;

import humaneval.correct.ANTI_SHUFFLE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ANTI_SHUFFLETest {
    @Test
        public void test_gemini_0() {
            assertEquals("Hi", ANTI_SHUFFLE.anti_shuffle("Hi"));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("ehllo", ANTI_SHUFFLE.anti_shuffle("hello"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals("Hello !!!Wdlor", ANTI_SHUFFLE.anti_shuffle("Hello World!!!"));
        }

    @Test
        public void test_gemini_3() {
            assertEquals("a", ANTI_SHUFFLE.anti_shuffle("a"));
        }

    @Test
        public void test_gemini_4() {
            assertEquals("abcde", ANTI_SHUFFLE.anti_shuffle("abcde"));
        }

    @Test
        public void test_gemini_5() {
            assertEquals("abcde", ANTI_SHUFFLE.anti_shuffle("edcba"));
        }

    @Test
        void test_openai_0() {
            assertEquals("Hi", ANTI_SHUFFLE.anti_shuffle("Hi"));
            assertEquals("ehllo", ANTI_SHUFFLE.anti_shuffle("hello"));
            assertEquals("aabc", ANTI_SHUFFLE.anti_shuffle("caba"));
        }

    @Test
        void test_openai_1() {
            assertEquals("Hello !!!Wdlor",
                    ANTI_SHUFFLE.anti_shuffle("Hello World!!!"));
            assertEquals("aet bcd",
                    ANTI_SHUFFLE.anti_shuffle("tea dcb"));
        }

    @Test
        void test_openai_5() {
            assertEquals("!19abc", ANTI_SHUFFLE.anti_shuffle("c9!1ba"));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> ANTI_SHUFFLE.anti_shuffle(null));
        }
}

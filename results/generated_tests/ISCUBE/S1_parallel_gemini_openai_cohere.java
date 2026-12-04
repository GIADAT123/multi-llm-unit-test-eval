package humaneval;

import humaneval.correct.ISCUBE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ISCUBETest {
    @Test
        public void test_gemini_0() {
            assertTrue(ISCUBE.iscube(1), "iscube(1) should be True");
            assertFalse(ISCUBE.iscube(2), "iscube(2) should be False");
            assertTrue(ISCUBE.iscube(-1), "iscube(-1) should be True");
            assertTrue(ISCUBE.iscube(64), "iscube(64) should be True");
            assertTrue(ISCUBE.iscube(0), "iscube(0) should be True");
            assertFalse(ISCUBE.iscube(180), "iscube(180) should be False");
        }

    @Test
        public void test_gemini_1() {
            assertTrue(ISCUBE.iscube(-8), "iscube(-8) should be True (-2 * -2 * -2 = -8)");
            assertTrue(ISCUBE.iscube(-27), "iscube(-27) should be True (-3 * -3 * -3 = -27)");
            assertTrue(ISCUBE.iscube(-64), "iscube(-64) should be True (-4 * -4 * -4 = -64)");
            assertFalse(ISCUBE.iscube(-2), "iscube(-2) should be False");
        }

    @Test
        public void test_gemini_2() {
            assertTrue(ISCUBE.iscube(8), "iscube(8) should be True");
            assertTrue(ISCUBE.iscube(27), "iscube(27) should be True");
            assertTrue(ISCUBE.iscube(125), "iscube(125) should be True");
            assertTrue(ISCUBE.iscube(1000), "iscube(1000) should be True");
        }

    @Test
        public void test_gemini_3() {
            assertFalse(ISCUBE.iscube(3), "iscube(3) should be False");
            assertFalse(ISCUBE.iscube(4), "iscube(4) should be False");
            assertFalse(ISCUBE.iscube(9), "iscube(9) should be False");
            assertFalse(ISCUBE.iscube(99), "iscube(99) should be False");
            assertFalse(ISCUBE.iscube(100), "iscube(100) should be False");
        }

    @Test
        void test_openai_0() {
            assertTrue(ISCUBE.iscube(0));
            assertTrue(ISCUBE.iscube(1));
            assertTrue(ISCUBE.iscube(8));
            assertTrue(ISCUBE.iscube(27));
            assertTrue(ISCUBE.iscube(64));
            assertTrue(ISCUBE.iscube(1_000_000));
        }

    @Test
        void test_openai_1() {
            assertTrue(ISCUBE.iscube(-1));
            assertTrue(ISCUBE.iscube(-8));
            assertTrue(ISCUBE.iscube(-27));
            assertTrue(ISCUBE.iscube(-64));
            assertTrue(ISCUBE.iscube(-1_000_000));
        }

    @Test
        void test_openai_2() {
            assertFalse(ISCUBE.iscube(2));
            assertFalse(ISCUBE.iscube(10));
            assertFalse(ISCUBE.iscube(26));
            assertFalse(ISCUBE.iscube(28));
            assertFalse(ISCUBE.iscube(180));
            assertFalse(ISCUBE.iscube(-2));
            assertFalse(ISCUBE.iscube(-10));
            assertFalse(ISCUBE.iscube(-180));
        }

    @Test
        void test_openai_4() {
            assertFalse(ISCUBE.iscube(7));
            assertFalse(ISCUBE.iscube(9));
            assertFalse(ISCUBE.iscube(26));
            assertFalse(ISCUBE.iscube(28));
            assertFalse(ISCUBE.iscube(-7));
            assertFalse(ISCUBE.iscube(-9));
            assertFalse(ISCUBE.iscube(-26));
            assertFalse(ISCUBE.iscube(-28));
        }

    @Test
        public void test_cohere_0() {
            assertTrue(ISCUBE.iscube(1));
            assertTrue(ISCUBE.iscube(64));
            assertTrue(ISCUBE.iscube(0));
            assertTrue(ISCUBE.iscube(27));
            assertTrue(ISCUBE.iscube(1000));
        }

    @Test
        public void test_cohere_1() {
            assertTrue(ISCUBE.iscube(-1));
            assertTrue(ISCUBE.iscube(-27));
            assertTrue(ISCUBE.iscube(-64));
        }

    @Test
        public void test_cohere_2() {
            assertFalse(ISCUBE.iscube(2));
            assertFalse(ISCUBE.iscube(180));
            assertFalse(ISCUBE.iscube(100));
            assertFalse(ISCUBE.iscube(5));
        }
}

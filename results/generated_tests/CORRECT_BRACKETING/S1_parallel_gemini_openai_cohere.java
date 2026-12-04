package humaneval;

import humaneval.correct.CORRECT_BRACKETING;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CORRECT_BRACKETINGTest {
    @Test
        void test_openai_0() {
            assertTrue(CORRECT_BRACKETING.correct_bracketing(""));
            assertTrue(CORRECT_BRACKETING.correct_bracketing("<>"));
            assertTrue(CORRECT_BRACKETING.correct_bracketing("<<><>>"));
            assertTrue(CORRECT_BRACKETING.correct_bracketing("<<<<>>>>"));
            assertTrue(CORRECT_BRACKETING.correct_bracketing("<><><>"));
        }

    @Test
        void test_openai_1() {
            assertFalse(CORRECT_BRACKETING.correct_bracketing("<"));
            assertFalse(CORRECT_BRACKETING.correct_bracketing("<<"));
            assertFalse(CORRECT_BRACKETING.correct_bracketing("<>>"));
            assertFalse(CORRECT_BRACKETING.correct_bracketing("><<>"));
            assertFalse(CORRECT_BRACKETING.correct_bracketing("><"));
        }

    @Test
        void test_openai_2() {
            assertFalse(CORRECT_BRACKETING.correct_bracketing(">"));
            assertFalse(CORRECT_BRACKETING.correct_bracketing("><"));
            assertFalse(CORRECT_BRACKETING.correct_bracketing("><>"));
            assertFalse(CORRECT_BRACKETING.correct_bracketing(">>"));
        }

    @Test
        void test_openai_3() {
            assertFalse(CORRECT_BRACKETING.correct_bracketing("x"));
            assertTrue(CORRECT_BRACKETING.correct_bracketing("<x"));
            assertFalse(CORRECT_BRACKETING.correct_bracketing("x<"));
        }

    @Test
        void test_openai_4() {
            assertThrows(NullPointerException.class,
                    () -> CORRECT_BRACKETING.correct_bracketing(null));
        }
}

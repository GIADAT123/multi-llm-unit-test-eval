package humaneval;

import humaneval.correct.BELOW_ZERO;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BELOW_ZEROTest {
    @Test
        public void test_gemini_0() {
            List<Integer> operations = Collections.emptyList();
            assertFalse(BELOW_ZERO.below_zero(operations), "Empty operations list should never drop below zero balance.");
        }

    @Test
        public void test_gemini_1() {
            List<Integer> operations = Arrays.asList(1, 2, 30);
            assertFalse(BELOW_ZERO.below_zero(operations), "Balance remains positive throughout, should return false.");
        }

    @Test
        public void test_gemini_2() {
            List<Integer> operations = Arrays.asList(1, 2, -3);
            assertFalse(BELOW_ZERO.below_zero(operations), "Balance reaches 0 exactly, should not trigger below zero condition.");
        }

    @Test
        public void test_gemini_3() {
            List<Integer> operations = Arrays.asList(-1, 2, 3);
            assertTrue(BELOW_ZERO.below_zero(operations), "First operation drops balance below zero, should return true.");
        }

    @Test
        public void test_gemini_4() {
            List<Integer> operations = Arrays.asList(1, 2, -4, 10);
            assertTrue(BELOW_ZERO.below_zero(operations), "Balance drops below zero at the third operation, should return true.");
        }

    @Test
        public void test_gemini_5() {
            List<Integer> operations = Arrays.asList(10, -5, 2, -8, 5);
            assertTrue(BELOW_ZERO.below_zero(operations), "Balance hits -1 during the fourth operation, should return true.");
        }

    @Test
        public void test_gemini_6() {
            List<Integer> operations = Arrays.asList(0, 0, 0);
            assertFalse(BELOW_ZERO.below_zero(operations), "Zero operations should keep balance at 0 and return false.");
        }

    @Test
        void test_openai_0() {
            assertFalse(BELOW_ZERO.below_zero(Arrays.asList(1, 2, 3)));
            assertFalse(BELOW_ZERO.below_zero(Arrays.asList(5, -2, -3)));
            assertFalse(BELOW_ZERO.below_zero(Arrays.asList(0, 0, 0)));
        }

    @Test
        void test_openai_1() {
            assertTrue(BELOW_ZERO.below_zero(Arrays.asList(-1)));
            assertTrue(BELOW_ZERO.below_zero(Arrays.asList(3, -4)));
            assertTrue(BELOW_ZERO.below_zero(Arrays.asList(2, -1, -2, 5)));
        }

    @Test
        void test_openai_2() {
            assertFalse(BELOW_ZERO.below_zero(Arrays.asList(4, -4)));
            assertTrue(BELOW_ZERO.below_zero(Arrays.asList(4, -4, -1)));
        }

    @Test
        void test_openai_3() {
            assertFalse(BELOW_ZERO.below_zero(Collections.emptyList()));
            assertFalse(BELOW_ZERO.below_zero(Arrays.asList(0)));
            assertFalse(BELOW_ZERO.below_zero(Arrays.asList(7)));
            assertTrue(BELOW_ZERO.below_zero(Arrays.asList(-7)));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> BELOW_ZERO.below_zero(null));
        }

    @Test
        void test_openai_6() {
            List<Integer> operations = Arrays.asList(1, null);
            assertThrows(NullPointerException.class, () -> BELOW_ZERO.below_zero(operations));
        }
}

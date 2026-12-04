package humaneval;

import humaneval.correct.IS_SIMPLE_POWER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_SIMPLE_POWERTest {
    @Test
        void test_openai_0() {
            assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 4));
            assertTrue(IS_SIMPLE_POWER.is_simple_power(2, 2));
            assertTrue(IS_SIMPLE_POWER.is_simple_power(8, 2));
        }

    @Test
        void test_openai_1() {
            assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 1));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(5, 3));
        }

    @Test
        void test_openai_2() {
            assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 1));
            assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(0, 2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(0, 1));
        }

    @Test
        void test_openai_3() {
            assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, 2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(-8, 2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(2, -2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, -1));
        }

    @Test
        void test_openai_4() {
            assertTrue(IS_SIMPLE_POWER.is_simple_power(9, 3));
            assertTrue(IS_SIMPLE_POWER.is_simple_power(27, 3));
            assertTrue(IS_SIMPLE_POWER.is_simple_power(16, 4));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(10, 3));
        }

    @Test
        void test_openai_5() {
            assertTrue(IS_SIMPLE_POWER.is_simple_power(1, Integer.MAX_VALUE));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(Integer.MAX_VALUE, 2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(Integer.MIN_VALUE, 2));
        }

    @Test
        public void test_cohere_0() {
            // Normal cases
            assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 4));
            assertTrue(IS_SIMPLE_POWER.is_simple_power(2, 2));
            assertTrue(IS_SIMPLE_POWER.is_simple_power(8, 2));
    
            // Boundary values
            assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 1));
            assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 2));
            assertTrue(IS_SIMPLE_POWER.is_simple_power(2, 1));
    
            // Edge cases
            assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 1));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(5, 3));
    
            // Negative numbers
            assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, 2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(1, -2));
            assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, -2));
        }
}

package humaneval;

import humaneval.correct.ADD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ADDTest {
    @Test
        public void test_gemini_0() {
            assertEquals(5, ADD.add(2, 3));
            assertEquals(12, ADD.add(5, 7));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(5, ADD.add(5, 0));
            assertEquals(5, ADD.add(0, 5));
            assertEquals(0, ADD.add(0, 0));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(-5, ADD.add(-2, -3));
            assertEquals(-12, ADD.add(-5, -7));
        }

    @Test
        public void test_gemini_3() {
            assertEquals(1, ADD.add(-2, 3));
            assertEquals(-1, ADD.add(2, -3));
        }

    @Test
        public void test_gemini_4() {
            assertEquals(Integer.MAX_VALUE, ADD.add(Integer.MAX_VALUE, 0));
            assertEquals(Integer.MIN_VALUE, ADD.add(Integer.MIN_VALUE, 0));
        }

    @Test
        void test_openai_1() {
            assertEquals(5, ADD.add(5, 0));
            assertEquals(0, ADD.add(0, 0));
            assertEquals(-5, ADD.add(-2, -3));
            assertEquals(1, ADD.add(4, -3));
            assertEquals(-1, ADD.add(-4, 3));
        }

    @Test
        void test_openai_2() {
            assertEquals(Integer.MIN_VALUE, ADD.add(Integer.MAX_VALUE, 1));
            assertEquals(Integer.MAX_VALUE, ADD.add(Integer.MIN_VALUE, -1));
            assertEquals(-1, ADD.add(Integer.MAX_VALUE, Integer.MIN_VALUE));
        }
}

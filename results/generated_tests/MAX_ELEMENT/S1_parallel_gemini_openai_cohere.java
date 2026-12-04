package humaneval;

import humaneval.correct.MAX_ELEMENT;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MAX_ELEMENTTest {
    @Test
        public void test_gemini_0() {
            List<Integer> list = Arrays.asList(1, 2, 3, 2, 1);
            assertEquals(3, MAX_ELEMENT.max_element(list));
        }

    @Test
        public void test_gemini_1() {
            List<Integer> list = Arrays.asList(5, -2, 9, 0, 3);
            assertEquals(9, MAX_ELEMENT.max_element(list));
        }

    @Test
        public void test_gemini_2() {
            List<Integer> list = Arrays.asList(-5, -2, -9, -1);
            assertEquals(-1, MAX_ELEMENT.max_element(list));
        }

    @Test
        public void test_gemini_3() {
            List<Integer> list = Collections.singletonList(42);
            assertEquals(42, MAX_ELEMENT.max_element(list));
        }

    @Test
        public void test_gemini_4() {
            List<Integer> list = Arrays.asList(10, 5, 2, 8);
            assertEquals(10, MAX_ELEMENT.max_element(list));
        }

    @Test
        public void test_gemini_5() {
            List<Integer> list = Arrays.asList(1, 3, 5, 10);
            assertEquals(10, MAX_ELEMENT.max_element(list));
        }

    @Test
        public void test_gemini_6() {
            List<Integer> list = Arrays.asList(4, 7, 2, 7, 1);
            assertEquals(7, MAX_ELEMENT.max_element(list));
        }

    @Test
        void test_openai_0() {
            assertEquals(9, MAX_ELEMENT.max_element(Arrays.asList(1, 9, 3, 7)));
            assertEquals(10, MAX_ELEMENT.max_element(Arrays.asList(10, 2, 8, 4)));
        }

    @Test
        void test_openai_1() {
            assertEquals(42, MAX_ELEMENT.max_element(Collections.singletonList(42)));
            assertEquals(-7, MAX_ELEMENT.max_element(Collections.singletonList(-7)));
        }

    @Test
        void test_openai_2() {
            assertEquals(-1, MAX_ELEMENT.max_element(Arrays.asList(-8, -1, -4, -12)));
            assertEquals(-3, MAX_ELEMENT.max_element(Arrays.asList(-3, -9, -3)));
        }

    @Test
        void test_openai_3() {
            assertEquals(0, MAX_ELEMENT.max_element(Arrays.asList(-5, 0, -2)));
            assertEquals(7, MAX_ELEMENT.max_element(Arrays.asList(7, 1, 7, 3)));
        }

    @Test
        void test_openai_4() {
            assertEquals(Integer.MAX_VALUE,
                    MAX_ELEMENT.max_element(Arrays.asList(Integer.MIN_VALUE, 0, Integer.MAX_VALUE)));
            assertEquals(Integer.MIN_VALUE,
                    MAX_ELEMENT.max_element(Arrays.asList(Integer.MIN_VALUE, Integer.MIN_VALUE)));
        }

    @Test
        void test_openai_5() {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> MAX_ELEMENT.max_element(Collections.emptyList()));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> MAX_ELEMENT.max_element(null));
        }

    @Test
        void test_openai_7() {
            List<Integer> values = Arrays.asList(1, null, 2);
            assertThrows(NullPointerException.class,
                    () -> MAX_ELEMENT.max_element(values));
        }
}

package humaneval;

import humaneval.correct.CONCATENATE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CONCATENATETest {
    @Test
        public void test_gemini_0() {
            String[] input = {"Hello", " ", "World", "!"};
            String expected = "Hello World!";
            assertEquals(expected, CONCATENATE.concatenate(input));
        }

    @Test
        public void test_gemini_1() {
            String[] input = {};
            String expected = "";
            assertEquals(expected, CONCATENATE.concatenate(input));
        }

    @Test
        public void test_gemini_2() {
            String[] input = {"Single"};
            String expected = "Single";
            assertEquals(expected, CONCATENATE.concatenate(input));
        }

    @Test
        public void test_gemini_3() {
            String[] input = {"a", "", "b", "", "c"};
            String expected = "abc";
            assertEquals(expected, CONCATENATE.concatenate(input));
        }

    @Test
        void test_openai_0() {
            assertEquals("helloworld", CONCATENATE.concatenate(new String[]{"hello", "world"}));
        }

    @Test
        void test_openai_1() {
            assertEquals("single", CONCATENATE.concatenate(new String[]{"single"}));
        }

    @Test
        void test_openai_2() {
            assertEquals("", CONCATENATE.concatenate(new String[]{}));
        }

    @Test
        void test_openai_3() {
            assertEquals("", CONCATENATE.concatenate(new String[]{"", "", ""}));
        }

    @Test
        void test_openai_4() {
            assertEquals(" hello, world! ", CONCATENATE.concatenate(new String[]{" hello", ", ", "world! "}));
        }

    @Test
        void test_openai_5() {
            assertEquals("-12-3", CONCATENATE.concatenate(new String[]{"-1", "2", "-3"}));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> CONCATENATE.concatenate(null));
        }

    @Test
        void test_openai_7() {
            assertEquals("anullb", CONCATENATE.concatenate(new String[]{"a", null, "b"}));
        }

    @Test
        public void test_cohere_0() {
            String[] input = {"Hello", "World"};
            String expected = "HelloWorld";
            assertEquals(expected, CONCATENATE.concatenate(input));
        }

    @Test
        public void test_cohere_1() {
            String[] input = {"a", "b", "c", "d", "e"};
            String expected = "abcde";
            assertEquals(expected, CONCATENATE.concatenate(input));
        }

    @Test
        public void test_cohere_2() {
            String[] input = {"123", "456", "789"};
            String expected = "123456789";
            assertEquals(expected, CONCATENATE.concatenate(input));
        }
}

package humaneval;

import humaneval.correct.LONGEST;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LONGESTTest {
    @Test
        public void test_gemini_0() {
            List<String> input = Arrays.asList("a", "b", "c", "three", "four");
            String result = LONGEST.longest(input);
            assertEquals("three", result);
        }

    @Test
        public void test_gemini_1() {
            List<String> input = Arrays.asList("hello", "world", "java", "code");
            // "hello" and "world" both have length 5. The first one should be returned.
            String result = LONGEST.longest(input);
            assertEquals("hello", result);
        }

    @Test
        public void test_gemini_2() {
            List<String> input = Collections.singletonList("onlyone");
            String result = LONGEST.longest(input);
            assertEquals("onlyone", result);
        }

    @Test
        public void test_gemini_3() {
            List<String> input = Collections.emptyList();
            String result = LONGEST.longest(input);
            assertNull(result);
        }

    @Test
        public void test_gemini_4() {
            List<String> input = Arrays.asList("", "a", "");
            String result = LONGEST.longest(input);
            assertEquals("a", result);
        }

    @Test
        public void test_gemini_5() {
            List<String> input = Arrays.asList("", "", "");
            String result = LONGEST.longest(input);
            assertEquals("", result);
        }

    @Test
        void test_openai_0() {
            assertEquals("elephant", LONGEST.longest(
                    Arrays.asList("cat", "elephant", "dog")));
        }

    @Test
        void test_openai_1() {
            assertEquals("apple", LONGEST.longest(
                    Arrays.asList("apple", "grape", "pear")));
        }

    @Test
        void test_openai_2() {
            assertEquals("single", LONGEST.longest(
                    Collections.singletonList("single")));
        }

    @Test
        void test_openai_3() {
            assertEquals("", LONGEST.longest(Arrays.asList("", "", "")));
        }

    @Test
        void test_openai_4() {
            assertNull(LONGEST.longest(Collections.emptyList()));
        }

    @Test
        void test_openai_5() {
            assertEquals("longer", LONGEST.longest(
                    Arrays.asList("x", "longer", "short", "longer")));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> LONGEST.longest(null));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class,
                    () -> LONGEST.longest(Arrays.asList("text", null)));
        }
}

package humaneval;

import humaneval.correct.HISTOGRAM;
import java.util.HashMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HISTOGRAMTest {
    @Test
        public void test_gemini_0() {
            HashMap<Character, Integer> expected = new HashMap<>();
            HashMap<Character, Integer> actual = HISTOGRAM.histogram("");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            HashMap<Character, Integer> expected = new HashMap<>();
            expected.put('a', 1);
            HashMap<Character, Integer> actual = HISTOGRAM.histogram("a");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            HashMap<Character, Integer> expected = new HashMap<>();
            expected.put('a', 1);
            expected.put('b', 1);
            expected.put('c', 1);
            HashMap<Character, Integer> actual = HISTOGRAM.histogram("a b c");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            HashMap<Character, Integer> expected = new HashMap<>();
            expected.put('a', 2);
            expected.put('b', 2);
            HashMap<Character, Integer> actual = HISTOGRAM.histogram("a b b a");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            HashMap<Character, Integer> expected = new HashMap<>();
            expected.put('a', 2);
            expected.put('b', 2);
            HashMap<Character, Integer> actual = HISTOGRAM.histogram("a b c a b");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            HashMap<Character, Integer> expected = new HashMap<>();
            expected.put('b', 4);
            HashMap<Character, Integer> actual = HISTOGRAM.histogram("b b b b a");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            HashMap<Character, Integer> expected = new HashMap<>();
            expected.put('c', 3);
            HashMap<Character, Integer> actual = HISTOGRAM.histogram("c a c b c");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_7() {
            HashMap<Character, Integer> expected = new HashMap<>();
            expected.put('a', 2);
            expected.put('c', 2);
            // 'b' occurs only 1 time, so it should be excluded
            HashMap<Character, Integer> actual = HISTOGRAM.histogram("a b c a c");
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(new HashMap<Character, Integer>(), HISTOGRAM.histogram(""));
        }

    @Test
        void test_openai_1() {
            assertEquals(expected('a', 1), HISTOGRAM.histogram("a"));
        }

    @Test
        void test_openai_2() {
            assertEquals(expected('a', 1, 'b', 1, 'c', 1),
                    HISTOGRAM.histogram("a b c"));
        }

    @Test
        void test_openai_3() {
            assertEquals(expected('a', 2, 'b', 2),
                    HISTOGRAM.histogram("a b b a"));
            assertEquals(expected('a', 2, 'b', 2),
                    HISTOGRAM.histogram("a b c a b"));
        }

    @Test
        void test_openai_4() {
            assertEquals(expected('b', 4), HISTOGRAM.histogram("b b b b a"));
        }

    @Test
        void test_openai_5() {
            assertEquals(expected('c', 3), HISTOGRAM.histogram("a b c c c"));
        }

    @Test
        void test_openai_6() {
            assertEquals(expected('a', 2), HISTOGRAM.histogram("a z a"));
            assertEquals(expected('z', 3), HISTOGRAM.histogram("z z a z"));
        }

    @Test
        void test_openai_7() {
            String input = String.join(" ", java.util.Collections.nCopies(100, "x"));
            assertEquals(expected('x', 100), HISTOGRAM.histogram(input));
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class, () -> HISTOGRAM.histogram(null));
        }

    @Test
        public void test_cohere_0() {
            HISTOGRAM histogram = new HISTOGRAM();
            
            // Normal cases
            assertEquals(histogram.histogram("a b c"), new HashMap<Character, Integer>() {{ put('a', 1); put('b', 1); put('c', 1); }});
            assertEquals(histogram.histogram("a b b a"), new HashMap<Character, Integer>() {{ put('a', 2); put('b', 2); }});
            assertEquals(histogram.histogram("a b c a b"), new HashMap<Character, Integer>() {{ put('a', 2); put('b', 2); }});
            assertEquals(histogram.histogram("b b b b a"), new HashMap<Character, Integer>() {{ put('b', 4); }});
            
            // Boundary values
            assertEquals(histogram.histogram("a"), new HashMap<Character, Integer>() {{ put('a', 1); }});
            assertEquals(histogram.histogram("a a a a a"), new HashMap<Character, Integer>() {{ put('a', 5); }});
            
            // Edge cases
            assertEquals(histogram.histogram(""), new HashMap<>());
            assertEquals(histogram.histogram("a b c d e f g h i j"), new HashMap<Character, Integer>() {{ put('a', 1); put('b', 1); put('c', 1); put('d', 1); put('e', 1); put('f', 1); put('g', 1); put('h', 1); put('i', 1); put('j', 1); }});
            
            // Empty/null inputs
            assertEquals(histogram.histogram(null), new HashMap<>());
            assertEquals(histogram.histogram(" "), new HashMap<>());
            
            // Negative numbers (not applicable as per the specification)
        }
}

package humaneval;

import humaneval.correct.PARSE_NESTED_PARENS;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PARSE_NESTED_PARENSTest {
    @Test
        public void test_gemini_0() {
            String input = "(()()) ((())) () ((())()())";
            List<Integer> expected = List.of(2, 3, 1, 3);
            List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            String input = "((()))";
            List<Integer> expected = List.of(3);
            List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            String input = "() () ()";
            List<Integer> expected = List.of(1, 1, 1);
            List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            // Depending on split(" "), empty strings or multiple spaces might produce empty elements
            String input = "()  ()";
            List<Integer> expected = List.of(1, 0, 1);
            List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            String input = "";
            List<Integer> expected = List.of(0);
            List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList(1),
                    PARSE_NESTED_PARENS.parse_nested_parens("()"));
            assertEquals(Arrays.asList(3),
                    PARSE_NESTED_PARENS.parse_nested_parens("((()))"));
            assertEquals(Arrays.asList(1),
                    PARSE_NESTED_PARENS.parse_nested_parens("()()()"));
        }

    @Test
        void test_openai_1() {
            assertEquals(Arrays.asList(1, 2, 3),
                    PARSE_NESTED_PARENS.parse_nested_parens("() (()) ((()))"));
            assertEquals(Arrays.asList(2, 1, 2),
                    PARSE_NESTED_PARENS.parse_nested_parens("(()) () ()(())"));
        }

    @Test
        void test_openai_4() {
            assertThrows(NullPointerException.class,
                    () -> PARSE_NESTED_PARENS.parse_nested_parens(null));
        }
}

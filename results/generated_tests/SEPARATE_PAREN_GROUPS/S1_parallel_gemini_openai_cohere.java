package humaneval;

import humaneval.correct.SEPARATE_PAREN_GROUPS;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SEPARATE_PAREN_GROUPSTest {
    @Test
        public void test_gemini_0() {
            String input = "(())";
            List<String> expected = List.of("(())");
            List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            String input = "(()) ((())())";
            List<String> expected = List.of("(())", "((())())");
            List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            String input = "(()()) ((())) () ((())()())";
            List<String> expected = List.of("(()())", "((()))", "()", "((())()())");
            List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            String input = "";
            List<String> expected = Collections.emptyList();
            List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            String input = "abc 123 !@#";
            List<String> expected = Collections.emptyList();
            List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            String input = "()";
            List<String> expected = List.of("()");
            List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    Arrays.asList("((()))", "(()())"),
                    SEPARATE_PAREN_GROUPS.separate_paren_groups("((()))(()())")
            );
        }

    @Test
        void test_openai_2() {
            assertEquals(
                    Arrays.asList("()", "(())"),
                    SEPARATE_PAREN_GROUPS.separate_paren_groups("() (())")
            );
        }

    @Test
        void test_openai_3() {
            assertEquals(
                    Collections.emptyList(),
                    SEPARATE_PAREN_GROUPS.separate_paren_groups("")
            );
        }

    @Test
        void test_openai_4() {
            assertEquals(
                    Arrays.asList("()", "()"),
                    SEPARATE_PAREN_GROUPS.separate_paren_groups("a() b()!")
            );
        }

    @Test
        void test_openai_5() {
            assertEquals(
                    Collections.singletonList("()"),
                    SEPARATE_PAREN_GROUPS.separate_paren_groups("()(()")
            );
        }

    @Test
        void test_openai_7() {
            assertThrows(
                    NullPointerException.class,
                    () -> SEPARATE_PAREN_GROUPS.separate_paren_groups(null)
            );
        }

    @Test
        public void test_cohere_3() {
            String input = "";
            String[] expected = {};
            List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
            assertEquals(expected.length, result.size());
            for (int i = 0; i < expected.length; i++) {
                assertEquals(expected[i], result.get(i));
            }
        }

    @Test
        public void test_cohere_6() {
            String input = "(";
            String[] expected = {};
            List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
            assertEquals(expected.length, result.size());
            for (int i = 0; i < expected.length; i++) {
                assertEquals(expected[i], result.get(i));
            }
        }
}

package humaneval;

import humaneval.correct.MATCH_PARENS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MATCH_PARENSTest {
    @Test
        void test_gemini_0() {
            String[] input = {"()(", ")"};
            assertEquals("Yes", MATCH_PARENS.match_parens(input));
        }

    @Test
        void test_gemini_1() {
            String[] input = {")", ")"};
            assertEquals("No", MATCH_PARENS.match_parens(input));
        }

    @Test
        void test_gemini_2() {
            // S1 = "()()" + "" -> already good
            String[] input = {"()()", ""};
            assertEquals("Yes", MATCH_PARENS.match_parens(input));
        }

    @Test
        void test_gemini_3() {
            // S2 = "" + "()()" -> already good
            String[] input = {"", "()()"};
            assertEquals("Yes", MATCH_PARENS.match_parens(input));
        }

    @Test
        void test_gemini_4() {
            // lst[0] = "(", lst[1] = ")" -> S1 = "()" -> Yes
            String[] input = {"(", ")"};
            assertEquals("Yes", MATCH_PARENS.match_parens(input));
        }

    @Test
        void test_gemini_5() {
            // lst[0] = ")", lst[1] = "(" -> S2 = "()" -> Yes
            String[] input = {")", "("};
            assertEquals("Yes", MATCH_PARENS.match_parens(input));
        }

    @Test
        void test_gemini_6() {
            // lst[0] = "(()", lst[1] = ")" -> S1 = "(())", S2 = ")(()"
            // S1 is good "(())"
            String[] input = {"(()", ")"};
            assertEquals("Yes", MATCH_PARENS.match_parens(input));
        }

    @Test
        void test_gemini_7() {
            String[] input = {"", ""};
            assertEquals("Yes", MATCH_PARENS.match_parens(input));
        }

    @Test
        void test_openai_0() {
            assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{"()(", ")"}));
            assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{"()", "()"}));
        }

    @Test
        void test_openai_3() {
            assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{"", ""}));
            assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{"", "()"}));
            assertEquals("No", MATCH_PARENS.match_parens(new String[]{"", "("}));
        }

    @Test
        void test_openai_4() {
            assertTrue(MATCH_PARENS.check(""));
            assertTrue(MATCH_PARENS.check("()"));
            assertTrue(MATCH_PARENS.check("(())()"));
            assertTrue(MATCH_PARENS.check("()()"));
        }

    @Test
        void test_openai_5() {
            assertFalse(MATCH_PARENS.check("())"));
            assertFalse(MATCH_PARENS.check(")("));
            assertFalse(MATCH_PARENS.check("("));
            assertFalse(MATCH_PARENS.check(")"));
        }

    @Test
        void test_cohere_0() {
            String[] input = {"()(", ")"};
            String expected = "Yes";
            String actual = MATCH_PARENS.match_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_cohere_1() {
            String[] input = {")", ")"};
            String expected = "No";
            String actual = MATCH_PARENS.match_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_cohere_2() {
            String[] input = {"", ""};
            String expected = "Yes";
            String actual = MATCH_PARENS.match_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_cohere_3() {
            String[] input = {null, null};
            String expected = "No";
            String actual = MATCH_PARENS.match_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_cohere_4() {
            String[] input = {"((", "))"};
            String expected = "Yes";
            String actual = MATCH_PARENS.match_parens(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_cohere_5() {
            String[] input = {"((", ")"};
            String expected = "No";
            String actual = MATCH_PARENS.match_parens(input);
            assertEquals(expected, actual);
        }
}

package humaneval;

import humaneval.correct.SEPARATE_PAREN_GROUPS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SEPARATE_PAREN_GROUPSTest {

    @Test
    public void testNormalCase() {
        String input = "((a))";
        String[] expected = {"((a))"};
        List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected.length, result.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], result.get(i));
        }
    }

    @Test
    public void testMultipleGroups() {
        String input = "((a))((b))";
        String[] expected = {"((a))", "((b))"};
        List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected.length, result.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], result.get(i));
        }
    }

    @Test
    public void testNestedGroups() {
        String input = "((a)(b))";
        String[] expected = {"((a)(b))"};
        List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected.length, result.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], result.get(i));
        }
    }

    @Test
    public void testEmptyInput() {
        String input = "";
        String[] expected = {};
        List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected.length, result.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], result.get(i));
        }
    }

    @Test
    public void testNullInput() {
        String input = null;
        String[] expected = {};
        List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected.length, result.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], result.get(i));
        }
    }

    @Test
    public void testUnbalancedParentheses() {
        String input = "((a))(";
        String[] expected = {"((a))"};
        List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected.length, result.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], result.get(i));
        }
    }

    @Test
    public void testSingleParenthesis() {
        String input = "(";
        String[] expected = {};
        List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected.length, result.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], result.get(i));
        }
    }

    @Test
    public void testMixedCharacters() {
        String input = "((a)b(c))";
        String[] expected = {"((a)b(c))"};
        List<String> result = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected.length, result.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], result.get(i));
        }
    }
}
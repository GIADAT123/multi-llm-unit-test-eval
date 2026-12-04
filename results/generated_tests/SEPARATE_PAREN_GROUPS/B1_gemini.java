package humaneval;

import humaneval.correct.SEPARATE_PAREN_GROUPS;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class SEPARATE_PAREN_GROUPSTest {

    @Test
    public void testBasicSingleGroup() {
        String input = "(())";
        List<String> expected = List.of("(())");
        List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testMultipleGroups() {
        String input = "(()) ((())())";
        List<String> expected = List.of("(())", "((())())");
        List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testNestedAndSequentialGroups() {
        String input = "(()()) ((())) () ((())()())";
        List<String> expected = List.of("(()())", "((()))", "()", "((())()())");
        List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testWithWhitespaceCharacters() {
        // The algorithm strips or ignores spaces if they are not '(' or ')' 
        // wait, let's look at the source code: 
        // it checks `if (c == '(')` and `else if (c == ')')`. 
        // Whitespace characters are simply ignored and not appended to current_string.
        String input = "( ) (( ))";
        List<String> expected = List.of("()", "(())");
        List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyString() {
        String input = "";
        List<String> expected = Collections.emptyList();
        List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testNoParentheses() {
        String input = "abc 123 !@#";
        List<String> expected = Collections.emptyList();
        List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleParenthesisPair() {
        String input = "()";
        List<String> expected = List.of("()");
        List<String> actual = SEPARATE_PAREN_GROUPS.separate_paren_groups(input);
        assertEquals(expected, actual);
    }
}
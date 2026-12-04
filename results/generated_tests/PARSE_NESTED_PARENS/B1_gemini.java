package humaneval;

import humaneval.correct.PARSE_NESTED_PARENS;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PARSE_NESTED_PARENSTest {

    @Test
    public void testNormalNestedParens() {
        String input = "(()()) ((())) () ((())()())";
        List<Integer> expected = List.of(2, 3, 1, 3);
        List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleGroup() {
        String input = "((()))";
        List<Integer> expected = List.of(3);
        List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testFlatParens() {
        String input = "() () ()";
        List<Integer> expected = List.of(1, 1, 1);
        List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyGroupsAndSpaces() {
        // Depending on split(" "), empty strings or multiple spaces might produce empty elements
        String input = "()  ()";
        List<Integer> expected = List.of(1, 0, 1);
        List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyString() {
        String input = "";
        List<Integer> expected = List.of(0);
        List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testDeeplyNested() {
        String input = "(((((((.)))))))"; // Characters other than '(' and ')' are treated as ')' due to else branch
        // Let's stick to valid parentheses for strict testing
        String validDeep = "((((())))";
        List<Integer> expected = List.of(5);
        List<Integer> actual = PARSE_NESTED_PARENS.parse_nested_parens(validDeep);
        assertEquals(expected, actual);
    }
}
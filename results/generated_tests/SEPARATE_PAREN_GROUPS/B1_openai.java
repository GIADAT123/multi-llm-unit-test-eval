package humaneval;

import humaneval.correct.SEPARATE_PAREN_GROUPS;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SEPARATE_PAREN_GROUPSTest {

    @Test
    void separatesMultipleBalancedGroups() {
        assertEquals(
                Arrays.asList("()", "(())", "()()"),
                SEPARATE_PAREN_GROUPS.separate_paren_groups("()(())()()")
        );
    }

    @Test
    void preservesNestedGroupsAsSingleGroups() {
        assertEquals(
                Arrays.asList("((()))", "(()())"),
                SEPARATE_PAREN_GROUPS.separate_paren_groups("((()))(()())")
        );
    }

    @Test
    void handlesWhitespaceBetweenGroups() {
        assertEquals(
                Arrays.asList("()", "(())"),
                SEPARATE_PAREN_GROUPS.separate_paren_groups("() (())")
        );
    }

    @Test
    void returnsEmptyListForEmptyInput() {
        assertEquals(
                Collections.emptyList(),
                SEPARATE_PAREN_GROUPS.separate_paren_groups("")
        );
    }

    @Test
    void ignoresCharactersThatAreNotParentheses() {
        assertEquals(
                Arrays.asList("()", "()"),
                SEPARATE_PAREN_GROUPS.separate_paren_groups("a() b()!")
        );
    }

    @Test
    void doesNotReturnAnUnclosedGroup() {
        assertEquals(
                Collections.singletonList("()"),
                SEPARATE_PAREN_GROUPS.separate_paren_groups("()(()")
        );
    }

    @Test
    void doesNotReturnAnUnmatchedClosingParenthesis() {
        assertEquals(
                Collections.singletonList("()"),
                SEPARATE_PAREN_GROUPS.separate_paren_groups(")()")
        );
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> SEPARATE_PAREN_GROUPS.separate_paren_groups(null)
        );
    }
}
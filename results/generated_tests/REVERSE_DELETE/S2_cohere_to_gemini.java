package humaneval;

import humaneval.correct.REVERSE_DELETE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class REVERSE_DELETETest {

    @Test
    public void testReverseDelete() {
        // Normal case
        String s = "abcde";
        String c = "ae";
        ArrayList<Object> expected = new ArrayList<>();
        expected.add("bcd");
        expected.add(false);
        ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
        assertEquals(expected, result);

        // Boundary value: empty string
        s = "";
        c = "ae";
        expected = new ArrayList<>();
        expected.add("");
        expected.add(true);
        result = REVERSE_DELETE.reverse_delete(s, c);
        assertEquals(expected, result);

        // Edge case: single character string
        s = "a";
        c = "b";
        expected = new ArrayList<>();
        expected.add("a");
        expected.add(true);
        result = REVERSE_DELETE.reverse_delete(s, c);
        assertEquals(expected, result);

        // Edge case: palindrome string
        s = "abcdedcba";
        c = "ab";
        expected = new ArrayList<>();
        expected.add("cdedc");
        expected.add(true);
        result = REVERSE_DELETE.reverse_delete(s, c);
        assertEquals(expected, result);

        // Edge case: string with all characters in c
        s = "abcde";
        c = "abcde";
        expected = new ArrayList<>();
        expected.add("");
        expected.add(true);
        result = REVERSE_DELETE.reverse_delete(s, c);
        assertEquals(expected, result);

        // Edge case: string with no characters in c
        s = "abcde";
        c = "";
        expected = new ArrayList<>();
        expected.add("abcde");
        expected.add(false);
        result = REVERSE_DELETE.reverse_delete(s, c);
        assertEquals(expected, result);
    }
}
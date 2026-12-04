package humaneval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import humaneval.correct.STRING_SEQUENCE;

public class STRING_SEQUENCETest {

    @Test
    public void testZero() {
        assertEquals("0", STRING_SEQUENCE.string_sequence(0));
    }

    @Test
    public void testPositiveSmall() {
        assertEquals("0 1 2 3", STRING_SEQUENCE.string_sequence(3));
    }

    @Test
    public void testPositiveMedium() {
        assertEquals("0 1 2 3 4 5 6 7 8 9 10", STRING_SEQUENCE.string_sequence(10));
    }

    @Test
    public void testNegativeNumber() {
        // Based on the implementation: for (int i = 0; i <= n; i += 1)
        // If n < 0, the loop condition i <= n (where i starts at 0) is immediately false.
        // It returns result.trim(), which is "".
        assertEquals("", STRING_SEQUENCE.string_sequence(-1));
        assertEquals("", STRING_SEQUENCE.string_sequence(-5));
    }
}
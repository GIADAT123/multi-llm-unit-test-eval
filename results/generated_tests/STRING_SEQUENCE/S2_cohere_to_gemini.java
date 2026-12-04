package humaneval;

import humaneval.correct.STRING_SEQUENCE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class STRING_SEQUENCETest {

    @Test
    void testStringSequence() {
        assertEquals("0", STRING_SEQUENCE.string_sequence(0));
        assertEquals("0 1", STRING_SEQUENCE.string_sequence(1));
        assertEquals("0 1 2", STRING_SEQUENCE.string_sequence(2));
        assertEquals("0 1 2 3 4", STRING_SEQUENCE.string_sequence(4));
        assertEquals("0 1 2 3 4 5 6 7 8 9 10", STRING_SEQUENCE.string_sequence(10));
        assertEquals("", STRING_SEQUENCE.string_sequence(-1));
        assertEquals("", STRING_SEQUENCE.string_sequence(-5));
    }
}
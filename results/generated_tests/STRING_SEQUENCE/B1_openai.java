package humaneval;

import humaneval.correct.STRING_SEQUENCE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class STRING_SEQUENCETest {

    @Test
    void returnsSequenceFromZeroThroughN() {
        assertEquals("0", STRING_SEQUENCE.string_sequence(0));
        assertEquals("0 1", STRING_SEQUENCE.string_sequence(1));
        assertEquals("0 1 2 3 4 5", STRING_SEQUENCE.string_sequence(5));
    }

    @Test
    void handlesLargerValues() {
        assertEquals("0 1 2 3 4 5 6 7 8 9 10",
                STRING_SEQUENCE.string_sequence(10));
    }

    @Test
    void negativeInputProducesEmptyString() {
        assertEquals("", STRING_SEQUENCE.string_sequence(-1));
        assertEquals("", STRING_SEQUENCE.string_sequence(-5));
    }
}
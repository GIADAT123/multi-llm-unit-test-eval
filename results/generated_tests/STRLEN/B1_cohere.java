package humaneval;

import humaneval.correct.STRLEN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STRLENTest {

    @Test
    public void testNormalCase() {
        assertEquals(5, STRLEN.strlen("hello"));
    }

    @Test
    public void testEmptyString() {
        assertEquals(0, STRLEN.strlen(""));
    }

    @Test
    public void testNullInput() {
        assertThrows(NullPointerException.class, () -> STRLEN.strlen(null));
    }

    @Test
    public void testBoundaryValue() {
        assertEquals(1, STRLEN.strlen("a"));
    }

    @Test
    public void testEdgeCase() {
        assertEquals(1000, STRLEN.strlen("a".repeat(1000)));
    }

    @Test
    public void testNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> STRLEN.strlen("a".repeat(-1)));
    }
}
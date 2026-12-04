package humaneval;

import humaneval.correct.STRLEN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STRLENTest {

    @Test
    public void testEmptyString() {
        assertEquals(0, STRLEN.strlen(""));
    }

    @Test
    public void testNormalString() {
        assertEquals(5, STRLEN.strlen("hello"));
    }

    @Test
    public void testStringWithSpaces() {
        assertEquals(11, STRLEN.strlen("hello world"));
    }

    @Test
    public void testSpecialCharacters() {
        assertEquals(4, STRLEN.strlen("a@#$"));
    }

    @Test
    public void testNullString() {
        assertThrows(NullPointerException.class, () -> {
            STRLEN.strlen(null);
        });
    }
}
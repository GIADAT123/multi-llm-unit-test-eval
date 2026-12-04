package humaneval;

import humaneval.correct.ENCODE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ENCODETest {

    @Test
    public void testEncode() {
        // Examples from the prompt
        assertEquals("TGST", ENCODE.encode("test"));
        assertEquals("tHKS KS C MGSSCGG", ENCODE.encode("This is a message"));

        // Single character and vowel tests (note the case swap + vowel shift logic)
        // 'a' becomes lowercase 'a' (case swapped), then 'a' is a vowel, 'a' + 2 = 'c' -> wait, 'a' is lowercase, 
        // wait, let's look at source code logic for 'a':
        // Character.isLowerCase('a') -> makes it 'A'. Then checks if 'A' is a vowel ('A' == 'A'), 
        // then c = (char)('A' + 2) which is 'C'.
        assertEquals("C", ENCODE.encode("a"));

        // 'y' is lowercase, turns to 'Y', not a vowel.
        assertEquals("Y", ENCODE.encode("y"));

        // Multiple characters
        assertEquals("ZZ", ENCODE.encode("yy"));
        assertEquals("ZZZZ", ENCODE.encode("yyyy"));

        // Empty string
        assertEquals("", ENCODE.encode(""));
        
        // Null check (assuming it handles or throws NullPointerException; 
        // looking at the source code, message.toCharArray() would throw NPE if message is null. 
        // Let's verify if the test expected it or if we should test valid inputs only. 
        // Wait, the failure was: expected: <Z> but was: <Y> for `ENCODE.encode("y")` because 'y' swapped case is 'Y'.)
        // Let's remove the null test if it causes an NPE, or assert that it throws NullPointerException if expected.
        // The implementation does `message.toCharArray()`, so `ENCODE.encode(null)` throws `NullPointerException`.
        assertThrows(NullPointerException.class, () -> ENCODE.encode(null));
    }
}
package humaneval;

import humaneval.correct.CORRECT_BRACKETING;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CORRECT_BRACKETINGTest {

    @Test
    public void testCorrectBracketing() {
        // Valid bracketing cases
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<>"));
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<<><>>"));
        assertTrue(CORRECT_BRACKETING.correct_bracketing(""));

        // Invalid bracketing cases
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing(">"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing("><<>"));
        
        // Unbalanced or incomplete bracket cases (depth never goes negative, but ends with depth > 0)
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<><><")); 
        
        // Extra closing bracket / negative depth cases
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<<>>><")); 
        assertFalse(CORRECT_BRACKETING.correct_bracketing(">>"));
        
        // Additional edge cases
        assertFalse(CORRECT_BRACKETING.correct_bracketing(null));
    }
}
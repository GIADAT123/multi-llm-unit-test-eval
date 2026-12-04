package humaneval;

import humaneval.correct.IS_HAPPY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_HAPPYTest {

    @Test
    public void testLengthLessThanThree() {
        // Length 0 (edge case / null-like handling or empty string)
        assertFalse(IS_HAPPY.is_happy(""));
        
        // Length 1 (from example: is_happy(a) => False)
        assertFalse(IS_HAPPY.is_happy("a"));
        
        // Length 2 (from example: is_happy(aa) => False)
        assertFalse(IS_HAPPY.is_happy("aa"));
        assertFalse(IS_HAPPY.is_happy("ab"));
    }

    @Test
    public void testMinimumLengthHappyString() {
        // Length 3 with all distinct characters (from example: is_happy(adb) => True)
        assertTrue(IS_HAPPY.is_happy("adb"));
        assertTrue(IS_HAPPY.is_happy("abc"));
    }

    @Test
    public void testMinimumLengthUnhappyString() {
        // Length 3 with duplicates
        assertFalse(IS_HAPPY.is_happy("aab"));
        assertFalse(IS_HAPPY.is_happy("aba"));
        assertFalse(IS_HAPPY.is_happy("baa"));
        assertFalse(IS_HAPPY.is_happy("aaa"));
    }

    @Test
    public void testLongerHappyStrings() {
        // Length 4 with all 3-consecutive distinct (from example: is_happy(abcd) => True)
        assertTrue(IS_HAPPY.is_happy("abcd"));
        assertTrue(IS_HAPPY.is_happy("abcdef"));
    }

    @Test
    public void testLongerUnhappyStrings() {
        // From example: is_happy(aabb) => False
        assertFalse(IS_HAPPY.is_happy("aabb"));
        
        // From example: is_happy(xyy) => False
        assertFalse(IS_HAPPY.is_happy("xyy"));
        
        // Duplicate at the end
        assertFalse(IS_HAPPY.is_happy("abcdeff"));
        
        // Duplicate in the middle
        assertFalse(IS_HAPPY.is_happy("abccde"));
    }

    @Test
    public void testNullInput() {
        // Depending on implementation, null might throw NullPointerException or return false.
        // Let's protect or test the actual behavior. If the code throws NPE for null, we can catch it or skip.
        // Looking at the code: s.length() will throw NullPointerException if s is null. 
        // Therefore, we don't pass null unless handled, or we test that it throws NPE.
        assertThrows(NullPointerException.class, () -> {
            IS_HAPPY.is_happy(null);
        });
    }
}
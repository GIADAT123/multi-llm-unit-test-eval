package humaneval;

import humaneval.correct.IS_HAPPY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_HAPPYTest {

    @Test
    public void testHappyString() {
        assertTrue(IS_HAPPY.is_happy("abcd"));
    }

    @Test
    public void testHappyStringMinimumLength() {
        assertTrue(IS_HAPPY.is_happy("adb"));
    }

    @Test
    public void testUnhappyStringWithDuplicates() {
        assertFalse(IS_HAPPY.is_happy("aabb"));
    }

    @Test
    public void testUnhappyStringWithConsecutiveDuplicates() {
        assertFalse(IS_HAPPY.is_happy("xyy"));
    }

    @Test
    public void testUnhappyStringWithFirstTwoDuplicates() {
        assertFalse(IS_HAPPY.is_happy("aab"));
    }

    @Test
    public void testUnhappyStringWithFirstAndLastDuplicates() {
        assertFalse(IS_HAPPY.is_happy("aba"));
    }

    @Test
    public void testShortString() {
        assertFalse(IS_HAPPY.is_happy("ab"));
    }

    @Test
    public void testEmptyString() {
        assertFalse(IS_HAPPY.is_happy(""));
    }

    @Test
    public void testNullString() {
        assertThrows(NullPointerException.class, () -> {
            IS_HAPPY.is_happy(null);
        });
    }

    @Test
    public void testSingleCharacterString() {
        assertFalse(IS_HAPPY.is_happy("a"));
    }

    @Test
    public void testTwoCharacterString() {
        assertFalse(IS_HAPPY.is_happy("aa"));
    }
}
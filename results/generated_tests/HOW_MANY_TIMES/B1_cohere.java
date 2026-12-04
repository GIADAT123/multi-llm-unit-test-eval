package humaneval;

import humaneval.correct.HOW_MANY_TIMES;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HOW_MANY_TIMESTest {

    @Test
    public void testHowManyTimes() {
        assertEquals(0, HOW_MANY_TIMES.how_many_times("", ""));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("abc", ""));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("", "abc"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("abc", "a"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("abc", "b"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("abc", "c"));
        assertEquals(2, HOW_MANY_TIMES.how_many_times("abcabc", "abc"));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("abcabc", "abcc"));
        assertEquals(0, HOW_MANY_TIMES.how_many_times(null, "abc"));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("abc", null));
        assertEquals(0, HOW_MANY_TIMES.how_many_times(null, null));
    }
}
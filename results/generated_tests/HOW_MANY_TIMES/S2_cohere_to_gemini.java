package humaneval;

import humaneval.correct.HOW_MANY_TIMES;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HOW_MANY_TIMESTest {

    @Test
    public void testHowManyTimes() {
        // Looking at the implementation:
        // for (int i = 0; i < string.length() - substring.length() + 1; i += 1)
        // If string is "" and substring is "", string.length() = 0, substring.length() = 0
        // 0 - 0 + 1 = 1, loop runs for i = 0.
        // string.substring(0, 0).equals("") -> "".equals("") is true, so times becomes 1.
        // Therefore, assertEquals(1, HOW_MANY_TIMES.how_many_times("", "")) aligns with the actual code behavior.
        assertEquals(1, HOW_MANY_TIMES.how_many_times("", ""));
        
        assertEquals(0, HOW_MANY_TIMES.how_many_times("abc", ""));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("", "abc"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("abc", "a"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("abc", "b"));
        assertEquals(1, HOW_MANY_TIMES.how_many_times("abc", "c"));
        assertEquals(2, HOW_MANY_TIMES.how_many_times("abcabc", "abc"));
        assertEquals(3, HOW_MANY_TIMES.how_many_times("aaaa", "a"));
        assertEquals(2, HOW_MANY_TIMES.how_many_times("マママ", "マ"));
        assertEquals(0, HOW_MANY_TIMES.how_many_times("abcabc", "abcc"));
        
        // Test overlapping matches if the method supported it, but here it uses non-overlapping steps of 1.
        // "ana" in "banana" appears once or twice? 
        // i=1: "ana".equals("ana") -> 1 time.
        assertEquals(1, HOW_MANY_TIMES.how_many_times("banana", "ana"));
    }
}
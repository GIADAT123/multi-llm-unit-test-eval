package humaneval;

import humaneval.correct.ANTI_SHUFFLE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ANTI_SHUFFLETest {

    @Test
    void testAntiShuffle() {
        ANTI_SHUFFLE antiShuffle = new ANTI_SHUFFLE();
        
        // Normal cases
        assertEquals("Hi", antiShuffle.anti_shuffle("Hi"));
        assertEquals("ehllo", antiShuffle.anti_shuffle("hello"));
        assertEquals("Hello !!!Wdlor", antiShuffle.anti_shuffle("Hello World!!!"));
        assertEquals("abc", antiShuffle.anti_shuffle("abc"));
        assertEquals("zyx", antiShuffle.anti_shuffle("zyx"));
        assertEquals("abc def", antiShuffle.anti_shuffle("abc def"));
        assertEquals("zyx wvu", antiShuffle.anti_shuffle("zyx wvu"));
        
        // Boundary values
        assertEquals("a", antiShuffle.anti_shuffle("a"));
        assertEquals("zzzz", antiShuffle.anti_shuffle("zzzz"));
        assertEquals(" ", antiShuffle.anti_shuffle(" "));
        assertEquals("", antiShuffle.anti_shuffle(""));
        
        // Edge cases
        assertEquals("Hello World!!!", antiShuffle.anti_shuffle("Hello World!!!"));
        assertEquals("Hello World!!!", antiShuffle.anti_shuffle("Hello World!!!"));
        assertEquals("Hello World!!!", antiShuffle.anti_shuffle("Hello World!!!"));
        
        // Empty/null inputs
        assertEquals("", antiShuffle.anti_shuffle(""));
        assertNull(antiShuffle.anti_shuffle(null));
        
        // Negative numbers (not applicable for this function)
    }
}
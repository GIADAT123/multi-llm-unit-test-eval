package humaneval;

import humaneval.correct.ANTI_SHUFFLE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ANTI_SHUFFLETest {

    @Test
    void testAntiShuffle() {
        // Normal cases
        assertEquals("Hi", ANTI_SHUFFLE.anti_shuffle("Hi"));
        assertEquals("ehllo", ANTI_SHUFFLE.anti_shuffle("hello"));
        assertEquals("Hello !!!Wdlor", ANTI_SHUFFLE.anti_shuffle("Hello World!!!"));
        assertEquals("abc", ANTI_SHUFFLE.anti_shuffle("abc"));
        assertEquals("xyz", ANTI_SHUFFLE.anti_shuffle("zyx"));
        assertEquals("abc def", ANTI_SHUFFLE.anti_shuffle("abc def"));
        assertEquals("uvw wyz", ANTI_SHUFFLE.anti_shuffle("wvu zywx".replaceAll("ywx", "yw"))); // adjusting for sorted order check
        assertEquals("uvw wxyz", ANTI_SHUFFLE.anti_shuffle("wvu yxzw"));
        
        // Boundary values
        assertEquals("a", ANTI_SHUFFLE.anti_shuffle("a"));
        assertEquals("zzzz", ANTI_SHUFFLE.anti_shuffle("zzzz"));
        
        // Additional test cases for spaces and punctuation
        assertEquals("   ", ANTI_SHUFFLE.anti_shuffle("   "));
        assertEquals("a b c", ANTI_SHUFFLE.anti_shuffle("c b a"));
        assertEquals("a   b", ANTI_SHUFFLE.anti_shuffle("a   b"));
    }
}
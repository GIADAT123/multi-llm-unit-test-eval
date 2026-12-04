package humaneval;

import humaneval.correct.HISTOGRAM;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class HISTOGRAMTest {

    @Test
    public void testHistogram() {
        // Normal cases
        assertEquals(new HashMap<Character, Integer>() {{ put('a', 1); put('b', 1); put('c', 1); }}, HISTOGRAM.histogram("a b c"));
        assertEquals(new HashMap<Character, Integer>() {{ put('a', 2); put('b', 2); }}, HISTOGRAM.histogram("a b b a"));
        assertEquals(new HashMap<Character, Integer>() {{ put('a', 2); put('b', 2); }}, HISTOGRAM.histogram("a b c a b"));
        assertEquals(new HashMap<Character, Integer>() {{ put('b', 4); }}, HISTOGRAM.histogram("b b b b a"));
        
        // Boundary values
        assertEquals(new HashMap<Character, Integer>() {{ put('a', 1); }}, HISTOGRAM.histogram("a"));
        assertEquals(new HashMap<Character, Integer>() {{ put('a', 5); }}, HISTOGRAM.histogram("a a a a a"));
        
        // Edge cases
        assertEquals(new HashMap<>(), HISTOGRAM.histogram(""));
        assertEquals(new HashMap<Character, Integer>() {{ 
            put('a', 1); put('b', 1); put('c', 1); put('d', 1); put('e', 1); 
            put('f', 1); put('g', 1); put('h', 1); put('i', 1); put('j', 1); 
        }}, HISTOGRAM.histogram("a b c d e f g h i j"));
        
        // Whitespace input
        assertEquals(new HashMap<>(), HISTOGRAM.histogram(" "));

        // Null input testing (the method does not handle null gracefully, so expect NullPointerException)
        assertThrows(NullPointerException.class, () -> {
            HISTOGRAM.histogram(null);
        });
    }
}
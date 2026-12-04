package humaneval;

import humaneval.correct.HISTOGRAM;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HISTOGRAMTest {

    @Test
    public void testHistogram() {
        HISTOGRAM histogram = new HISTOGRAM();
        
        // Normal cases
        assertEquals(histogram.histogram("a b c"), new HashMap<Character, Integer>() {{ put('a', 1); put('b', 1); put('c', 1); }});
        assertEquals(histogram.histogram("a b b a"), new HashMap<Character, Integer>() {{ put('a', 2); put('b', 2); }});
        assertEquals(histogram.histogram("a b c a b"), new HashMap<Character, Integer>() {{ put('a', 2); put('b', 2); }});
        assertEquals(histogram.histogram("b b b b a"), new HashMap<Character, Integer>() {{ put('b', 4); }});
        
        // Boundary values
        assertEquals(histogram.histogram("a"), new HashMap<Character, Integer>() {{ put('a', 1); }});
        assertEquals(histogram.histogram("a a a a a"), new HashMap<Character, Integer>() {{ put('a', 5); }});
        
        // Edge cases
        assertEquals(histogram.histogram(""), new HashMap<>());
        assertEquals(histogram.histogram("a b c d e f g h i j"), new HashMap<Character, Integer>() {{ put('a', 1); put('b', 1); put('c', 1); put('d', 1); put('e', 1); put('f', 1); put('g', 1); put('h', 1); put('i', 1); put('j', 1); }});
        
        // Empty/null inputs
        assertEquals(histogram.histogram(null), new HashMap<>());
        assertEquals(histogram.histogram(" "), new HashMap<>());
        
        // Negative numbers (not applicable as per the specification)
    }
}
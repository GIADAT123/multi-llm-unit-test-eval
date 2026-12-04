package humaneval;

import humaneval.correct.HISTOGRAM;
import org.junit.jupiter.api.Test;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class HISTOGRAMTest {

    @Test
    public void testEmptyString() {
        HashMap<Character, Integer> expected = new HashMap<>();
        HashMap<Character, Integer> actual = HISTOGRAM.histogram("");
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleLetterUnique() {
        HashMap<Character, Integer> expected = new HashMap<>();
        expected.put('a', 1);
        HashMap<Character, Integer> actual = HISTOGRAM.histogram("a");
        assertEquals(expected, actual);
    }

    @Test
    public void testExample1() {
        HashMap<Character, Integer> expected = new HashMap<>();
        expected.put('a', 1);
        expected.put('b', 1);
        expected.put('c', 1);
        HashMap<Character, Integer> actual = HISTOGRAM.histogram("a b c");
        assertEquals(expected, actual);
    }

    @Test
    public void testExample2() {
        HashMap<Character, Integer> expected = new HashMap<>();
        expected.put('a', 2);
        expected.put('b', 2);
        HashMap<Character, Integer> actual = HISTOGRAM.histogram("a b b a");
        assertEquals(expected, actual);
    }

    @Test
    public void testExample3() {
        HashMap<Character, Integer> expected = new HashMap<>();
        expected.put('a', 2);
        expected.put('b', 2);
        HashMap<Character, Integer> actual = HISTOGRAM.histogram("a b c a b");
        assertEquals(expected, actual);
    }

    @Test
    public void testExample4() {
        HashMap<Character, Integer> expected = new HashMap<>();
        expected.put('b', 4);
        HashMap<Character, Integer> actual = HISTOGRAM.histogram("b b b b a");
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleDominantLetter() {
        HashMap<Character, Integer> expected = new HashMap<>();
        expected.put('c', 3);
        HashMap<Character, Integer> actual = HISTOGRAM.histogram("c a c b c");
        assertEquals(expected, actual);
    }

    @Test
    public void testMultipleTiesForMaximum() {
        HashMap<Character, Integer> expected = new HashMap<>();
        expected.put('a', 2);
        expected.put('c', 2);
        // 'b' occurs only 1 time, so it should be excluded
        HashMap<Character, Integer> actual = HISTOGRAM.histogram("a b c a c");
        assertEquals(expected, actual);
    }
}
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
    public void testStringWithOnlySpaces() {
        // This targets `if(most_count == 0) res.clear();` when there are elements like " "
        // but since split(" ") on " " or empty strings behaves carefully, let's verify how " " is handled.
        // Actually, " ".split(" ") in Java can return an empty array or array with empty strings depending on limits,
        // but let's test a string that results in letters with 0 occurrences or whitespace-only inputs if applicable,
        // or ensure `most_count == 0` is covered by passing a string containing spaces or characters that don't increase count.
        // Wait, if input is "   ", split(" ") might return empty array. What about characters that aren't letters?
        // The implementation splits by space and takes charAt(0).
        // To trigger `most_count == 0` with `res` non-empty (or just executing that branch), 
        // if input results in `most_count == 0`, `res.clear()` is called. 
        // Let's test an input where no valid counts are accumulated or `most_count` remains 0.
        // If s is "", it returns early `if(s.isEmpty()) return res;`.
        // What if s has spaces or something that doesn't increment count? 
        // Wait, if s = " ", split(" ") returns empty array in Java (`"".split(" ")` returns `[""]` in some contexts, but `String.split` on `" "` returns empty array unless limit is negative).
        // Let's check how to cover `most_count == 0` explicitly. If `most_count == 0`, `res.clear()` is called. 
        // Since `res` is already empty when `most_count == 0`, calling `res.clear()` is a no-op unless something put items in it. 
        // But wait, `res` gets items put into it if `count_letter[i] == most_count` (which is 0). 
        // For all i from 0 to 26, `count_letter[i]` is 0. 
        // `0 == 0` is true for all i! So `res` gets filled with all letters 'a' through 'z' with count 0!
        // Then after the loop, `most_count == 0` is true, so `res.clear()` clears all of them and returns an empty map!
        // That's why `most_count == 0` handles the case where `count_letter` has all zeros (e.g., if loop didn't run or inputs didn't match).
        // But if `list_letters` is empty or all counts are 0, how can `most_count` be 0? 
        // If `list_letters` is empty, `s.isEmpty()` returns early. But what if `s` is not empty, but contains something? 
        // Wait, if `s` has characters, `most_count` will be at least 1. 
        // Can `most_count` be 0 with a non-empty `s`? Only if `s` results in 0 length `list_letters`, which happens for `" "` depending on `split`.
        // Let's test `HISTOGRAM.histogram(" ")` or similar whitespace inputs to ensure full branch coverage of `most_count == 0`.
        HashMap<Character, Integer> expected = new HashMap<>();
        // Depending on split behavior, let's just assert it returns an empty map for whitespace-only or ensure the branch is fully exercised.
        HashMap<Character, Integer> actual = HISTOGRAM.histogram(" ");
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
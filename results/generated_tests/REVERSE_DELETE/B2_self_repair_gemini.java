package humaneval;

import humaneval.correct.REVERSE_DELETE;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class REVERSE_DELETETest {

    @Test
    public void testExample1() {
        String s = "abcde";
        String c = "ae";
        ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
        
        assertEquals(2, result.size());
        assertEquals("bcd", result.get(0));
        assertEquals(false, result.get(1));
    }

    @Test
    public void testExample2() {
        String s = "abcdef";
        String c = "b";
        ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
        
        assertEquals(2, result.size());
        assertEquals("acdef", result.get(0));
        assertEquals(false, result.get(1));
    }

    @Test
    public void testExample3() {
        String s = "abcdedcba";
        String c = "ab";
        ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
        
        assertEquals(2, result.size());
        assertEquals("cdedc", result.get(0));
        assertEquals(true, result.get(1));
    }

    @Test
    public void testNoCharactersDeletedAndPalindrome() {
        String s = "racecar";
        String c = "xyz";
        ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
        
        assertEquals("racecar", result.get(0));
        assertEquals(true, result.get(1));
    }

    @Test
    public void testAllCharactersDeleted() {
        String s = "aaaaa";
        String c = "a";
        ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
        
        assertEquals("", result.get(0));
        // An empty string reads the same backward as forward, so it's a palindrome
        assertEquals(true, result.get(1));
    }

    @Test
    public void testEmptySourceString() {
        String s = "";
        String c = "abc";
        ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
        
        assertEquals("", result.get(0));
        assertEquals(true, result.get(1));
    }

    @Test
    public void testEmptyDeletionString() {
        String s = "aba";
        String c = "";
        ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
        
        assertEquals("aba", result.get(0));
        assertEquals(true, result.get(1));
    }
}
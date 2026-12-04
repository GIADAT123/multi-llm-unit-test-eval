package humaneval;

import humaneval.correct.CYCPATTERN_CHECK;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CYCPATTERN_CHECKTest {

    @Test
    public void testExample1() {
        // cycpattern_check("abcd","abd") => False
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("abcd", "abd"));
    }

    @Test
    public void testExample2() {
        // cycpattern_check("hello","ell") => True
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("hello", "ell"));
    }

    @Test
    public void testExample3() {
        // cycpattern_check("whassup","psus") => False
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("whassup", "psus"));
    }

    @Test
    public void testExample4() {
        // cycpattern_check("abab","baa") => True
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("abab", "baa"));
    }

    @Test
    public void testExample5() {
        // cycpattern_check("efef","eeff") => False
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("efef", "eeff"));
    }

    @Test
    public void testExample6() {
        // cycpattern_check("himenss","simen") => True
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("himenss", "simen"));
    }

    @Test
    public void testExactMatch() {
        // Word matches first string entirely
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("test", "test"));
    }

    @Test
    public void testRotationMatch() {
        // Rotation of 'b' (e.g., "abcd" rotated is "bcda", "cdab", etc.) found in 'a'
        // "bcda" rotations: bcda, cdab, dabc, abcd
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("abcdef", "cdefab"));
    }

    @Test
    public void testSecondWordLongerThanFirst() {
        // Second word is longer than the first word
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("abc", "abcd"));
    }

    @Test
    public void testSingleCharacterMatch() {
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("a", "a"));
    }

    @Test
    public void testSingleCharacterNoMatch() {
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("a", "b"));
    }
}
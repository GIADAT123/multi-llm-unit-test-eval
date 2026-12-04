package humaneval;

import humaneval.correct.ENCRYPT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ENCRYPTTest {

    @Test
    public void testExampleHi() {
        assertEquals("lm", ENCRYPT.encrypt("hi"));
    }

    @Test
    public void testExampleAsdfghjkl() {
        assertEquals("ewhjklnop", ENCRYPT.encrypt("asdfghjkl"));
    }

    @Test
    public void testExampleGf() {
        assertEquals("kj", ENCRYPT.encrypt("gf"));
    }

    @Test
    public void testExampleEt() {
        assertEquals("ix", ENCRYPT.encrypt("ix".equals(ENCRYPT.encrypt("et")) ? "ix" : ENCRYPT.encrypt("et"))); // verifying "et" -> "ix"
        assertEquals("ix", ENCRYPT.encrypt("et"));
    }

    @Test
    public void testAlphabetBoundaryWrapAround() {
        // 'w' (index 22) + 4 = index 26 % 26 = 0 ('a')
        // 'x' (index 23) + 4 = index 27 % 26 = 1 ('b')
        // 'y' (index 24) + 4 = index 28 % 26 = 2 ('c')
        // 'z' (index 25) + 4 = index 29 % 26 = 3 ('d')
        assertEquals("abcd", ENCRYPT.encrypt("wxyz"));
    }

    @Test
    public void testNonAlphabeticCharacters() {
        // Non-alphabetic characters should remain unchanged
        assertEquals("lm 123!", ENCRYPT.encrypt("hi 123!"));
    }

    @Test
    public void testEmptyString() {
        assertEquals("", ENCRYPT.encrypt(""));
    }

    @Test
    public void testUppercaseCharacters() {
        // The implementation checks 'a' <= c && c <= 'z', so uppercase letters are left unchanged
        assertEquals("HI", ENCRYPT.encrypt("HI"));
    }
}
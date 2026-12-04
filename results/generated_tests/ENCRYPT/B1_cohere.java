package humaneval;

import humaneval.correct.ENCRYPT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ENCRYPTTest {

    @Test
    public void testEncryptNormalCases() {
        assertEquals("lm", ENCRYPT.encrypt("hi"));
        assertEquals("ewhjklnop", ENCRYPT.encrypt("asdfghjkl"));
        assertEquals("kj", ENCRYPT.encrypt("gf"));
        assertEquals("ix", ENCRYPT.encrypt("et"));
    }

    @Test
    public void testEncryptBoundaryValues() {
        assertEquals("aa", ENCRYPT.encrypt("aa"));
        assertEquals("zz", ENCRYPT.encrypt("zz"));
        assertEquals("ab", ENCRYPT.encrypt("ab"));
        assertEquals("ba", ENCRYPT.encrypt("ba"));
    }

    @Test
    public void testEncryptEdgeCases() {
        assertEquals("aa", ENCRYPT.encrypt("a"));
        assertEquals("bb", ENCRYPT.encrypt("b"));
        assertEquals("zz", ENCRYPT.encrypt("z"));
        assertEquals("aa", ENCRYPT.encrypt(""));
    }

    @Test
    public void testEncryptNullInput() {
        assertNull(ENCRYPT.encrypt(null));
    }

    @Test
    public void testEncryptNonAlphabetInput() {
        assertEquals("123", ENCRYPT.encrypt("123"));
        assertEquals("!@#", ENCRYPT.encrypt("!@#"));
        assertEquals(" ", ENCRYPT.encrypt(" "));
    }
}
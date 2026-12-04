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
        // 'a' shifted by 4 (2 * 2) is 'e', 'z' shifted by 4 wraps around to 'd'
        assertEquals("ee", ENCRYPT.encrypt("aa"));
        assertEquals("dd", ENCRYPT.encrypt("zz"));
        assertEquals("ef", ENCRYPT.encrypt("ab"));
        assertEquals("fe", ENCRYPT.encrypt("ba"));
    }

    @Test
    public void testEncryptEdgeCases() {
        assertEquals("e", ENCRYPT.encrypt("a"));
        assertEquals("f", ENCRYPT.encrypt("b"));
        assertEquals("d", ENCRYPT.encrypt("z"));
        assertEquals("", ENCRYPT.encrypt(""));
    }

    @Test
    public void testEncryptNullInput() {
        assertThrows(NullPointerException.class, () -> {
            ENCRYPT.encrypt(null);
        });
    }

    @Test
    public void testEncryptNonAlphabetInput() {
        assertEquals("123", ENCRYPT.encrypt("123"));
        assertEquals("!@#", ENCRYPT.encrypt("!@#"));
        assertEquals(" ", ENCRYPT.encrypt(" "));
    }
}
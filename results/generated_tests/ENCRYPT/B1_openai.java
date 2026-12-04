package humaneval;

import humaneval.correct.ENCRYPT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ENCRYPTTest {

    @Test
    void encryptsProvidedExamples() {
        assertEquals("lm", ENCRYPT.encrypt("hi"));
        assertEquals("ewhjklnop", ENCRYPT.encrypt("asdfghjkl"));
        assertEquals("kj", ENCRYPT.encrypt("gf"));
        assertEquals("ix", ENCRYPT.encrypt("et"));
    }

    @Test
    void shiftsLowercaseLettersByFourWithWraparound() {
        assertEquals("efghijklmnopqrstuvwxyzabcd", ENCRYPT.encrypt("abcdefghijklmnopqrstuvwxyz"));
        assertEquals("abcd", ENCRYPT.encrypt("wxyz"));
        assertEquals("a", ENCRYPT.encrypt("w"));
        assertEquals("z", ENCRYPT.encrypt("v"));
    }

    @Test
    void leavesNonLowercaseCharactersUnchanged() {
        assertEquals("ABCD", ENCRYPT.encrypt("ABCD"));
        assertEquals("123 !?", ENCRYPT.encrypt("123 !?"));
        assertEquals("Aef-Z", ENCRYPT.encrypt("Aab-V"));
    }

    @Test
    void preservesMixedInputAndCharacterOrder() {
        assertEquals("Lm, 123!", ENCRYPT.encrypt("Hi, 123!"));
        assertEquals("eWf", ENCRYPT.encrypt("aSb"));
    }

    @Test
    void emptyStringReturnsEmptyString() {
        assertEquals("", ENCRYPT.encrypt(""));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> ENCRYPT.encrypt(null));
    }
}
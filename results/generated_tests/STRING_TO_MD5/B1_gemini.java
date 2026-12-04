package humaneval;

import humaneval.correct.STRING_TO_MD5;
import org.junit.jupiter.api.Test;
import java.security.NoSuchAlgorithmException;

import static org.junit.jupiter.api.Assertions.*;

public class STRING_TO_MD5Test {

    @Test
    public void testEmptyString() throws NoSuchAlgorithmException {
        // Spec: If 'text' is an empty string, return None (which translates to null in Java).
        String result = STRING_TO_MD5.string_to_md5("");
        assertNull(result, "MD5 of an empty string should be null");
    }

    @Test
    public void testNormalCaseHelloWorLD() throws NoSuchAlgorithmException {
        // Spec example: string_to_md5('Hello world') == '3e25960a79dbc69b674cd4ec67a72c62'
        String result = STRING_TO_MD5.string_to_md5("Hello world");
        assertEquals("3e25960a79dbc69b674cd4ec67a72c62", result);
    }

    @Test
    public void testAnotherNormalString() throws NoSuchAlgorithmException {
        // Known MD5 for "test" is "098f6bcd4621d373cade4e832627b4f6"
        String result = STRING_TO_MD5.string_to_md5("test");
        assertEquals("098f6bcd4621d373cade4e832627b4f6", result);
    }

    @Test
    public void testSingleCharacter() throws NoSuchAlgorithmException {
        // Known MD5 for "a" is "0cc175b9c0f1b6a831c399e269772661"
        String result = STRING_TO_MD5.string_to_md5("a");
        assertEquals("0cc175b9c0f1b6a831c399e269772661", result);
    }
}
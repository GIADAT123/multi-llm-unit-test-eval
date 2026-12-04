package humaneval;

import humaneval.correct.STRING_TO_MD5;
import org.junit.jupiter.api.Test;

import java.security.NoSuchAlgorithmException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class STRING_TO_MD5Test {

    @Test
    public void testStringWithMd5() throws NoSuchAlgorithmException {
        String text = "Hello world";
        String expected = "3e25960a79dbc69b674cd4ec67a72c62";
        String actual = STRING_TO_MD5.string_to_md5(text);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyString() throws NoSuchAlgorithmException {
        String text = "";
        String actual = STRING_TO_MD5.string_to_md5(text);
        assertNull(actual);
    }

    @Test
    public void testNullInput() {
        // According to the target source code, passing null causes a NullPointerException
        // because text.equals("") is called without checking for null.
        assertThrows(NullPointerException.class, () -> {
            STRING_TO_MD5.string_to_md5(null);
        });
    }

    @Test
    public void testBoundaryValues() throws NoSuchAlgorithmException {
        String text = "abcdefghijklmnopqrstuvwxyz";
        String expected = "c3fcd3d76192e4007dfb496cca67e13b";
        String actual = STRING_TO_MD5.string_to_md5(text);
        assertEquals(expected, actual);
    }

    @Test
    public void testEdgeCases() throws NoSuchAlgorithmException {
        String text = "1234567890";
        String expected = "e807f1fcf82d132f9bb018ca6738a19f";
        String actual = STRING_TO_MD5.string_to_md5(text);
        assertEquals(expected, actual);
    }
}
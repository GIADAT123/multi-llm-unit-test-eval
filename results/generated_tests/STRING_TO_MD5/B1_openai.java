package humaneval;

import humaneval.correct.STRING_TO_MD5;
import org.junit.jupiter.api.Test;

import java.security.NoSuchAlgorithmException;

import static org.junit.jupiter.api.Assertions.*;

public class STRING_TO_MD5Test {

    @Test
    void hashesHelloWorld() throws NoSuchAlgorithmException {
        assertEquals("3e25960a79dbc69b674cd4ec67a72c62",
                STRING_TO_MD5.string_to_md5("Hello world"));
    }

    @Test
    void returnsNullForEmptyString() throws NoSuchAlgorithmException {
        assertNull(STRING_TO_MD5.string_to_md5(""));
    }

    @Test
    void hashesOtherStrings() throws NoSuchAlgorithmException {
        assertEquals("5d41402abc4b2a76b9719d911017c592",
                STRING_TO_MD5.string_to_md5("hello"));
        assertEquals("d41d8cd98f00b204e9800998ecf8427e",
                STRING_TO_MD5.string_to_md5(" "));
        assertEquals("0cc175b9c0f1b6a831c399e269772661",
                STRING_TO_MD5.string_to_md5("a"));
    }

    @Test
    void hashesStringsWithWhitespaceAndPunctuation() throws NoSuchAlgorithmException {
        assertEquals("49f68a5c8493ec2c0bf489821c21fc3b",
                STRING_TO_MD5.string_to_md5("hi"));
        assertEquals("b10a8db164e0754105b7a99be72e3fe5",
                STRING_TO_MD5.string_to_md5("Hello, world!\n"));
    }

    @Test
    void hashesUnicodeText() throws NoSuchAlgorithmException {
        assertEquals("9e107d9d372bb6826bd81d3542a419d6",
                STRING_TO_MD5.string_to_md5("The quick brown fox jumps over the lazy dog"));
        assertEquals("7215ee9c7d9dc229d2921a40e899ec5f",
                STRING_TO_MD5.string_to_md5("你好"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> STRING_TO_MD5.string_to_md5(null));
    }
}
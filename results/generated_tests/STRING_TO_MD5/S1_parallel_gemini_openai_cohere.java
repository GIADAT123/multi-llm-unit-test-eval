package humaneval;

import humaneval.correct.STRING_TO_MD5;
import java.security.NoSuchAlgorithmException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class STRING_TO_MD5Test {
    @Test
        public void test_gemini_0() throws NoSuchAlgorithmException {
            // Spec: If 'text' is an empty string, return None (which translates to null in Java).
            String result = STRING_TO_MD5.string_to_md5("");
            assertNull(result, "MD5 of an empty string should be null");
        }

    @Test
        public void test_gemini_1() throws NoSuchAlgorithmException {
            // Spec example: string_to_md5('Hello world') == '3e25960a79dbc69b674cd4ec67a72c62'
            String result = STRING_TO_MD5.string_to_md5("Hello world");
            assertEquals("3e25960a79dbc69b674cd4ec67a72c62", result);
        }

    @Test
        public void test_gemini_2() throws NoSuchAlgorithmException {
            // Known MD5 for "test" is "098f6bcd4621d373cade4e832627b4f6"
            String result = STRING_TO_MD5.string_to_md5("test");
            assertEquals("098f6bcd4621d373cade4e832627b4f6", result);
        }

    @Test
        public void test_gemini_3() throws NoSuchAlgorithmException {
            // Known MD5 for "a" is "0cc175b9c0f1b6a831c399e269772661"
            String result = STRING_TO_MD5.string_to_md5("a");
            assertEquals("0cc175b9c0f1b6a831c399e269772661", result);
        }

    @Test
        void test_openai_0() throws NoSuchAlgorithmException {
            assertEquals("3e25960a79dbc69b674cd4ec67a72c62",
                    STRING_TO_MD5.string_to_md5("Hello world"));
        }

    @Test
        void test_openai_1() throws NoSuchAlgorithmException {
            assertNull(STRING_TO_MD5.string_to_md5(""));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class,
                    () -> STRING_TO_MD5.string_to_md5(null));
        }

    @Test
        public void test_cohere_0() throws NoSuchAlgorithmException {
            String text = "Hello world";
            String expected = "3e25960a79dbc69b674cd4ec67a72c62";
            String actual = STRING_TO_MD5.string_to_md5(text);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_1() throws NoSuchAlgorithmException {
            String text = "";
            String actual = STRING_TO_MD5.string_to_md5(text);
            assertNull(actual);
        }

    @Test
        public void test_cohere_3() throws NoSuchAlgorithmException {
            String text = "abcdefghijklmnopqrstuvwxyz";
            String expected = "c3fcd3d76192e4007dfb496cca67e13b";
            String actual = STRING_TO_MD5.string_to_md5(text);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_4() throws NoSuchAlgorithmException {
            String text = "1234567890";
            String expected = "e807f1fcf82d132f9bb018ca6738a19f";
            String actual = STRING_TO_MD5.string_to_md5(text);
            assertEquals(expected, actual);
        }
}

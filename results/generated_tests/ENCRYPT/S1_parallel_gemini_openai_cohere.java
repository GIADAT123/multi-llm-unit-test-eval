package humaneval;

import humaneval.correct.ENCRYPT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ENCRYPTTest {
    @Test
        public void test_gemini_0() {
            assertEquals("lm", ENCRYPT.encrypt("hi"));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("ewhjklnop", ENCRYPT.encrypt("asdfghjkl"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals("kj", ENCRYPT.encrypt("gf"));
        }

    @Test
        public void test_gemini_4() {
            // 'w' (index 22) + 4 = index 26 % 26 = 0 ('a')
            // 'x' (index 23) + 4 = index 27 % 26 = 1 ('b')
            // 'y' (index 24) + 4 = index 28 % 26 = 2 ('c')
            // 'z' (index 25) + 4 = index 29 % 26 = 3 ('d')
            assertEquals("abcd", ENCRYPT.encrypt("wxyz"));
        }

    @Test
        public void test_gemini_5() {
            // Non-alphabetic characters should remain unchanged
            assertEquals("lm 123!", ENCRYPT.encrypt("hi 123!"));
        }

    @Test
        public void test_gemini_6() {
            assertEquals("", ENCRYPT.encrypt(""));
        }

    @Test
        public void test_gemini_7() {
            // The implementation checks 'a' <= c && c <= 'z', so uppercase letters are left unchanged
            assertEquals("HI", ENCRYPT.encrypt("HI"));
        }

    @Test
        void test_openai_0() {
            assertEquals("lm", ENCRYPT.encrypt("hi"));
            assertEquals("ewhjklnop", ENCRYPT.encrypt("asdfghjkl"));
            assertEquals("kj", ENCRYPT.encrypt("gf"));
            assertEquals("ix", ENCRYPT.encrypt("et"));
        }

    @Test
        void test_openai_1() {
            assertEquals("efghijklmnopqrstuvwxyzabcd", ENCRYPT.encrypt("abcdefghijklmnopqrstuvwxyz"));
            assertEquals("abcd", ENCRYPT.encrypt("wxyz"));
            assertEquals("a", ENCRYPT.encrypt("w"));
            assertEquals("z", ENCRYPT.encrypt("v"));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> ENCRYPT.encrypt(null));
        }

    @Test
        public void test_cohere_4() {
            assertEquals("123", ENCRYPT.encrypt("123"));
            assertEquals("!@#", ENCRYPT.encrypt("!@#"));
            assertEquals(" ", ENCRYPT.encrypt(" "));
        }
}

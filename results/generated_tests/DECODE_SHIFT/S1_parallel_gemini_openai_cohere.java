package humaneval;

import humaneval.correct.DECODE_SHIFT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DECODE_SHIFTTest {
    @Test
        public void test_gemini_0() {
            String original = "hello";
            String encoded = DECODE_SHIFT.encode_shift(original);
            String decoded = DECODE_SHIFT.decode_shift(encoded);
    
            assertEquals("mjqqt", encoded);
            assertEquals(original, decoded);
        }

    @Test
        public void test_gemini_2() {
            // 'a' is the lower bound assumption in the implementation
            String original = "a";
            String encoded = DECODE_SHIFT.encode_shift(original);
            String decoded = DECODE_SHIFT.decode_shift(encoded);
    
            assertEquals("f", encoded);
            assertEquals(original, decoded);
        }

    @Test
        public void test_gemini_3() {
            String original = "abcdefghijklmnopqrstuvwxyz";
            String encoded = DECODE_SHIFT.encode_shift(original);
            String decoded = DECODE_SHIFT.decode_shift(encoded);
    
            assertEquals(original, decoded);
        }

    @Test
        public void test_gemini_4() {
            String original = "";
            String encoded = DECODE_SHIFT.encode_shift(original);
            String decoded = DECODE_SHIFT.decode_shift(encoded);
    
            assertEquals("", encoded);
            assertEquals("", decoded);
        }

    @Test
        void test_openai_0() {
            assertEquals("fghijklmnopqrstuvwxyzabcde", DECODE_SHIFT.encode_shift("abcdefghijklmnopqrstuvwxyz"));
            assertEquals("mjqqt", DECODE_SHIFT.encode_shift("hello"));
            assertEquals("f", DECODE_SHIFT.encode_shift("a"));
            assertEquals("e", DECODE_SHIFT.encode_shift("z"));
        }

    @Test
        void test_openai_1() {
            assertEquals("abcdefghijklmnopqrstuvwxyz",
                    DECODE_SHIFT.decode_shift("fghijklmnopqrstuvwxyzabcde"));
            assertEquals("hello", DECODE_SHIFT.decode_shift("mjqqt"));
            assertEquals("a", DECODE_SHIFT.decode_shift("f"));
            assertEquals("z", DECODE_SHIFT.decode_shift("e"));
        }

    @Test
        void test_openai_3() {
            assertEquals("", DECODE_SHIFT.encode_shift(""));
            assertEquals("", DECODE_SHIFT.decode_shift(""));
        }

    @Test
        void test_openai_4() {
            assertThrows(NullPointerException.class, () -> DECODE_SHIFT.encode_shift(null));
            assertThrows(NullPointerException.class, () -> DECODE_SHIFT.decode_shift(null));
        }
}

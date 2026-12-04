package humaneval;

import humaneval.correct.COUNT_UPPER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class COUNT_UPPERTest {
    @Test
        public void test_gemini_0() {
            // 'a' (index 0 - even, lowercase)
            // 'B' (index 1 - odd)
            // 'C' (index 2 - even, uppercase consonant)
            // 'd' (index 3 - odd)
            // 'E' (index 4 - even, uppercase vowel -> count + 1)
            // 'f' (index 5 - odd)
            assertEquals(1, COUNT_UPPER.count_upper("aBCdEf"));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(0, COUNT_UPPER.count_upper("abcdefg"));
        }

    @Test
        public void test_gemini_2() {
            // 'd' (index 0 - even)
            // 'B' (index 1 - odd)
            // 'B' (index 2 - even)
            // 'E' (index 3 - odd)
            // None of the even indices (0 and 2) contain uppercase vowels.
            assertEquals(0, COUNT_UPPER.count_upper("dBBE"));
        }

    @Test
        public void test_gemini_5() {
            assertEquals(0, COUNT_UPPER.count_upper(""));
        }

    @Test
        public void test_gemini_6() {
            assertEquals(1, COUNT_UPPER.count_upper("A"));
        }

    @Test
        public void test_gemini_7() {
            assertEquals(0, COUNT_UPPER.count_upper("B"));
        }

    @Test
        void test_openai_1() {
            assertEquals(0, COUNT_UPPER.count_upper("aE"));
            assertEquals(1, COUNT_UPPER.count_upper("AE"));
            assertEquals(1, COUNT_UPPER.count_upper("xAxxE"));
        }

    @Test
        void test_openai_3() {
            assertEquals(0, COUNT_UPPER.count_upper(""));
            assertEquals(1, COUNT_UPPER.count_upper("A"));
            assertEquals(0, COUNT_UPPER.count_upper("a"));
        }

    @Test
        void test_openai_4() {
            assertEquals(0, COUNT_UPPER.count_upper("BCDFG"));
            assertEquals(0, COUNT_UPPER.count_upper("12345"));
            assertEquals(2, COUNT_UPPER.count_upper("A1E2"));
        }

    @Test
        void test_openai_5() {
            assertEquals(0, COUNT_UPPER.count_upper("aeiou"));
            assertEquals(0, COUNT_UPPER.count_upper("ÄÉÍÓÚ"));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> COUNT_UPPER.count_upper(null));
        }
}

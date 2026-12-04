package humaneval;

import humaneval.correct.FIX_SPACES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIX_SPACESTest {
    @Test
        public void test_gemini_0() {
            assertEquals("Example", FIX_SPACES.fix_spaces("Example"));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("Example_1", FIX_SPACES.fix_spaces("Example 1"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals("_Example_2", FIX_SPACES.fix_spaces(" Example 2"));
        }

    @Test
        public void test_gemini_3() {
            assertEquals("_Example-3", FIX_SPACES.fix_spaces(" Example   3"));
        }

    @Test
        public void test_gemini_4() {
            assertEquals("HelloWorld", FIX_SPACES.fix_spaces("HelloWorld"));
        }

    @Test
        public void test_gemini_5() {
            assertEquals("_", FIX_SPACES.fix_spaces(" "));
        }

    @Test
        public void test_gemini_6() {
            assertEquals("__", FIX_SPACES.fix_spaces("  "));
        }

    @Test
        public void test_gemini_7() {
            assertEquals("-", FIX_SPACES.fix_spaces("   "));
        }

    @Test
        public void test_gemini_9() {
            assertEquals("Example_", FIX_SPACES.fix_spaces("Example "));
        }

    @Test
        public void test_gemini_10() {
            assertEquals("Example__", FIX_SPACES.fix_spaces("Example  "));
        }

    @Test
        public void test_gemini_11() {
            assertEquals("Example-", FIX_SPACES.fix_spaces("Example   "));
        }

    @Test
        public void test_gemini_12() {
            assertEquals("", FIX_SPACES.fix_spaces(""));
        }

    @Test
        void test_openai_0() {
            assertEquals("Example", FIX_SPACES.fix_spaces("Example"));
            assertEquals("", FIX_SPACES.fix_spaces(""));
            assertEquals("123-abc", FIX_SPACES.fix_spaces("123-abc"));
        }

    @Test
        void test_openai_1() {
            assertEquals("Example_1", FIX_SPACES.fix_spaces("Example 1"));
            assertEquals("Example__1", FIX_SPACES.fix_spaces("Example  1"));
            assertEquals("_Example_2", FIX_SPACES.fix_spaces(" Example 2"));
        }

    @Test
        void test_openai_2() {
            assertEquals("Example-3", FIX_SPACES.fix_spaces("Example   3"));
            assertEquals("_Example-3", FIX_SPACES.fix_spaces(" Example   3"));
            assertEquals("a-b", FIX_SPACES.fix_spaces("a    b"));
        }

    @Test
        void test_openai_3() {
            assertEquals("_", FIX_SPACES.fix_spaces(" "));
            assertEquals("__", FIX_SPACES.fix_spaces("  "));
            assertEquals("-", FIX_SPACES.fix_spaces("   "));
            assertEquals("a_", FIX_SPACES.fix_spaces("a "));
            assertEquals("a__", FIX_SPACES.fix_spaces("a  "));
            assertEquals("a-", FIX_SPACES.fix_spaces("a   "));
        }

    @Test
        void test_openai_4() {
            assertEquals("a_b-c", FIX_SPACES.fix_spaces("a b   c"));
            assertEquals("a__b_c", FIX_SPACES.fix_spaces("a  b c"));
            assertEquals("-a_b", FIX_SPACES.fix_spaces("   a b"));
        }

    @Test
        void test_openai_5() {
            assertEquals("-12", FIX_SPACES.fix_spaces("-12"));
            assertEquals("value_-12", FIX_SPACES.fix_spaces("value -12"));
            assertEquals("a\tb\nc", FIX_SPACES.fix_spaces("a\tb\nc"));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> FIX_SPACES.fix_spaces(null));
        }
}

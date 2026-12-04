package humaneval;

import humaneval.correct.DO_ALGEBRA;
import javax.script.ScriptException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DO_ALGEBRATest {
    @Test
        void test_openai_7() {
            assertThrows(RuntimeException.class,
                    () -> DO_ALGEBRA.do_algebra(new String[0], new int[]{1}));
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class,
                    () -> DO_ALGEBRA.do_algebra(null, new int[]{1, 2}));
            assertThrows(NullPointerException.class,
                    () -> DO_ALGEBRA.do_algebra(new String[]{"+"}, null));
        }

    @Test
        public void test_cohere_4() {
            String[] operator = null;
            int[] operand = {2, 3, 4};
            assertThrows(NullPointerException.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
        }

    @Test
        public void test_cohere_5() {
            String[] operator = {"+"};
            int[] operand = {};
            assertThrows(ArrayIndexOutOfBoundsException.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
        }

    @Test
        public void test_cohere_6() {
            String[] operator = {"+"};
            int[] operand = null;
            assertThrows(NullPointerException.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
        }
}

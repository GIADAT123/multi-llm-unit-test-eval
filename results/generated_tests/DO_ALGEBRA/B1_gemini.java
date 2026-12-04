package humaneval;

import humaneval.correct.DO_ALGEBRA;
import org.junit.jupiter.api.Test;
import javax.script.ScriptException;

import static org.junit.jupiter.api.Assertions.*;

public class DO_ALGEBRATest {

    @Test
    public void testExampleCase() throws ScriptException {
        String[] operators = {"+", "*", "-"};
        int[] operands = {2, 3, 4, 5};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        // 2 + 3 * 4 - 5 => 2 + 12 - 5 = 9
        assertEquals(9.0, result, 1e-5);
    }

    @Test
    public void testSimpleAddition() throws ScriptException {
        String[] operators = {"+"};
        int[] operands = {5, 10};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        // 5 + 10 = 15
        assertEquals(15.0, result, 1e-5);
    }

    @Test
    public void testAllBasicOperations() throws ScriptException {
        String[] operators = {"+", "-", "*", "/"};
        int[] operands = {10, 2, 3, 4, 2};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        // 10 + 2 - 3 * 4 / 2
        // JavaScript evaluation follows standard operator precedence:
        // 10 + 2 - ((3 * 4) / 2) => 12 - 6 = 6
        assertEquals(6.0, result, 1e-5);
    }

    @Test
    public void testFloorDivision() throws ScriptException {
        String[] operators = {"/"};
        int[] operands = {7, 2};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        // 7 / 2 in JavaScript (engine eval) might yield 3.5
        assertEquals(3.5, result, 1e-5);
    }

    @Test
    public void testZeroOperands() throws ScriptException {
        String[] operators = {"+", "*"};
        int[] operands = {0, 0, 5};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        // 0 + 0 * 5 = 0
        assertEquals(0.0, result, 1e-5);
    }

    @Test
    public void testSingleOperatorMultipleDigits() throws ScriptException {
        String[] operators = {"*"};
        int[] operands = {12, 12};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        // 12 * 12 = 144
        assertEquals(144.0, result, 1e-5);
    }
}
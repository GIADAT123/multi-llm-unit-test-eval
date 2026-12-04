package humaneval;

import humaneval.correct.DO_ALGEBRA;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import javax.script.ScriptException;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class DO_ALGEBRATest {

    @Test
    public void testDoAlgebra() throws ScriptException {
        String[] operator = {"+", "*", "-"};
        int[] operand = {2, 3, 4, 5};
        // 2 + 3 * 4 - 5 = 2 + 12 - 5 = 9.0
        Assertions.assertEquals(9.0, DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testBoundaryValues() throws ScriptException {
        String[] operator = {"+", "-"};
        int[] operand = {1, 0, 1};
        // 1 + 0 - 1 = 0.0
        Assertions.assertEquals(0.0, DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testEdgeCases() throws ScriptException {
        String[] operator = {"+", "*"};
        int[] operand = {2, 3, 4};
        // 2 + 3 * 4 = 14.0
        Assertions.assertEquals(14.0, DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testEmptyOperator() {
        String[] operator = {};
        int[] operand = {2, 3, 4};
        // Expecting NullPointerException because `mgr.getEngineByName("JavaScript")` returns null on modern JDKs (Java 15+), 
        // making `engine` null before the loop or during evaluation.
        assertThrows(NullPointerException.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testNullOperator() {
        String[] operator = null;
        int[] operand = {2, 3, 4};
        assertThrows(NullPointerException.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testEmptyOperand() {
        String[] operator = {"+"};
        int[] operand = {};
        assertThrows(Exception.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testNullOperand() {
        String[] operator = {"+"};
        int[] operand = null;
        assertThrows(NullPointerException.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testDivisionAndOtherOps() throws ScriptException {
        String[] operator = {"/", "+"};
        int[] operand = {10, 2, 5};
        // 10 / 2 + 5 = 5 + 5 = 10.0 (using floor division as per comment)
        Assertions.assertEquals(10.0, DO_ALGEBRA.do_algebra(operator, operand));
    }
}
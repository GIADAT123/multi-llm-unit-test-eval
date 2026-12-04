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
        Assertions.assertEquals(9.0, DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testBoundaryValues() throws ScriptException {
        String[] operator = {"+", "-", "+"};
        int[] operand = {1, 0, 1};
        Assertions.assertEquals(2.0, DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testEdgeCases() throws ScriptException {
        String[] operator = {"+", "*"};
        int[] operand = {2, 3, 4};
        Assertions.assertEquals(14.0, DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testEmptyOperator() {
        String[] operator = {};
        int[] operand = {2, 3, 4};
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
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
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testNullOperand() {
        String[] operator = {"+"};
        int[] operand = null;
        assertThrows(NullPointerException.class, () -> DO_ALGEBRA.do_algebra(operator, operand));
    }

    @Test
    public void testNegativeNumbers() throws ScriptException {
        String[] operator = {"+", "-", "+"};
        int[] operand = {2, -3, 4};
        Assertions.assertEquals(3.0, DO_ALGEBRA.do_algebra(operator, operand));
    }
}
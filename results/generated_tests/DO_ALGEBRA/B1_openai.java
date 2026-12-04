package humaneval;

import humaneval.correct.DO_ALGEBRA;
import org.junit.jupiter.api.Test;

import javax.script.ScriptException;

import static org.junit.jupiter.api.Assertions.*;

public class DO_ALGEBRATest {

    @Test
    void evaluatesExampleUsingNormalOperatorPrecedence() throws ScriptException {
        assertEquals(9.0, DO_ALGEBRA.do_algebra(
                new String[]{"+", "*", "-"},
                new int[]{2, 3, 4, 5}), 0.0);
    }

    @Test
    void evaluatesAdditionAndSubtractionLeftToRight() throws ScriptException {
        assertEquals(5.0, DO_ALGEBRA.do_algebra(
                new String[]{"+", "-"},
                new int[]{10, 3, 2}), 0.0);
    }

    @Test
    void evaluatesMultiplicationAndDivisionWithPrecedence() throws ScriptException {
        assertEquals(7.0, DO_ALGEBRA.do_algebra(
                new String[]{"*", "/", "+"},
                new int[]{2, 6, 3, 1}), 0.0);
    }

    @Test
    void supportsFloorDivisionForNonNegativeOperands() throws ScriptException {
        assertEquals(3.0, DO_ALGEBRA.do_algebra(
                new String[]{"/"},
                new int[]{10, 3}), 0.0);
    }

    @Test
    void supportsExponentiation() throws ScriptException {
        assertEquals(32.0, DO_ALGEBRA.do_algebra(
                new String[]{"**"},
                new int[]{2, 5}), 0.0);
    }

    @Test
    void handlesZeroOperandsAndZeroResult() throws ScriptException {
        assertEquals(0.0, DO_ALGEBRA.do_algebra(
                new String[]{"*"},
                new int[]{0, 9}), 0.0);
        assertEquals(0.0, DO_ALGEBRA.do_algebra(
                new String[]{"-"},
                new int[]{4, 4}), 0.0);
    }

    @Test
    void handlesSingleDigitOperandsAndMultipleOperators() throws ScriptException {
        assertEquals(6.0, DO_ALGEBRA.do_algebra(
                new String[]{"+", "+", "+"},
                new int[]{1, 2, 1, 2}), 0.0);
    }

    @Test
    void emptyOperatorArrayAndSingleOperandAreOutsideSpecification() {
        assertThrows(RuntimeException.class,
                () -> DO_ALGEBRA.do_algebra(new String[0], new int[]{1}));
    }

    @Test
    void nullInputsAreRejected() {
        assertThrows(NullPointerException.class,
                () -> DO_ALGEBRA.do_algebra(null, new int[]{1, 2}));
        assertThrows(NullPointerException.class,
                () -> DO_ALGEBRA.do_algebra(new String[]{"+"}, null));
    }

    @Test
    void negativeOperandsAreOutsideSpecification() throws ScriptException {
        assertEquals(-1.0, DO_ALGEBRA.do_algebra(
                new String[]{"+"},
                new int[]{-2, 1}), 0.0);
    }
}
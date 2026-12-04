package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.FACTORIZE;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class FACTORIZETest {

    @Test
    public void testFactorizeNormalCase() {
        List<Integer> expected = new ArrayList<>();
        expected.add(2);
        expected.add(3);
        expected.add(5);
        assertEquals(expected, FACTORIZE.factorize(30));
    }

    @Test
    public void testFactorizeBoundaryValue() {
        List<Integer> expected = new ArrayList<>();
        expected.add(2);
        expected.add(3);
        expected.add(5);
        expected.add(7);
        assertEquals(expected, FACTORIZE.factorize(210));
    }

    @Test
    public void testFactorizeEdgeCase() {
        List<Integer> expected = new ArrayList<>();
        expected.add(2);
        expected.add(2);
        expected.add(2);
        expected.add(2);
        expected.add(2);
        assertEquals(expected, FACTORIZE.factorize(32));
    }

    @Test
    public void testFactorizeEmptyInput() {
        assertThrows(ArithmeticException.class, () -> FACTORIZE.factorize(0));
    }

    @Test
    public void testFactorizeNegativeNumber() {
        assertThrows(ArithmeticException.class, () -> FACTORIZE.factorize(-10));
    }
}
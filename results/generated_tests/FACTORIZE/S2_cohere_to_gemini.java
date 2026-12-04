package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import humaneval.correct.FACTORIZE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

public class FACTORIZETest {

    @Test
    public void testFactorizeNormalCase() {
        List<Integer> expected = Arrays.asList(2, 3, 5);
        assertEquals(expected, FACTORIZE.factorize(30));
    }

    @Test
    public void testFactorizeBoundaryValue() {
        List<Integer> expected = Arrays.asList(2, 3, 5, 7);
        assertEquals(expected, FACTORIZE.factorize(210));
    }

    @Test
    public void testFactorizeEdgeCase() {
        List<Integer> expected = Arrays.asList(2, 2, 2, 2, 2);
        assertEquals(expected, FACTORIZE.factorize(32));
    }

    @Test
    public void testFactorizePrimeNumber() {
        List<Integer> expected = Arrays.asList(13);
        assertEquals(expected, FACTORIZE.factorize(13));
    }

    @Test
    public void testFactorizeOne() {
        List<Integer> expected = new ArrayList<>();
        assertEquals(expected, FACTORIZE.factorize(1));
    }

    @Test
    public void testFactorizeZero() {
        List<Integer> expected = new ArrayList<>();
        assertEquals(expected, FACTORIZE.factorize(0));
    }

    @Test
    public void testFactorizeNegativeNumber() {
        List<Integer> expected = new ArrayList<>();
        assertEquals(expected, FACTORIZE.factorize(-10));
    }
}
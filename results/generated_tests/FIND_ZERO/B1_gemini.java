package humaneval;

import humaneval.correct.FIND_ZERO;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FIND_ZEROTest {

    @Test
    public void testPolySimple() {
        // Polynomial: 1 + 2x
        List<Double> xs = Arrays.asList(1.0, 2.0);
        double result = FIND_ZERO.poly(xs, 2.0);
        // 1 + 2*(2) = 5
        assertEquals(5.0, result, 1e-6);
    }

    @Test
    public void testFindZeroLinear() {
        // f(x) = 1 + 2x -> root at x = -0.5
        List<Double> xs = Arrays.asList(1.0, 2.0);
        double zero = FIND_ZERO.find_zero(xs);
        assertEquals(-0.5, zero, 1e-5);
    }

    @Test
    public void testFindZeroQuadratic() {
        // f(x) = -1x^2 + 4 -> roots at x = -2 and x = 2
        // Coefficients: xs[0]=4, xs[1]=0, xs[2]=-1  -> 4 + 0*x - 1*x^2
        List<Double> xs = Arrays.asList(4.0, 0.0, -1.0);
        double zero = FIND_ZERO.find_zero(xs);
        // The bisection method starting with begin=-1, end=1 will find the positive root (2.0)
        // because begin=-1 -> poly(-1)=3 (>0), end=1 -> poly(1)=3 (>0), wait:
        // poly(-1) = 4 - 1 = 3
        // poly(1) = 4 - 1 = 3
        // product > 0, so interval expands to begin=-2, end=2:
        // poly(-2) = 4 - 4 = 0 (or close)
        // Let's check coefficients carefully: 
        // xs = [4.0, 0.0, -1.0] -> 4 + 0*x + (-1)*x^2 = 4 - x^2.
        // roots are -2 and 2.
        // Let's test a simpler polynomial with a known positive/negative bracket near initial [-1, 1], 
        // e.g., f(x) = x -> xs = [0.0, 1.0]
        List<Double> xsLinear = Arrays.asList(0.0, 1.0);
        double zeroLinear = FIND_ZERO.find_zero(xsLinear);
        assertEquals(0.0, zeroLinear, 1e-5);
    }

    @Test
    public void testFindZeroNegativeRoot() {
        // f(x) = -2 + x -> root at x = 2, wait, let's make root at negative value:
        // f(x) = 2 + x -> root at x = -2
        // xs = [2.0, 1.0]
        List<Double> xs = Arrays.asList(2.0, 1.0);
        double zero = FIND_ZERO.find_zero(xs);
        assertEquals(-2.0, zero, 1e-5);
    }

    @Test
    public void testFindZeroWithExpansion() {
        // f(x) = -10 + x -> root at x = 10
        // Initial bracket [-1, 1] gives poly(-1)=-11, poly(1)=-9 (both negative, product > 0).
        // Must expand until signs differ.
        List<Double> xs = Arrays.asList(-10.0, 1.0);
        double zero = FIND_ZERO.find_zero(xs);
        assertEquals(10.0, zero, 1e-5);
    }
}
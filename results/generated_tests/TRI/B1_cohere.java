package humaneval;

import humaneval.correct.TRI;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRITest {

    @Test
    public void testTri() {
        int[] expected = {1, 3, 2, 8};
        int[] actual = TRI.tri(3);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testTriWithZero() {
        int[] expected = {1};
        int[] actual = TRI.tri(0);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testTriWithNegative() {
        int[] expected = {1, 3, 2, 8};
        int[] actual = TRI.tri(-1);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testTriWithEven() {
        int[] expected = {1, 3, 2, 8, 14, 24, 44, 81, 149, 274, 504};
        int[] actual = TRI.tri(9);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testTriWithOdd() {
        int[] expected = {1, 3, 2, 8, 14, 24, 44, 81, 149, 274, 504, 927, 1705, 3136, 5768, 10602};
        int[] actual = TRI.tri(14);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testTriWithLargeNumber() {
        int[] expected = {1, 3, 2, 8, 14, 24, 44, 81, 149, 274, 504, 927, 1705, 3136, 5768, 10602, 19512, 35896, 66049, 121414, 223316, 410748};
        int[] actual = TRI.tri(19);
        assertArrayEquals(expected, actual);
    }
}
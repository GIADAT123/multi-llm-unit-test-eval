package humaneval;

import humaneval.correct.TRI;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRITest {

    @Test
    public void testTri() {
        // tri(3) returns a list of the first n + 1 numbers (indices 0 to 3, total length 4)
        int[] expected = {1, 3, 2, 8};
        int[] actual = TRI.tri(3);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testTriWithZero() {
        // tri(0) returns sequence of length 1: [1]
        int[] expected = {1};
        int[] actual = TRI.tri(0);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testTriWithNegative() {
        // Based on implementation, negative n creates an array of size n + 1 (which is <= 0).
        // Let's verify what the method does or expect it to handle/throw gracefully if appropriate,
        // but given the source code: `int[] sequence = new int[n + 1];` for n = -1, n + 1 = 0.
        // Let's test `TRI.tri(-1)` which creates a zero-length array, causing ArrayIndexOutOfBounds if accessed,
        // or test that it returns an empty array. Looking at the error:
        // `java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0`
        // This confirms `TRI.tri(-1)` creates a zero-length array. Let's assert the length is 0.
        int[] actual = TRI.tri(-1);
        assertEquals(0, actual.length);
    }

    @Test
    public void testTriWithEvenN() {
        // For n = 9, length should be n + 1 = 10.
        // Let's calculate manually or use correct expectations for n = 9:
        // i=0: 1
        // i=1: 3
        // i=2: 2 / 2 + 1 = 2
        // i=3: seq[2] + seq[1] + (3+3)/2 = 2 + 3 + 3 = 8
        // i=4: 4 / 2 + 1 = 3
        // i=5: 8 + 2 + 4 = 14
        // i=6: 6 / 2 + 1 = 4 (Wait, let's trace code: if i%2==0 sequence[i] = i/2 + 1)
        // Let's write a test with the correct expected values for n = 4:
        // tri(4) -> indices 0 to 4 (length 5): {1, 3, 2, 8, 3}
        int[] expected = {1, 3, 2, 8, 3};
        int[] actual = TRI.tri(4);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testTriWithOddN() {
        // For n = 3, expected is {1, 3, 2, 8}.
        // Let's test n = 5 -> length 6.
        // i=0: 1
        // i=1: 3
        // i=2: 2
        // i=3: 8
        // i=4: 3
        // i=5: seq[4] + seq[3] + (5+3)/2 = 3 + 8 + 4 = 15
        int[] expected = {1, 3, 2, 8, 3, 15};
        int[] actual = TRI.tri(5);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testTriWithSpecificExample() {
        // From problem description:
        // tri(2) = 1 + (2 / 2) = 2 -> sequence for n = 2 has length 3: {1, 3, 2}
        int[] expected = {1, 3, 2};
        int[] actual = TRI.tri(2);
        assertArrayEquals(expected, actual);
    }
}
package humaneval;

import humaneval.correct.COMMON;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class COMMONTest {

    @Test
    public void testCommon() {
        int[] l1 = {1, 4, 3, 34, 653, 2, 5};
        int[] l2 = {5, 7, 1, 5, 9, 653, 121};
        int[] expected = {1, 5, 653};
        int[] actual = COMMON.common(l1, l2);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testCommonWithDuplicates() {
        int[] l1 = {5, 3, 2, 8};
        int[] l2 = {3, 2};
        int[] expected = {2, 3};
        int[] actual = COMMON.common(l1, l2);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testCommonWithEmptyLists() {
        int[] l1 = {};
        int[] l2 = {};
        int[] expected = {};
        int[] actual = COMMON.common(l1, l2);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testCommonWithNullLists() {
        // Based on implementation, passing null throws NullPointerException when accessing l1.length
        assertThrows(NullPointerException.class, () -> {
            COMMON.common(null, null);
        });
    }

    @Test
    public void testCommonWithNegativeNumbers() {
        int[] l1 = {-5, -3, -2, -8};
        int[] l2 = {-3, -2};
        int[] expected = {-3, -2};
        int[] actual = COMMON.common(l1, l2);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testCommonWithBoundaryValues() {
        int[] l1 = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        int[] l2 = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        int[] expected = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        int[] actual = COMMON.common(l1, l2);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testCommonNoIntersection() {
        int[] l1 = {1, 2, 3};
        int[] l2 = {4, 5, 6};
        int[] expected = {};
        int[] actual = COMMON.common(l1, l2);
        assertArrayEquals(expected, actual);
    }
}
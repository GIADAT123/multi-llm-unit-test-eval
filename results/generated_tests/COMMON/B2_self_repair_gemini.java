package humaneval;

import humaneval.correct.COMMON;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COMMONTest {

    @Test
    public void testCommonStandardCase1() {
        int[] l1 = {1, 4, 3, 34, 653, 2, 5};
        int[] l2 = {5, 7, 1, 5, 9, 653, 121};
        int[] expected = {1, 5, 653};
        assertArrayEquals(expected, COMMON.common(l1, l2));
    }

    @Test
    public void testCommonStandardCase2() {
        int[] l1 = {5, 3, 2, 8};
        int[] l2 = {3, 2};
        int[] expected = {2, 3};
        assertArrayEquals(expected, COMMON.common(l1, l2));
    }

    @Test
    public void testCommonNoCommonElements() {
        int[] l1 = {1, 2, 3};
        int[] l2 = {4, 5, 6};
        int[] expected = {};
        assertArrayEquals(expected, COMMON.common(l1, l2));
    }

    @Test
    public void testCommonDuplicatesInInputs() {
        int[] l1 = {2, 2, 3, 3, 5, 5};
        int[] l2 = {2, 3, 3, 5, 5, 5};
        int[] expected = {2, 3, 5};
        assertArrayEquals(expected, COMMON.common(l1, l2));
    }

    @Test
    public void testCommonNegativeNumbers() {
        int[] l1 = {-1, -5, 3, 0};
        int[] l2 = {-5, 0, 7, 3};
        int[] expected = {-5, 0, 3};
        assertArrayEquals(expected, COMMON.common(l1, l2));
    }

    @Test
    public void testCommonOneEmptyList() {
        int[] l1 = {};
        int[] l2 = {1, 2, 3};
        int[] expected = {};
        assertArrayEquals(expected, COMMON.common(l1, l2));
    }

    @Test
    public void testCommonBothEmptyLists() {
        int[] l1 = {};
        int[] l2 = {};
        int[] expected = {};
        assertArrayEquals(expected, COMMON.common(l1, l2));
    }

    @Test
    public void testCommonIdenticalLists() {
        int[] l1 = {4, 1, 3};
        int[] l2 = {4, 1, 3};
        int[] expected = {1, 3, 4};
        assertArrayEquals(expected, COMMON.common(l1, l2));
    }
}
package humaneval;

import humaneval.correct.SPECIAL_FILTER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SPECIAL_FILTERTest {

    @Test
    public void testExample1() {
        int[] nums = {15, -73, 14, -15};
        assertEquals(1, SPECIAL_FILTER.special_filter(nums));
    }

    @Test
    public void testExample2() {
        int[] nums = {33, -2, -3, 45, 21, 109};
        assertEquals(2, SPECIAL_FILTER.special_filter(nums));
    }

    @Test
    public void testEmptyArray() {
        int[] nums = {};
        assertEquals(0, SPECIAL_FILTER.special_filter(nums));
    }

    @Test
    public void testAllNumbersLessThanOrEqualTo10() {
        int[] nums = {10, 9, 5, -15, 0};
        assertEquals(0, SPECIAL_FILTER.special_filter(nums));
    }

    @Test
    public void testValidSpecialFilterNumbers() {
        // 13: > 10, first digit 1 (odd), last digit 3 (odd) -> valid
        // 579: > 10, first digit 5 (odd), last digit 9 (odd) -> valid
        int[] nums = {13, 579};
        assertEquals(2, SPECIAL_FILTER.special_filter(nums));
    }

    @Test
    public void testMixedEvenAndOddDigits() {
        // 12: > 10, first digit 1 (odd), last digit 2 (even) -> invalid
        // 23: > 10, first digit 2 (even), last digit 3 (odd) -> invalid
        // 24: > 10, first digit 2 (even), last digit 4 (even) -> invalid
        int[] nums = {12, 23, 24};
        assertEquals(0, SPECIAL_FILTER.special_filter(nums));
    }

    @Test
    public void testBoundaryAround10() {
        // 10 is not > 10
        // 11 has odd first (1) and odd last (1) and is > 10 -> valid
        int[] nums = {10, 11};
        assertEquals(1, SPECIAL_FILTER.special_filter(nums));
    }

    @Test
    public void testExactBoundary11And10() {
        // Specifically targets the strict '>' check at 10 (ConditionalsBoundaryMutator mutant)
        // 10 should be ignored, 11 should be counted.
        int[] nums1 = {10};
        assertEquals(0, SPECIAL_FILTER.special_filter(nums1));

        int[] nums2 = {11};
        assertEquals(1, SPECIAL_FILTER.special_filter(nums2));
    }
}
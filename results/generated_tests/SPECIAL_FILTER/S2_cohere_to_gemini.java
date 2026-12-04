package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import humaneval.correct.SPECIAL_FILTER;

class SPECIAL_FILTERTest {

    @Test
    public void testSpecialFilter() {
        int[] nums1 = {15, -73, 14, -15};
        int[] nums2 = {33, -2, -3, 45, 21, 109};
        int[] nums3 = {11, 22, 33, 44, 55};
        int[] nums4 = {-1, -3, -5, -7, -9};
        int[] nums5 = {10, 20, 30, 40, 50};
        int[] nums6 = {1, 2, 3, 4, 5};
        int[] nums7 = {111, 222, 333, 444, 555};
        int[] nums8 = {11, 22, 33, 44, 55, 66, 77, 88, 99};
        int[] nums9 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] nums10 = {11, 13, 15, 17, 19};
        int[] nums11 = {11, 13, 15, 17, 19, 21, 23, 25, 27, 29};
        int[] nums12 = {11, 13, 15, 17, 19, 31, 33, 35, 37, 39};
        int[] nums13 = {11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39};
        int[] nums14 = {11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39, 41, 43, 45, 47, 49};
        int[] nums15 = {11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39, 41, 43, 45, 47, 49, 51, 53, 55, 57, 59};
        int[] nums16 = {11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39, 41, 43, 45, 47, 49, 51, 53, 55, 57, 59, 61, 63, 65, 67, 69};
        int[] nums17 = {11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39, 41, 43, 45, 47, 49, 51, 53, 55, 57, 59, 61, 63, 65, 67, 69, 71, 73, 75, 77, 79};
        int[] nums18 = {11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39, 41, 43, 45, 47, 49, 51, 53, 55, 57, 59, 61, 63, 65, 67, 69, 71, 73, 75, 77, 79, 81, 83, 85, 87, 89};
        int[] nums19 = {11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39, 41, 43, 45, 47, 49, 51, 53, 55, 57, 59, 61, 63, 65, 67, 69, 71, 73, 75, 77, 79, 81, 83, 85, 87, 89, 91, 93, 95, 97, 99};
        int[] nums20 = {11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31, 33, 35, 37, 39, 41, 43, 45, 47, 49, 51, 53, 55, 57, 59, 61, 63, 65, 67, 69, 71, 73, 75, 77, 79, 81, 83, 85, 87, 89, 91, 93, 95, 97, 99, 101, 103, 105, 107, 109};

        assertEquals(1, SPECIAL_FILTER.special_filter(nums1));
        assertEquals(2, SPECIAL_FILTER.special_filter(nums2));
        assertEquals(0, SPECIAL_FILTER.special_filter(nums3));
        assertEquals(0, SPECIAL_FILTER.special_filter(nums4));
        assertEquals(0, SPECIAL_FILTER.special_filter(nums5));
        assertEquals(0, SPECIAL_FILTER.special_filter(nums6));
        assertEquals(1, SPECIAL_FILTER.special_filter(nums7));
        assertEquals(4, SPECIAL_FILTER.special_filter(nums8));
        assertEquals(0, SPECIAL_FILTER.special_filter(nums9));
        assertEquals(5, SPECIAL_FILTER.special_filter(nums10));
        assertEquals(10, SPECIAL_FILTER.special_filter(nums11));
        assertEquals(15, SPECIAL_FILTER.special_filter(nums12));
        assertEquals(20, SPECIAL_FILTER.special_filter(nums13));
        assertEquals(25, SPECIAL_FILTER.special_filter(nums14));
        assertEquals(30, SPECIAL_FILTER.special_filter(nums15));
        assertEquals(35, SPECIAL_FILTER.special_filter(nums16));
        assertEquals(40, SPECIAL_FILTER.special_filter(nums17));
        assertEquals(45, SPECIAL_FILTER.special_filter(nums18));
        assertEquals(50, SPECIAL_FILTER.special_filter(nums19));
        assertEquals(55, SPECIAL_FILTER.special_filter(nums20));
    }
}
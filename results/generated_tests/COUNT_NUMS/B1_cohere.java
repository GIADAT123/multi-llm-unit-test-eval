package humaneval;

import humaneval.correct.COUNT_NUMS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class COUNT_NUMSTest {

    @Test
    public void testCountNums() {
        // Normal case: Positive numbers
        ArrayList<Integer> positiveNums = new ArrayList<>();
        positiveNums.add(123);
        positiveNums.add(456);
        positiveNums.add(789);
        assertEquals(3, COUNT_NUMS.count_nums(positiveNums));

        // Normal case: Negative numbers
        ArrayList<Integer> negativeNums = new ArrayList<>();
        negativeNums.add(-123);
        negativeNums.add(-456);
        negativeNums.add(-789);
        assertEquals(3, COUNT_NUMS.count_nums(negativeNums));

        // Edge case: Single digit numbers
        ArrayList<Integer> singleDigits = new ArrayList<>();
        singleDigits.add(1);
        singleDigits.add(2);
        singleDigits.add(3);
        assertEquals(3, COUNT_NUMS.count_nums(singleDigits));

        // Edge case: Numbers with leading zeros
        ArrayList<Integer> leadingZeros = new ArrayList<>();
        leadingZeros.add(0);
        leadingZeros.add(10);
        leadingZeros.add(20);
        assertEquals(3, COUNT_NUMS.count_nums(leadingZeros));

        // Boundary value: Empty list
        ArrayList<Integer> emptyList = new ArrayList<>();
        assertEquals(0, COUNT_NUMS.count_nums(emptyList));

        // Boundary value: List with one element
        ArrayList<Integer> singleElement = new ArrayList<>();
        singleElement.add(123);
        assertEquals(1, COUNT_NUMS.count_nums(singleElement));

        // Boundary value: List with maximum integer value
        ArrayList<Integer> maxInt = new ArrayList<>();
        maxInt.add(Integer.MAX_VALUE);
        assertEquals(1, COUNT_NUMS.count_nums(maxInt));

        // Boundary value: List with minimum integer value
        ArrayList<Integer> minInt = new ArrayList<>();
        minInt.add(Integer.MIN_VALUE);
        assertEquals(1, COUNT_NUMS.count_nums(minInt));

        // Edge case: List with negative and positive numbers
        ArrayList<Integer> mixedNums = new ArrayList<>();
        mixedNums.add(-123);
        mixedNums.add(456);
        mixedNums.add(-789);
        mixedNums.add(0);
        assertEquals(3, COUNT_NUMS.count_nums(mixedNums));

        // Edge case: List with duplicate numbers
        ArrayList<Integer> duplicates = new ArrayList<>();
        duplicates.add(123);
        duplicates.add(456);
        duplicates.add(123);
        duplicates.add(789);
        assertEquals(4, COUNT_NUMS.count_nums(duplicates));

        // Null input
        ArrayList<Integer> nullInput = null;
        assertEquals(0, COUNT_NUMS.count_nums(nullInput));
    }
}
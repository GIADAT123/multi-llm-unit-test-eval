package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.COUNT_UP_TO;

public class COUNT_UP_TOTest {

    @Test
    public void testCountUpTo() {
        // Test with n = 5
        List<Integer> expected5 = Arrays.asList(2, 3);
        List<Integer> actual5 = COUNT_UP_TO.count_up_to(5);
        assertEquals(expected5, actual5);

        // Test with n = 11
        List<Integer> expected11 = Arrays.asList(2, 3, 5, 7);
        List<Integer> actual11 = COUNT_UP_TO.count_up_to(11);
        assertEquals(expected11, actual11);

        // Test with n = 0
        List<Integer> expected0 = Arrays.asList();
        List<Integer> actual0 = COUNT_UP_TO.count_up_to(0);
        assertEquals(expected0, actual0);

        // Test with n = 20
        List<Integer> expected20 = Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19);
        List<Integer> actual20 = COUNT_UP_TO.count_up_to(20);
        assertEquals(expected20, actual20);

        // Test with n = 1
        List<Integer> expected1 = Arrays.asList();
        List<Integer> actual1 = COUNT_UP_TO.count_up_to(1);
        assertEquals(expected1, actual1);

        // Test with n = 18
        List<Integer> expected18 = Arrays.asList(2, 3, 5, 7, 11, 13, 17);
        List<Integer> actual18 = COUNT_UP_TO.count_up_to(18);
        assertEquals(expected18, actual18);

        // Test with a large n
        int largeN = 100;
        List<Integer> expectedLarge = Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97);
        List<Integer> actualLarge = COUNT_UP_TO.count_up_to(largeN);
        assertEquals(expectedLarge, actualLarge);

        // Test with a negative n
        int negativeN = -5;
        List<Integer> expectedNegative = Arrays.asList();
        List<Integer> actualNegative = COUNT_UP_TO.count_up_to(negativeN);
        assertEquals(expectedNegative, actualNegative);
    }

    @Test
    public void testPrimeNumbers() {
        // Test with a number that is a prime
        int prime = 7;
        List<Integer> expectedPrime = Arrays.asList(2, 3, 5);
        List<Integer> actualPrime = COUNT_UP_TO.count_up_to(prime);
        assertEquals(expectedPrime, actualPrime);

        // Test with a number that is not a prime
        int notPrime = 9;
        List<Integer> expectedNotPrime = Arrays.asList(2, 3, 5, 7);
        List<Integer> actualNotPrime = COUNT_UP_TO.count_up_to(notPrime);
        assertEquals(expectedNotPrime, actualNotPrime);
    }

    @Test
    public void testBoundaryValues() {
        // Test with n = 2
        List<Integer> expected2 = Arrays.asList(2);
        List<Integer> actual2 = COUNT_UP_TO.count_up_to(2);
        assertEquals(expected2, actual2);

        // Test with n = 3
        List<Integer> expected3 = Arrays.asList(2, 3);
        List<Integer> actual3 = COUNT_UP_TO.count_up_to(3);
        assertEquals(expected3, actual3);

        // Test with n = 4
        List<Integer> expected4 = Arrays.asList(2, 3);
        List<Integer> actual4 = COUNT_UP_TO.count_up_to(4);
        assertEquals(expected4, actual4);
    }

    @Test
    public void testNullInput() {
        // Test with null input
        List<Integer> expectedNull = Arrays.asList();
        List<Integer> actualNull = COUNT_UP_TO.count_up_to(null);
        assertTrue(actualNull.isEmpty());
    }
}
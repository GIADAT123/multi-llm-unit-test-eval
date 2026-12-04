package humaneval;

import humaneval.correct.UNIQUE_DIGITS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class UNIQUE_DIGITSTest {

    @Test
    public void testUniqueDigits() {
        ArrayList<Integer> input1 = new ArrayList<>(Arrays.asList(15, 33, 1422, 1));
        ArrayList<Integer> expected1 = new ArrayList<>(Arrays.asList(1, 15, 33));
        ArrayList<Integer> result1 = UNIQUE_DIGITS.unique_digits(input1);
        assertTrue(result1.containsAll(expected1) && expected1.containsAll(result1));

        ArrayList<Integer> input2 = new ArrayList<>(Arrays.asList(152, 323, 1422, 10));
        ArrayList<Integer> expected2 = new ArrayList<>();
        ArrayList<Integer> result2 = UNIQUE_DIGITS.unique_digits(input2);
        assertTrue(result2.containsAll(expected2) && expected2.containsAll(result2));

        ArrayList<Integer> input3 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
        ArrayList<Integer> expected3 = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
        ArrayList<Integer> result3 = UNIQUE_DIGITS.unique_digits(input3);
        assertTrue(result3.containsAll(expected3) && expected3.containsAll(result3));

        ArrayList<Integer> input4 = new ArrayList<>();
        ArrayList<Integer> expected4 = new ArrayList<>();
        ArrayList<Integer> result4 = UNIQUE_DIGITS.unique_digits(input4);
        assertTrue(result4.containsAll(expected4) && expected4.containsAll(result4));

        ArrayList<Integer> input5 = new ArrayList<>(Arrays.asList(-1, -2, -3, -4, -5));
        ArrayList<Integer> expected5 = new ArrayList<>();
        ArrayList<Integer> result5 = UNIQUE_DIGITS.unique_digits(input5);
        assertTrue(result5.containsAll(expected5) && expected5.containsAll(result5));
    }
}
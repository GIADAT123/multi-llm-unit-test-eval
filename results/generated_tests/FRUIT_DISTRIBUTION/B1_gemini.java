package humaneval;

import humaneval.correct.FRUIT_DISTRIBUTION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FRUIT_DISTRIBUTIONTest {

    @Test
    public void testExample1() {
        String input = "5 apples and 6 oranges";
        int totalFruits = 19;
        int expected = 8; // 19 - 5 - 6 = 8
        assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
    }

    @Test
    public void testExample2() {
        String input = "0 apples and 1 oranges";
        int totalFruits = 3;
        int expected = 2; // 3 - 0 - 1 = 2
        assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
    }

    @Test
    public void testExample3() {
        String input = "2 apples and 3 oranges";
        int totalFruits = 100;
        int expected = 95; // 100 - 2 - 3 = 95
        assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
    }

    @Test
    public void testExample4() {
        String input = "100 apples and 1 oranges";
        int totalFruits = 120;
        int expected = 19; // 120 - 100 - 1 = 19
        assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
    }

    @Test
    public void testZeroTotalFruits() {
        String input = "0 apples and 0 oranges";
        int totalFruits = 0;
        int expected = 0;
        assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
    }

    @Test
    public void testNoApplesAndOrangesText() {
        // If the string contains no parseable integers, result should equal totalFruits
        String input = "no fruits mentioned";
        int totalFruits = 10;
        int expected = 10;
        assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
    }

    @Test
    public void testNegativeResult() {
        // According to the logic, if apples + oranges > total, it can return a negative number
        String input = "10 apples and 10 oranges";
        int totalFruits = 5;
        int expected = -15; // 5 - 10 - 10 = -15
        assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
    }
}
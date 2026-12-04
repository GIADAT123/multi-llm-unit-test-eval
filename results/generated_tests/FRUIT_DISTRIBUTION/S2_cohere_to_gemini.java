package humaneval;

import humaneval.correct.FRUIT_DISTRIBUTION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FRUIT_DISTRIBUTIONTest {

    @Test
    void fruitDistributionNormalCase() {
        assertEquals(8, FRUIT_DISTRIBUTION.fruit_distribution("5 apples and 6 oranges", 19));
    }

    @Test
    void fruitDistributionZeroApples() {
        assertEquals(2, FRUIT_DISTRIBUTION.fruit_distribution("0 apples and 1 oranges", 3));
    }

    @Test
    void fruitDistributionLargeNumbers() {
        assertEquals(95, FRUIT_DISTRIBUTION.fruit_distribution("2 apples and 3 oranges", 100));
    }

    @Test
    void fruitDistributionManyApples() {
        assertEquals(19, FRUIT_DISTRIBUTION.fruit_distribution("100 apples and 1 oranges", 120));
    }

    @Test
    void fruitDistributionBoundaryValue() {
        assertEquals(0, FRUIT_DISTRIBUTION.fruit_distribution("10 apples and 10 oranges", 20));
    }

    @Test
    void fruitDistributionEdgeCase() {
        assertEquals(1, FRUIT_DISTRIBUTION.fruit_distribution("1 apple and 1 orange", 3));
    }

    @Test
    void fruitDistributionNegativeNumbers() {
        assertEquals(-1, FRUIT_DISTRIBUTION.fruit_distribution("5 apples and 6 oranges", -10));
    }

    @Test
    void fruitDistributionEmptyInput() {
        assertEquals(0, FRUIT_DISTRIBUTION.fruit_distribution("", 0));
    }

    @Test
    void fruitDistributionNullInput() {
        assertEquals(0, FRUIT_DISTRIBUTION.fruit_distribution(null, 0));
    }
}
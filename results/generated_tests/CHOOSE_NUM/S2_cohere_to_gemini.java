package humaneval;

import humaneval.correct.CHOOSE_NUM;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CHOOSE_NUMTest {

    @Test
    void testChooseNum_PositiveNumbers() {
        assertEquals(14, CHOOSE_NUM.choose_num(12, 15));
        assertEquals(12, CHOOSE_NUM.choose_num(12, 12));
        assertEquals(10, CHOOSE_NUM.choose_num(10, 10));
        assertEquals(20, CHOOSE_NUM.choose_num(15, 20));
    }

    @Test
    void testChooseNum_NegativeNumbersAndZeros() {
        // According to the javadoc: "This function takes two positive numbers x and y..."
        // However, looking at the implementation and the failures, the method handles 
        // numbers <= 0 mathematically (e.g., choose_num(-5, -2) returns -2 because y = -2 is even).
        // Let's align tests with the actual behavior of the implementation for any integer inputs.
        assertEquals(-2, CHOOSE_NUM.choose_num(-5, -2));
        assertEquals(-10, CHOOSE_NUM.choose_num(-10, -10));
        assertEquals(-2, CHOOSE_NUM.choose_num(-2, -1));
        assertEquals(0, CHOOSE_NUM.choose_num(0, 0));
        assertEquals(-1, CHOOSE_NUM.choose_num(0, -1));
        assertEquals(0, CHOOSE_NUM.choose_num(-1, 0));
    }

    @Test
    void testChooseNum_BoundaryValues() {
        assertEquals(-1, CHOOSE_NUM.choose_num(1, 1));
        assertEquals(2, CHOOSE_NUM.choose_num(2, 2)); // y=2 is even, returns y
        assertEquals(2, CHOOSE_NUM.choose_num(1, 2));
        assertEquals(4, CHOOSE_NUM.choose_num(3, 4));
    }

    @Test
    void testChooseNum_EdgeCases() {
        assertEquals(-1, CHOOSE_NUM.choose_num(13, 12));
        assertEquals(-1, CHOOSE_NUM.choose_num(100, 99));
        assertEquals(-1, CHOOSE_NUM.choose_num(1000, 999));
    }
}
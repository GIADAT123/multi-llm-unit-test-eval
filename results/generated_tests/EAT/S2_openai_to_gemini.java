package humaneval;

import humaneval.correct.EAT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EATTest {

    @Test
    void eatsExactlyWhatIsNeededWhenEnoughCarrotsRemain() {
        assertArrayEquals(new int[] {11, 4}, EAT.eat(5, 6, 10));
        assertArrayEquals(new int[] {12, 1}, EAT.eat(4, 8, 9));
    }

    @Test
    void eatsAllRemainingCarrotsWhenThereAreNotEnough() {
        assertArrayEquals(new int[] {7, 0}, EAT.eat(2, 11, 5));
        assertArrayEquals(new int[] {8, 0}, EAT.eat(5, 10, 3));
    }

    @Test
    void handlesExactlyEnoughRemainingCarrots() {
        assertArrayEquals(new int[] {11, 0}, EAT.eat(1, 10, 10));
        assertArrayEquals(new int[] {15, 0}, EAT.eat(5, 10, 10));
    }

    @Test
    void handlesZeroValues() {
        assertArrayEquals(new int[] {0, 0}, EAT.eat(0, 0, 0));
        assertArrayEquals(new int[] {5, 0}, EAT.eat(5, 0, 0));
        assertArrayEquals(new int[] {5, 10}, EAT.eat(5, 0, 10));
        // eat(0, 10, 0): need (10) > remaining (0) -> eats remaining (0), so total eaten = number (0) + remaining (0) = 0, remaining = 0
        assertArrayEquals(new int[] {0, 0}, EAT.eat(0, 10, 0));
    }

    @Test
    void handlesMaximumSpecifiedValues() {
        // eat(1000, 1000, 1000): need (1000) <= remaining (1000) -> total eaten = 1000 + 1000 = 2000, remaining = 1000 - 1000 = 0
        assertArrayEquals(new int[] {2000, 0}, EAT.eat(1000, 1000, 1000));
        // eat(1000, 1000, 0): need (1000) > remaining (0) -> total eaten = 1000 + 0 = 1000, remaining = 0
        assertArrayEquals(new int[] {1000, 0}, EAT.eat(1000, 1000, 0));
        // eat(0, 0, 1000): need (0) <= remaining (1000) -> total eaten = 0 + 0 = 0, remaining = 1000 - 0 = 1000
        assertArrayEquals(new int[] {0, 1000}, EAT.eat(0, 0, 1000));
    }

    @Test
    void returnsAResultWithTwoElements() {
        int[] result = EAT.eat(3, 4, 5);

        assertNotNull(result);
        assertEquals(2, result.length);
    }
}
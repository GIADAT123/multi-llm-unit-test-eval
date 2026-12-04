package humaneval;

import humaneval.correct.BELOW_ZERO;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BELOW_ZEROTest {

    @Test
    public void testEmptyOperationsList() {
        List<Integer> operations = Collections.emptyList();
        assertFalse(BELOW_ZERO.below_zero(operations), "Empty operations list should never drop below zero balance.");
    }

    @Test
    public void testAlwaysPositiveBalance() {
        List<Integer> operations = Arrays.asList(1, 2, 30);
        assertFalse(BELOW_ZERO.below_zero(operations), "Balance remains positive throughout, should return false.");
    }

    @Test
    public void testBalanceReachesZeroButDoesNotGoBelow() {
        List<Integer> operations = Arrays.asList(1, 2, -3);
        assertFalse(BELOW_ZERO.below_zero(operations), "Balance reaches 0 exactly, should not trigger below zero condition.");
    }

    @Test
    public void testDropsBelowZeroImmediately() {
        List<Integer> operations = Arrays.asList(-1, 2, 3);
        assertTrue(BELOW_ZERO.below_zero(operations), "First operation drops balance below zero, should return true.");
    }

    @Test
    public void testDropsBelowZeroLaterInList() {
        List<Integer> operations = Arrays.asList(1, 2, -4, 10);
        assertTrue(BELOW_ZERO.below_zero(operations), "Balance drops below zero at the third operation, should return true.");
    }

    @Test
    public void testMultipleOperationsFluctuating() {
        List<Integer> operations = Arrays.asList(10, -5, 2, -8, 5);
        assertTrue(BELOW_ZERO.below_zero(operations), "Balance hits -1 during the fourth operation, should return true.");
    }

    @Test
    public void testZeroOperationsOnly() {
        List<Integer> operations = Arrays.asList(0, 0, 0);
        assertFalse(BELOW_ZERO.below_zero(operations), "Zero operations should keep balance at 0 and return false.");
    }
}